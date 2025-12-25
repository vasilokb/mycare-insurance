package ru.astondevs.mycare.service.impl;

import static ru.astondevs.mycare.util.ConstantsUtil.EXCEPTION_MESSAGE_PATTERN;

import io.vavr.control.Either;
import jakarta.ws.rs.NotAuthorizedException;
import java.text.MessageFormat;
import java.util.HashMap;
import java.util.Map;
import java.util.Objects;
import java.util.UUID;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.keycloak.representations.AccessTokenResponse;
import org.keycloak.representations.idm.UserRepresentation;
import org.springframework.data.redis.core.RedisTemplate;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import ru.astondevs.mycare.dto.auth.request.AuthorizePhoneRequestDto;
import ru.astondevs.mycare.dto.auth.request.AuthorizeRequestDto;
import ru.astondevs.mycare.dto.auth.request.RegisterEmployeeRequestDto;
import ru.astondevs.mycare.dto.auth.request.Submit2faRequestDto;
import ru.astondevs.mycare.dto.auth.request.Verify2faRequestDto;
import ru.astondevs.mycare.dto.auth.response.AuthorizeResponseDto;
import ru.astondevs.mycare.dto.auth.response.EmployeeInfoResponseDto;
import ru.astondevs.mycare.dto.auth.response.QrResponseDto;
import ru.astondevs.mycare.dto.auth.response.Submit2faResponseDto;
import ru.astondevs.mycare.dto.auth.response.Verify2faResponseDto;
import ru.astondevs.mycare.dto.employee.response.BaseEmployeeDto;
import ru.astondevs.mycare.dto.employee.response.MessageUserResponseDto;
import ru.astondevs.mycare.dto.security.request.ChangePasswordRequestDto;
import ru.astondevs.mycare.dto.security.response.ChangePasswordResponseDto;
import ru.astondevs.mycare.dto.security.response.RefreshTokenResponseDto;
import ru.astondevs.mycare.exception.auth.KeycloakUserCreationException;
import ru.astondevs.mycare.exception.auth.KeycloakUserNotFoundException;
import ru.astondevs.mycare.exception.auth.VerificationFailedException;
import ru.astondevs.mycare.exception.general.EmployeeNotFoundException;
import ru.astondevs.mycare.exception.general.UserAlreadyExistsException;
import ru.astondevs.mycare.exception.security.UserDisabledException;
import ru.astondevs.mycare.model.entity.Employee;
import ru.astondevs.mycare.service.ContactNumberService;
import ru.astondevs.mycare.service.employee.EmployeeService;
import ru.astondevs.mycare.service.KeycloakService;
import ru.astondevs.mycare.service.SecurityService;
import ru.astondevs.mycare.util.ConstantsUtil;
import ru.astondevs.mycare.util.KeycloakUtil;


/**
 * Реализация интерфейса {@linkplain SecurityService}. Предоставляет методы для регистрации и
 * авторизации сотрудника компании.
 *
 * @author igor.borzenkov
 */

@Slf4j
@Service
@RequiredArgsConstructor
public class SecurityServiceImpl implements SecurityService {

    private final KeycloakService keycloakService;
    private final EmployeeService employeeService;
    private final ContactNumberService contactNumberService;
    private final RedisTemplate<String, String> redisTemplate;

    /**
     * Регистрирует нового сотрудника в локальной базе данных и во внешнем сервисе Keycloak.
     * <p>
     * Метод выполняет следующие действия атомарно (в рамках бизнес-логики):
     * <ol>
     * <li>Проверяет уникальность email (в Keycloak) и номера телефона (локально).</li>
     * <li>Создает запись сотрудника в локальной БД.</li>
     * <li>Создает пользователя в Keycloak.</li>
     * <li>Связывает локальную запись с ID пользователя Keycloak.</li>
     * <li>Инициирует отправку email для верификации.</li>
     * <li>Назначает роль сотрудника в Keycloak.</li>
     * </ol>
     * <p>
     * В случае возникновения ошибки при взаимодействии с Keycloak, метод пытается выполнить
     * "компенсирующее действие" — удалить частично созданного пользователя из Keycloak,
     * чтобы избежать несогласованности данных.
     *
     * @param requestDto DTO, содержащий данные для регистрации (email, телефон, роль и т.д.).
     * @return {@link MessageUserResponseDto} объект с ID созданного сотрудника и сообщением об
     * успехе.
     * @throws UserAlreadyExistsException    Если пользователь с таким email или телефоном уже
     *                                       существует.
     * @throws KeycloakUserCreationException Если произошла ошибка при создании, настройке или
     *                                       сохранении пользователя в Keycloak.
     */
    @Override
    @Transactional
    public MessageUserResponseDto registerEmployeeUser(RegisterEmployeeRequestDto requestDto) {

        if (keycloakService.isUserExists(requestDto.getEmail()) ||
            contactNumberService.isPhoneExists(requestDto.getPhoneNumber())) {
            throw new UserAlreadyExistsException(ConstantsUtil.USERNAME_TAKEN);
        }

        Employee savedEmployee = employeeService.createEmployee(requestDto);
        UUID keycloakUserId = null;
        try {
            UserRepresentation representation = KeycloakUtil.getUserRepresentation(requestDto);

            keycloakUserId = keycloakService.createKeycloakUser(representation,
                savedEmployee.getId());

            savedEmployee.setKeycloakId(keycloakUserId);

            keycloakService.verifyEmail(keycloakUserId.toString());

            keycloakService.assignRoleToUser(keycloakUserId.toString(),
                requestDto.getEmployeeRole().name());

            return MessageUserResponseDto.builder()
                .employeeId(savedEmployee.getId())
                .message(ConstantsUtil.EMPLOYEE_CREATE_EMAIL_SENT)
                .build();

        } catch (Exception e) {
            if (keycloakUserId != null) {
                keycloakService.deleteKeycloakUser(keycloakUserId.toString());
            }

            throw new KeycloakUserCreationException(
                ConstantsUtil.FAILED_TO_CREATE_USER_IN_KEYCLOAK);
        }
    }

    @Override
    public AuthorizeResponseDto authorizeUser(AuthorizeRequestDto requestDto) {
        UserRepresentation keycloakUser = keycloakService.findUserByUsername(requestDto.email());
        if (keycloakUser == null) {
            throw new NotAuthorizedException(ConstantsUtil.NOT_FOUND_EMPLOYEE);
        }
        verifyUser(keycloakUser);

        BaseEmployeeDto user = employeeService.getByKeycloakId(
            UUID.fromString(keycloakUser.getId()));
        AuthorizeResponseDto responseDto = keycloakService.authorize(requestDto.password(),
            keycloakUser);

        responseDto.setUser(user);
        responseDto.setUserRole(user.employeeRole().name());

        return responseDto;
    }

    @Override
    public Either<Submit2faResponseDto, QrResponseDto> authorizeUserGoogle(
        AuthorizeRequestDto requestDto) {
        if (!employeeService.isEmployeeExistsByEmail(requestDto.email())) {
            throw new EmployeeNotFoundException(ConstantsUtil.NOT_FOUND_EMPLOYEE);
        }

        UserRepresentation keycloakUser = keycloakService.findUserByUsername(requestDto.email());
        if (keycloakUser == null) {
            throw new KeycloakUserNotFoundException(ConstantsUtil.KEYCLOAK_USER_NOT_FOUND);
        }
        verifyUser(keycloakUser);

        String hashKey = "clientData:" + "clientData";

        Map<String, Object> hashData = new HashMap<>();
        hashData.put("email", requestDto.email());
        hashData.put("password", requestDto.password());

        redisTemplate.opsForHash().putAll(hashKey, hashData);

        if (keycloakService.is2FaEnable(keycloakUser.getId())) {
            return Either.left(new Submit2faResponseDto());
        } else {
            AuthorizeResponseDto responseDto = keycloakService.authorize(requestDto.password(),
                keycloakUser);

            QrResponseDto qrResponseDto = keycloakService.getQrRequest(keycloakUser.getId(),
                responseDto.getJwtToken());

            qrResponseDto.setKeycloakId(keycloakUser.getId());
            qrResponseDto.setAccessToken(responseDto.getJwtToken());

            return Either.right(qrResponseDto);
        }
    }

    @Override
    public Submit2faResponseDto submit2fa(Submit2faRequestDto submit2faRequestDto,
        String authHeader) {
        return keycloakService.submit2fa(submit2faRequestDto, authHeader);
    }

    @Override
    public Verify2faResponseDto verify2fa(Verify2faRequestDto verify2faRequestDto) {

        String email = getSpecificValue("email");
        String password = getSpecificValue("password");

        return keycloakService.verify2fa(verify2faRequestDto, email, password);
    }

    @Override
    public AuthorizeResponseDto authorizeUserByPhone(AuthorizePhoneRequestDto requestDto) {
        BaseEmployeeDto user = employeeService.getByPhone(requestDto.phone());
        UserRepresentation keycloakUser = keycloakService.findUserById(
            user.keycloakId().toString());

        verifyUser(keycloakUser);

        AuthorizeResponseDto responseDto =
            keycloakService.authorize(requestDto.password(), keycloakUser);
        responseDto.setUser(user);

        return responseDto;
    }


    @Override
    public MessageUserResponseDto restorePassword(String email) {
        if (!keycloakService.isUserExists(email)) {
            throw new EmployeeNotFoundException(MessageFormat.format(EXCEPTION_MESSAGE_PATTERN,
                ConstantsUtil.NOT_FOUND_USER_BY_EMAIL, email));
        }

        UUID userId = keycloakService.sendRestorePassword(email);

        return MessageUserResponseDto.builder()
            .message(ConstantsUtil.RESET_PASSWORD_EMAIL_MESSAGE)
            .employeeId(userId)
            .build();
    }

    @Override
    public AuthorizeResponseDto tokenExchange(String code) {
        AccessTokenResponse response = keycloakService.exchangeToken(code);
        EmployeeInfoResponseDto userKeycloak = keycloakService.findUserInfoByToken(
            response.getToken());
        BaseEmployeeDto user =
            employeeService.createEmployeeIfNotExists(userKeycloak);

        return AuthorizeResponseDto.builder()
            .user(user)
            .userRole(KeycloakUtil.getRole(userKeycloak))
            .jwtToken(response.getToken())
            .tokenLifetime(response.getExpiresIn())
            .build();
    }

    private void verifyUser(UserRepresentation user) {
        if (Boolean.FALSE.equals(user.isEmailVerified())) {
            keycloakService.verifyEmail(user.getId());
            throw new VerificationFailedException(ConstantsUtil.ERROR_VERIFICATION);
        }

        if (Boolean.FALSE.equals(user.isEnabled())) {
            throw new UserDisabledException(ConstantsUtil.ERROR_FORBIDDEN);
        }
    }

    @Override
    public ChangePasswordResponseDto changePassword(ChangePasswordRequestDto requestDto) {
        BaseEmployeeDto user = employeeService.getById(requestDto.userId());
        if (user == null) {
            throw new EmployeeNotFoundException(MessageFormat.format(EXCEPTION_MESSAGE_PATTERN,
                ConstantsUtil.EMPLOYEE_NOT_FOUND_BY_ID, requestDto.userId()));
        }

        UserRepresentation userRepresentation = keycloakService.findUserById(
            user.keycloakId().toString());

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

    private String getSpecificValue(String field) {
        String hashKey = "clientData:" + "clientData";
        return Objects.requireNonNull(redisTemplate.opsForHash().get(hashKey, field)).toString();
    }
}
