package ru.astondevs.mycare.service.impl;

import java.util.UUID;
import jakarta.annotation.PostConstruct;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.keycloak.representations.AccessTokenResponse;
import org.keycloak.representations.idm.UserRepresentation;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import ru.astondevs.mycare.dto.auth.request.AuthorizePhoneRequestDto;
import ru.astondevs.mycare.dto.auth.request.AuthorizeRequestDto;
import ru.astondevs.mycare.dto.auth.request.RegisterClientRequestDto;
import ru.astondevs.mycare.dto.auth.response.AuthorizeResponseDto;
import ru.astondevs.mycare.dto.auth.response.ClientInfoResponseDto;
import ru.astondevs.mycare.dto.auth.response.MessageClientResponseDto;
import ru.astondevs.mycare.dto.client.response.BaseClientDto;
import ru.astondevs.mycare.dto.security.request.ChangePasswordRequestDto;
import ru.astondevs.mycare.dto.security.response.ChangePasswordResponseDto;
import ru.astondevs.mycare.dto.security.response.RefreshTokenResponseDto;
import ru.astondevs.mycare.event.ClientCreatedEvent;
import ru.astondevs.mycare.exception.ClientNotFoundException;
import ru.astondevs.mycare.exception.AccessDeniedException;
import ru.astondevs.mycare.exception.auth.CustomBadRequestException;
import ru.astondevs.mycare.exception.auth.EmailVerificationException;
import ru.astondevs.mycare.exception.auth.ClientAlreadyExistsException;
import ru.astondevs.mycare.exception.auth.KeycloakUserCreationException;
import ru.astondevs.mycare.kafkastarter.properties.KafkaStarterProperties;
import ru.astondevs.mycare.mapper.ClientMapper;
import ru.astondevs.mycare.model.entity.Client;
import ru.astondevs.mycare.model.enums.ClientType;
import ru.astondevs.mycare.repository.ClientRepository;
import ru.astondevs.mycare.service.ClientService;
import ru.astondevs.mycare.service.KeycloakService;
import ru.astondevs.mycare.service.OutboxService;
import ru.astondevs.mycare.service.SecurityService;
import ru.astondevs.mycare.service.topic.TopicService;
import ru.astondevs.mycare.starterexceptionhandler.exception.ApplicationException;
import ru.astondevs.mycare.util.ConstantsUtil;
import ru.astondevs.mycare.util.KeycloakUtil;

import static ru.astondevs.mycare.util.ConstantsUtil.*;

@Slf4j
@Service
@RequiredArgsConstructor
public class SecurityServiceImpl implements SecurityService {

    /**
     * Сервис для поиска и валидации имен топиков Kafka.
     */
    private final TopicService topicService;

    /**
     * Конфигурационные свойства Kafka-стартера
     * (для доступа к списку топиков).
     */
    private final KafkaStarterProperties kafkaProperties;


    private final KeycloakService keycloakService;
    private final ClientService clientService;
    private final ClientRepository clientRepository;
    private final OutboxService outboxService;
    private final ClientMapper clientMapper;

    /**
     * Используется для fail-fast валидации через {@link TopicService}.
     */
    @Value("${mycare.kafka.producer.topic-names.client_events}")
    private String expectedClientEventsTopicName;

    /**
     * Имя топика Kafka для событий клиента.
     * Инициализируется в {@link #initTopics()}.
     */
    private String topicClientEvents;

    /**
     * Выполняет валидацию и инициализацию имен топиков
     * Kafka сразу после внедрения всех зависимостей.
     * <p>
     * Гарантирует, что сервис не запустится,
     * если требуемые топики не сконфигурированы
     * в {@link KafkaStarterProperties} (Fail-fast).
     *
     */
    @PostConstruct
    protected void initTopics() {
        this.topicClientEvents =
                topicService.findTopicNameOrFail(
                        kafkaProperties,
                        expectedClientEventsTopicName
                );
    }



    @Override
    @Transactional
    public MessageClientResponseDto registerIndividualUser(
            RegisterClientRequestDto requestDto) {

        if (keycloakService.isUserExists(requestDto.getEmail()) ||
                clientService.isUserWithPhoneExists(requestDto.getPhone())) {
            throw new ClientAlreadyExistsException(ConstantsUtil.USERNAME_TAKEN);
        }

        UUID clientId = clientService.createIndividualUser(requestDto);

        Client client = clientRepository.findById(clientId)
                .orElseThrow(
                        () -> new ClientNotFoundException(CLIENT_NOT_FOUND));

        try {
            UserRepresentation representation = KeycloakUtil.getUserRepresentation(requestDto);

            UUID keycloakUserId = keycloakService.createKeycloakUser(representation, clientId);

            keycloakService.verifyEmail(keycloakUserId.toString());

            client.setKeycloakId(keycloakUserId);

            clientRepository.save(client);

            keycloakService.assignRoleToUser(keycloakUserId.toString(),
                    String.valueOf(ClientType.INDIVIDUAL));

            publishClientCreatedEvent(clientId, keycloakUserId, requestDto);

            return MessageClientResponseDto.builder()
                    .clientId(clientId)
                    .message(ConstantsUtil.INDIVIDUAL_USER_CREATE_EMAIL_SENT)
                    .build();

        } catch (Exception e) {
            clientRepository.delete(client);
            throw new KeycloakUserCreationException(e.getMessage());
        }
    }

    @Override
    public AuthorizeResponseDto authorizeUser(AuthorizeRequestDto requestDto) {
        UserRepresentation keycloakUser = keycloakService.findUserByUsername(requestDto.email());
        if (keycloakUser == null) {
            throw new CustomBadRequestException("User not found");
        }
        verifyUser(keycloakUser);

        BaseClientDto clientDto = clientService.getByKeycloakId(keycloakUser.getId());
        AuthorizeResponseDto responseDto = keycloakService.authorize(requestDto.password(),
                keycloakUser);
        responseDto.setClient(clientDto);

        return responseDto;
    }

    @Override
    public AuthorizeResponseDto authorizeUserByPhone(AuthorizePhoneRequestDto requestDto) {
        BaseClientDto clientDto = clientService.getByPhone(requestDto.phone());
        UserRepresentation keycloakUser = keycloakService.findUserById(
                clientDto.getKeycloakId().toString());

        verifyUser(keycloakUser);

        AuthorizeResponseDto responseDto =
                keycloakService.authorize(requestDto.password(), keycloakUser);
        responseDto.setClient(clientDto);

        return responseDto;
    }


    @Override
    public MessageClientResponseDto restorePassword(String email) {
        if (!keycloakService.isUserExists(email)) {
            throw new ClientNotFoundException(ConstantsUtil.NOT_FOUND_USER_BY_EMAIL);
        }

        UUID userId = keycloakService.sendRestorePassword(email);

        return MessageClientResponseDto.builder()
                .message(ConstantsUtil.RESET_PASSWORD_EMAIL_MESSAGE)
                .clientId(userId)
                .build();
    }

    @Override
    public AuthorizeResponseDto tokenExchange(String code) {
        AccessTokenResponse response = keycloakService.exchangeToken(code);
        ClientInfoResponseDto userKeycloak = keycloakService.findUserInfoByToken(
                response.getToken());
        BaseClientDto clientDto =
                clientService.createClientIfNotExists(userKeycloak);

        return AuthorizeResponseDto.builder()
                .client(clientDto)
                .clientRole(KeycloakUtil.getRole(userKeycloak))
                .jwtToken(response.getToken())
                .tokenLifetime(response.getExpiresIn())
                .build();
    }

    @Override
    public void blockUserByEmail(String email) {
        UserRepresentation user = keycloakService.findUserByUsername(email);

        keycloakService.blockKeycloakUser(user);
        clientService.blockClient(user.getId(), user.isEmailVerified());
    }

    private void verifyUser(UserRepresentation user) {
        if (!user.isEmailVerified()) {
            keycloakService.verifyEmail(user.getId());
            throw new EmailVerificationException(ConstantsUtil.ERROR_VERIFICATION);
        }

        if (!user.isEnabled()) {
            throw new AccessDeniedException(ConstantsUtil.ERROR_FORBIDDEN);
        }
    }

    @Override
    public ChangePasswordResponseDto changePassword(ChangePasswordRequestDto requestDto) {
        BaseClientDto user = clientService.getById(requestDto.userId());
        if (user == null) {
            throw new ApplicationException(HttpStatus.NOT_FOUND, ConstantsUtil.USER_NOT_FOUND);
        }

        UserRepresentation userRepresentation = keycloakService.findUserById(
                user.getKeycloakId().toString());

        return keycloakService.changeUserPassword(requestDto.oldPassword(),
                requestDto.newPassword(),
                userRepresentation);
    }

    @Override
    public RefreshTokenResponseDto refreshToken(String refreshToken) {
        return keycloakService.refreshToken(refreshToken);
    }

    @Override
    public void logout(String refreshToken) {
        keycloakService.logout(refreshToken);
    }

    /**
     * Публикует событие создания клиента в outbox для последующей отправки в Kafka через Debezium.
     * <p>
     * Событие сохраняется в таблицу {@code outbox} со статусом {@code PENDING}.
     * Debezium отслеживает изменения в этой таблице и автоматически отправляет
     * событие в соответствующий Kafka топик (определяется полем {@code topic}).
     * После успешной отправки статус события обновляется на {@code SENT}
     * через {@link ru.astondevs.mycare.consumer.outbox.OutboxEventAcknowledger}.
     * <p>
     * Это часть реализации паттерна Transactional Outbox, который гарантирует
     * атомарность сохранения бизнес-данных и события в одной транзакции.
     *
     * @param clientId       идентификатор созданного клиента
     * @param keycloakUserId идентификатор пользователя в Keycloak (может быть {@code null})
     * @param requestDto     данные запроса регистрации
     * @see ru.astondevs.mycare.service.OutboxService#createAndSaveEvent
     * @see ru.astondevs.mycare.consumer.outbox.OutboxEventAcknowledger
     */
    private void publishClientCreatedEvent(
            UUID clientId,
            UUID keycloakUserId,
            RegisterClientRequestDto requestDto
    ) {

        ClientCreatedEvent event = clientMapper.toClientCreatedEvent(
                requestDto,
                clientId,
                keycloakUserId,
                ClientType.INDIVIDUAL
        );

        outboxService.createAndSaveEvent(
                topicClientEvents,
                clientId,
                CLIENT_AGGREGATE_TYPE,
                event
        );
    }
}

