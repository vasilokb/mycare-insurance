package ru.astondevs.mycare.service.impl;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.mockito.ArgumentMatchers.any;
import static org.mockito.ArgumentMatchers.eq;
import static org.mockito.Mockito.never;
import static org.mockito.Mockito.times;
import static org.mockito.Mockito.verify;
import static org.mockito.Mockito.when;

import java.util.Optional;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Nested;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.keycloak.representations.AccessTokenResponse;
import org.keycloak.representations.idm.UserRepresentation;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;
import org.springframework.http.HttpStatus;
import ru.astondevs.mycare.event.ClientCreatedEvent;
import ru.astondevs.mycare.mapper.ClientMapper;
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
import ru.astondevs.mycare.exception.AccessDeniedException;
import ru.astondevs.mycare.exception.ClientNotFoundException;
import ru.astondevs.mycare.exception.auth.ClientAlreadyExistsException;
import ru.astondevs.mycare.exception.auth.EmailVerificationException;
import ru.astondevs.mycare.repository.ClientRepository;
import ru.astondevs.mycare.service.ClientService;
import ru.astondevs.mycare.service.KeycloakService;
import ru.astondevs.mycare.service.OutboxService;
import ru.astondevs.mycare.utils.ConstUtil;
import ru.astondevs.mycare.utils.dto.BaseClientDtoUtil;
import ru.astondevs.mycare.utils.dto.UserRepresentationUtil;
import ru.astondevs.mycare.utils.dto.models.ClientUtil;
import ru.astondevs.mycare.utils.dto.request.AuthorizePhoneRequestDtoUtil;
import ru.astondevs.mycare.utils.dto.request.AuthorizeRequestDtoUtil;
import ru.astondevs.mycare.utils.dto.request.ChangePasswordRequestDtoUtil;
import ru.astondevs.mycare.utils.dto.request.RegisterClientRequestDtoUtil;
import ru.astondevs.mycare.utils.dto.response.AccessTokenResponseUtil;
import ru.astondevs.mycare.utils.dto.response.AuthorizeResponseDtoUtil;
import ru.astondevs.mycare.utils.dto.response.RefreshTokenResponseDtoUtil;
import ru.astondevs.mycare.utils.dto.response.UserInfoResponseDtoUtil;

@ExtendWith(MockitoExtension.class)
@DisplayName("Тестирование SecurityServiceImpl")
class SecurityServiceImplTest {

    @InjectMocks
    private SecurityServiceImpl securityService;

    @Mock
    private KeycloakService keycloakService;

    @Mock
    private ClientService clientService;

    @Mock
    private ClientRepository clientRepository;

    @Mock
    private OutboxService outboxService;

    @Mock
    private ClientMapper clientMapper;

    @Nested
    @DisplayName("Тесты для регистрации пользователей")
    class RegistrationTests {

        @Test
        @DisplayName("Тест регистрации пользователя")
        void testRegisterIndividualUserReturnSuccess() {
            RegisterClientRequestDto requestDto = RegisterClientRequestDtoUtil.getValidDto();

            when(keycloakService.isUserExists(requestDto.getEmail())).thenReturn(false);
            when(clientService.isUserWithPhoneExists(requestDto.getPhone())).thenReturn(false);
            when(keycloakService.createKeycloakUser(any(), any())).thenReturn(
                    ConstUtil.KEYCLOAK_ID);
            when(clientService.createIndividualUser(requestDto)).thenReturn(
                    ConstUtil.TEST_CLIENT_ID);

            when(clientRepository.findById(any())).thenReturn(
                    Optional.ofNullable(ClientUtil.getClient()));

            when(clientMapper.toClientCreatedEvent(any(), any(), any(), any()))
                    .thenReturn(ClientCreatedEvent.builder().build());

            MessageClientResponseDto responseDto = securityService.registerIndividualUser(
                    requestDto);

            assertEquals(ConstUtil.INDIVIDUAL_USER_CREATE_EMAIL_SENT, responseDto.getMessage());
            assertEquals(ConstUtil.TEST_CLIENT_ID, responseDto.getClientId());
            verify(clientService).createIndividualUser(requestDto);
            verify(keycloakService).createKeycloakUser(any(), any());
            verify(outboxService).createAndSaveEvent(any(), any(), any(), any());
        }

        @Test
        @DisplayName("Негативный тест регистрации пользователя, конфликт, если такой пользователь уже зарегистрирован")
        void testRegisterIndividualUser_IfExist_ReturnConflict() {
            RegisterClientRequestDto requestDto = RegisterClientRequestDtoUtil.getValidDto();

            when(keycloakService.isUserExists(requestDto.getEmail())).thenReturn(true);

            ClientAlreadyExistsException exception = assertThrows(
                    ClientAlreadyExistsException.class, () ->
                            securityService.registerIndividualUser(requestDto));

            assertEquals(ConstUtil.USERNAME_TAKEN, exception.getMessage());
            assertEquals(HttpStatus.CONFLICT, exception.getStatus());
            verify(clientService, never()).createIndividualUser(requestDto);
            verify(keycloakService, never()).createKeycloakUser(any(), any());
        }

        @Test
        @DisplayName("Негативный тест регистрации пользователя, конфликт, если такой пользователь уже зарегистрирован")
        void testRegisterIndividualUser_IfCreateUserError_DeleteKeycloakUserAndReturnInternalServerError() {
            RegisterClientRequestDto requestDto = RegisterClientRequestDtoUtil.getValidDto();

            when(keycloakService.isUserExists(requestDto.getEmail())).thenReturn(false);

            when(clientService.createIndividualUser(requestDto)).thenThrow(
                    new ClientAlreadyExistsException(ConstUtil.USERNAME_TAKEN));

            ClientAlreadyExistsException exception = assertThrows(
                    ClientAlreadyExistsException.class, () ->
                            securityService.registerIndividualUser(requestDto));

            assertEquals(ConstUtil.USERNAME_TAKEN, exception.getMessage());
            assertEquals(HttpStatus.CONFLICT, exception.getStatus());
            verify(clientService).createIndividualUser(requestDto);
            verify(keycloakService).isUserExists(any());
        }
    }

    @Nested
    @DisplayName("Тесты для авторизации")
    class AuthorizationTests {

        @Test
        @DisplayName("Тест авторизации пользователя")
        void testAuthorizeUserReturnSuccess() {
            AuthorizeRequestDto requestDto = AuthorizeRequestDtoUtil.getValidDto();
            UserRepresentation userRepresentation = UserRepresentationUtil.getValidUserRepresentation();

            AuthorizeResponseDto expectedResponse = AuthorizeResponseDtoUtil.getCientAuthorizeResponseDto();
            BaseClientDto validDto = BaseClientDtoUtil.getClientDto();

            when(keycloakService.findUserByUsername(requestDto.email())).thenReturn(
                    userRepresentation);
            when(keycloakService.authorize(eq(requestDto.password()), eq(userRepresentation)))
                    .thenReturn(expectedResponse);
            when(clientService.getByKeycloakId(any())).thenReturn(validDto);

            AuthorizeResponseDto responseDto = securityService.authorizeUser(requestDto);

            assertEquals(validDto, responseDto.getClient());
            assertEquals(expectedResponse.getJwtToken(), responseDto.getJwtToken());
            verify(clientService).getByKeycloakId(ConstUtil.KEYCLOAK_ID.toString());
            verify(keycloakService).findUserByUsername(requestDto.email());
            verify(keycloakService).authorize(eq(requestDto.password()), eq(userRepresentation));
        }

        @Test
        @DisplayName("Тест авторизации пользователя по телефону")
        void testAuthorizeUserByPhoneReturnSuccess() {
            AuthorizePhoneRequestDto requestDto = AuthorizePhoneRequestDtoUtil.getValidDto();
            UserRepresentation userRepresentation = UserRepresentationUtil.getValidUserRepresentation();

            AuthorizeResponseDto expectedResponse = AuthorizeResponseDtoUtil.getCientAuthorizeResponseDto();
            BaseClientDto validDto = BaseClientDtoUtil.getClientDto();

            when(clientService.getByPhone(requestDto.phone())).thenReturn(validDto);
            when(
                    keycloakService.findUserById(
                            validDto.getKeycloakId().toString())).thenReturn(
                    userRepresentation);
            when(keycloakService.authorize(eq(requestDto.password()), eq(userRepresentation)))
                    .thenReturn(expectedResponse);

            AuthorizeResponseDto responseDto = securityService.authorizeUserByPhone(requestDto);

            assertEquals(validDto, responseDto.getClient());
            assertEquals(expectedResponse.getJwtToken(), responseDto.getJwtToken());
            verify(clientService).getByPhone(requestDto.phone());
            verify(keycloakService).findUserById(validDto.getKeycloakId().toString());
            verify(keycloakService).authorize(eq(requestDto.password()), eq(userRepresentation));
        }

        @Test
        @DisplayName("Негативный тест авторизации пользователя, доступ запрещен, если пользователь не верифицирован")
        void testAuthorizeUser_whenNotVerified_ReturnForbidden() {
            AuthorizeRequestDto requestDto = AuthorizeRequestDtoUtil.getValidDto();
            UserRepresentation userRepresentation = UserRepresentationUtil.getNotVerifiedUserRepresentation();

            when(keycloakService.findUserByUsername(eq(requestDto.email()))).thenReturn(
                    userRepresentation);

            EmailVerificationException exception = assertThrows(EmailVerificationException.class,
                    () -> securityService.authorizeUser(requestDto));

            assertEquals(ConstUtil.ERROR_VERIFICATION, exception.getMessage());
            assertEquals(HttpStatus.BAD_REQUEST, exception.getStatus());
            verify(keycloakService).findUserByUsername(eq(requestDto.email()));
            verify(keycloakService, never()).authorize(eq(requestDto.password()),
                    eq(userRepresentation));
            verify(keycloakService).verifyEmail(eq(userRepresentation.getId()));
        }

        @Test
        @DisplayName("Негативный тест авторизации пользователя, доступ запрещен, если пользователь не активен")
        void testAuthorizeUser_whenNotEnabled_ReturnForbidden() {
            AuthorizeRequestDto requestDto = AuthorizeRequestDtoUtil.getValidDto();
            UserRepresentation userRepresentation = UserRepresentationUtil.getNotEnabledUserRepresentation();

            when(keycloakService.findUserByUsername(eq(requestDto.email()))).thenReturn(
                    userRepresentation);

            AccessDeniedException exception = assertThrows(AccessDeniedException.class,
                    () -> securityService.authorizeUser(requestDto));

            assertEquals(ConstUtil.ERROR_FORBIDDEN, exception.getMessage());
            assertEquals(HttpStatus.FORBIDDEN, exception.getStatus());
            verify(keycloakService).findUserByUsername(eq(requestDto.email()));
            verify(keycloakService, never()).authorize(eq(requestDto.password()),
                    eq(userRepresentation));
            verify(keycloakService, never()).verifyEmail(eq(userRepresentation.getId()));
        }

        @Test
        @DisplayName("Негативный тест авторизации пользователя по телефону, доступ запрещен, " +
                "если пользователь не верифицирован")
        void testAuthorizeUserByPhone_whenNotVerified_ReturnForbidden() {
            AuthorizeRequestDto requestDto = AuthorizeRequestDtoUtil.getValidDto();
            UserRepresentation userRepresentation = UserRepresentationUtil.getNotVerifiedUserRepresentation();

            when(keycloakService.findUserByUsername(eq(requestDto.email()))).thenReturn(
                    userRepresentation);

            EmailVerificationException exception = assertThrows(EmailVerificationException.class,
                    () -> securityService.authorizeUser(requestDto));

            assertEquals(ConstUtil.ERROR_VERIFICATION, exception.getMessage());
            assertEquals(HttpStatus.BAD_REQUEST, exception.getStatus());
            verify(keycloakService).findUserByUsername(eq(requestDto.email()));
            verify(keycloakService, never()).authorize(eq(requestDto.password()),
                    eq(userRepresentation));
            verify(keycloakService).verifyEmail(eq(userRepresentation.getId()));
        }

        @Test
        @DisplayName("Негативный тест авторизации пользователя по телефону, доступ запрещен, " +
                "если пользователь не активен")
        void testAuthorizeUserByPhone_whenNotEnabled_ReturnForbidden() {
            AuthorizeRequestDto requestDto = AuthorizeRequestDtoUtil.getValidDto();
            UserRepresentation userRepresentation = UserRepresentationUtil.getNotEnabledUserRepresentation();

            when(keycloakService.findUserByUsername(eq(requestDto.email()))).thenReturn(
                    userRepresentation);

            AccessDeniedException exception = assertThrows(AccessDeniedException.class,
                    () -> securityService.authorizeUser(requestDto));

            assertEquals(ConstUtil.ERROR_FORBIDDEN, exception.getMessage());
            assertEquals(HttpStatus.FORBIDDEN, exception.getStatus());
            verify(keycloakService).findUserByUsername(eq(requestDto.email()));
            verify(keycloakService, never()).authorize(eq(requestDto.password()),
                    eq(userRepresentation));
            verify(keycloakService, never()).verifyEmail(eq(userRepresentation.getId()));
        }
    }

    @Nested
    @DisplayName("Тесты для работы с паролями")
    class PasswordTests {

        @Test
        @DisplayName("Тест восстановления пароля")
        void testRestorePasswordReturnSuccess() {
            when(keycloakService.isUserExists(ConstUtil.EMAIL)).thenReturn(true);
            when(keycloakService.sendRestorePassword(ConstUtil.EMAIL)).thenReturn(
                    ConstUtil.TEST_CLIENT_ID);

            MessageClientResponseDto responseDto = securityService.restorePassword(ConstUtil.EMAIL);

            assertEquals(ConstUtil.RESET_PASSWORD_EMAIL_MESSAGE, responseDto.getMessage());
            assertEquals(ConstUtil.TEST_CLIENT_ID, responseDto.getClientId());
            verify(keycloakService).sendRestorePassword(ConstUtil.EMAIL);
        }

        @Test
        @DisplayName("Негативный тест восстановления пароля, ошибка, если пользователя нет")
        void testRestorePassword_whenUserNotExist_ReturnNotFound() {
            when(keycloakService.isUserExists(ConstUtil.EMAIL)).thenReturn(false);

            ClientNotFoundException exception = assertThrows(ClientNotFoundException.class, () ->
                    securityService.restorePassword(ConstUtil.EMAIL));

            assertEquals(ConstUtil.NOT_FOUND_USER_BY_EMAIL, exception.getMessage());
            assertEquals(HttpStatus.NOT_FOUND, exception.getStatus());
            verify(keycloakService, never()).sendRestorePassword(ConstUtil.EMAIL);
        }

        @Test
        @DisplayName("Тест смены пароля")
        void testChangePasswordSuccess() {
            ChangePasswordRequestDto requestDto = ChangePasswordRequestDtoUtil.getChangePasswordRequestDto();
            BaseClientDto validDto = BaseClientDtoUtil.getClientDto();
            UserRepresentation userRepresentation = UserRepresentationUtil.getValidUserRepresentation();
            ChangePasswordResponseDto expectedResponse = new ChangePasswordResponseDto(
                    "newPass!1234");

            when(clientService.getById(requestDto.userId())).thenReturn(validDto);
            when(keycloakService.findUserById(validDto.getKeycloakId().toString())).thenReturn(
                    userRepresentation);
            when(keycloakService.changeUserPassword(
                    requestDto.oldPassword(),
                    requestDto.newPassword(),
                    userRepresentation
            )).thenReturn(expectedResponse);

            ChangePasswordResponseDto response = securityService.changePassword(requestDto);

            assertEquals(expectedResponse.getNewPassword(), response.getNewPassword());
        }
    }

    @Nested
    @DisplayName("Тесты для работы с токенами")
    class TokenTests {

        @Test
        @DisplayName("Тест смены пароля Google на токен")
        void testTokenExchangeReturnSuccess() {
            AccessTokenResponse accessTokenResponse = AccessTokenResponseUtil.getAccessTokenResponse();
            ClientInfoResponseDto clientInfoResponseDto = UserInfoResponseDtoUtil.getValid();
            BaseClientDto validDto = BaseClientDtoUtil.getClientDto();

            when(keycloakService.exchangeToken(ConstUtil.CODE)).thenReturn(accessTokenResponse);
            when(keycloakService.findUserInfoByToken(accessTokenResponse.getToken())).thenReturn(
                    clientInfoResponseDto);
            when(clientService.createClientIfNotExists(clientInfoResponseDto)).thenReturn(validDto);

            AuthorizeResponseDto responseDto = securityService.tokenExchange(ConstUtil.CODE);

            assertEquals(accessTokenResponse.getToken(), responseDto.getJwtToken());
            assertEquals(validDto, responseDto.getClient());
            verify(keycloakService, never()).sendRestorePassword(ConstUtil.EMAIL);
        }

        @Test
        @DisplayName("Тест обновления токена")
        void testRefreshTokenSuccess() {
            RefreshTokenResponseDto expectedResponse = RefreshTokenResponseDtoUtil.getValidDto();
            when(keycloakService.refreshToken("refreshToken")).thenReturn(expectedResponse);

            RefreshTokenResponseDto response = securityService.refreshToken("refreshToken");

            assertEquals(expectedResponse.getAccessToken(), response.getAccessToken());
        }
    }

    @Nested
    @DisplayName("Дополнительные тесты")
    class AdditionalTests {

        @Test
        @DisplayName("Тест выхода из системы")
        void testLogoutSuccess() {
            securityService.logout("refreshToken");
            verify(keycloakService).logout("refreshToken");
        }

        @Test
        @DisplayName("Тест блокировки пользователя по email")
        void blockUserByEmail_shouldBlockUserSuccessfully() {
            UserRepresentation userRepresentation = new UserRepresentation();
            userRepresentation.setId(ConstUtil.KEYCLOAK_ID.toString());
            userRepresentation.setEmail(ConstUtil.EMAIL);
            userRepresentation.setEmailVerified(true);

            when(keycloakService.findUserByUsername(ConstUtil.EMAIL))
                    .thenReturn(userRepresentation);

            securityService.blockUserByEmail(ConstUtil.EMAIL);

            verify(keycloakService, times(1)).blockKeycloakUser(userRepresentation);
            verify(clientService, times(1)).blockClient(userRepresentation.getId(),
                    userRepresentation.isEmailVerified());
        }
    }
}
