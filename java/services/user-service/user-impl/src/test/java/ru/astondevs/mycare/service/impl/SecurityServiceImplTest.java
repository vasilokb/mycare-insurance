package ru.astondevs.mycare.service.impl;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.mockito.ArgumentMatchers.any;
import static org.mockito.ArgumentMatchers.eq;
import static org.mockito.Mockito.never;
import static org.mockito.Mockito.times;
import static org.mockito.Mockito.verify;
import static org.mockito.Mockito.verifyNoMoreInteractions;
import static org.mockito.Mockito.when;

import jakarta.persistence.EntityExistsException;
import java.util.UUID;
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
import ru.astondevs.mycare.dto.auth.request.AuthorizePhoneRequestDto;
import ru.astondevs.mycare.dto.auth.request.AuthorizeRequestDto;
import ru.astondevs.mycare.dto.auth.response.AuthorizeResponseDto;
import ru.astondevs.mycare.dto.auth.response.MessageUserResponseDto;
import ru.astondevs.mycare.dto.auth.request.RegisterCompanyUserRequestDto;
import ru.astondevs.mycare.dto.auth.request.RegisterEmployeeRequestDto;
import ru.astondevs.mycare.dto.auth.request.RegisterIndividualUserRequestDto;
import ru.astondevs.mycare.dto.auth.response.UserInfoResponseDto;
import ru.astondevs.mycare.dto.security.request.ChangePasswordRequestDto;
import ru.astondevs.mycare.dto.security.response.ChangePasswordResponseDto;
import ru.astondevs.mycare.dto.security.response.RefreshTokenResponseDto;
import ru.astondevs.mycare.dto.user.response.IndividualDto;
import ru.astondevs.mycare.exception.KeycloakUserAlreadyExistsException;
import ru.astondevs.mycare.exception.KeycloakUserCreationException;
import ru.astondevs.mycare.exception.KeycloakUserNotFoundException;
import ru.astondevs.mycare.exception.KeycloakUserVerificationException;
import ru.astondevs.mycare.service.KeycloakService;
import ru.astondevs.mycare.service.UserService;
import ru.astondevs.mycare.starterexceptionhandler.exception.ApplicationException;
import ru.astondevs.mycare.util.ConstantsUtil;
import ru.astondevs.mycare.utils.dto.request.ChangePasswordRequestDtoUtil;
import ru.astondevs.mycare.utils.dto.request.RegisterEmployeeRequestDtoUtil;
import ru.astondevs.mycare.utils.ConstUtil;
import ru.astondevs.mycare.utils.dto.BaseUserDtoUtil;
import ru.astondevs.mycare.utils.dto.UserRepresentationUtil;
import ru.astondevs.mycare.utils.dto.request.AuthorizePhoneRequestDtoUtil;
import ru.astondevs.mycare.utils.dto.request.AuthorizeRequestDtoUtil;
import ru.astondevs.mycare.utils.dto.request.RegisterCompanyUserRequestDtoUtil;
import ru.astondevs.mycare.utils.dto.request.RegisterIndividualUserRequestDtoUtil;
import ru.astondevs.mycare.utils.dto.request.AccessTokenResponseUtil;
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
    private UserService userService;

    @Nested
    @DisplayName("Тесты для регистрации пользователей")
    class RegistrationTests {

        @Test
        @DisplayName("Тест регистрации пользователя")
        void testRegisterIndividualUserReturnSuccess() {
            RegisterIndividualUserRequestDto requestDto = RegisterIndividualUserRequestDtoUtil.getValidDto();

            when(keycloakService.isUserExists(requestDto.getEmail())).thenReturn(false);
            when(userService.isUserWithPhoneExists(requestDto.getPhone())).thenReturn(false);
            when(keycloakService.createKeycloakUser(any())).thenReturn(ConstUtil.KEYCLOAK_ID);
            when(userService.createIndividualUser(requestDto, ConstUtil.KEYCLOAK_ID)).thenReturn(
                ConstUtil.USER_ID);

            MessageUserResponseDto responseDto = securityService.registerIndividualUser(requestDto);

            assertEquals(ConstUtil.INDIVIDUAL_USER_CREATE_EMAIL_SENT, responseDto.getMessage());
            assertEquals(ConstUtil.USER_ID, responseDto.getUserId());
            verify(userService).createIndividualUser(requestDto, ConstUtil.KEYCLOAK_ID);
            verify(keycloakService).createKeycloakUser(any());
        }

        @Test
        @DisplayName("Негативный тест регистрации пользователя, конфликт, если такой пользователь уже зарегистрирован")
        void testRegisterIndividualUser_IfExist_ReturnConflict() {
            RegisterIndividualUserRequestDto requestDto = RegisterIndividualUserRequestDtoUtil.getValidDto();

            when(keycloakService.isUserExists(requestDto.getEmail())).thenReturn(true);

            KeycloakUserCreationException exception = assertThrows(KeycloakUserCreationException.class, () ->
                securityService.registerIndividualUser(requestDto));

            assertEquals(ConstUtil.USERNAME_TAKEN, exception.getMessage());
            assertEquals(HttpStatus.INTERNAL_SERVER_ERROR, exception.getStatus());
            verify(userService, never()).createIndividualUser(requestDto, ConstUtil.KEYCLOAK_ID);
            verify(keycloakService, never()).createKeycloakUser(any());
        }

        @Test
        @DisplayName("Негативный тест регистрации пользователя, конфликт, если такой пользователь уже зарегистрирован")
        void testRegisterIndividualUser_IfCreateUserError_DeleteKeycloakUserAndReturnInternalServerError() {
            RegisterIndividualUserRequestDto requestDto = RegisterIndividualUserRequestDtoUtil.getValidDto();

            when(keycloakService.isUserExists(requestDto.getEmail())).thenReturn(false);
            when(keycloakService.createKeycloakUser(any())).thenReturn(ConstUtil.KEYCLOAK_ID);
            when(userService.createIndividualUser(requestDto, ConstUtil.KEYCLOAK_ID)).thenThrow(
                new EntityExistsException());

            ApplicationException exception = assertThrows(ApplicationException.class, () ->
                securityService.registerIndividualUser(requestDto));

            assertEquals(ConstUtil.FAILED_TO_CREATE_USER_IN_KEYCLOAK, exception.getErrorMessage());
            assertEquals(HttpStatus.INTERNAL_SERVER_ERROR, exception.getStatus());
            verify(userService).createIndividualUser(requestDto, ConstUtil.KEYCLOAK_ID);
            verify(keycloakService).createKeycloakUser(any());
            verify(keycloakService).deleteKeycloakUser(ConstUtil.KEYCLOAK_ID.toString());
        }

        @Test
        @DisplayName("Тест регистрации юр. лица")
        void testRegisterCompanyUserReturnSuccess() {
            RegisterCompanyUserRequestDto requestDto = RegisterCompanyUserRequestDtoUtil.getValidDto();

            when(keycloakService.isUserExists(requestDto.getEmail())).thenReturn(false);
            when(userService.isUserWithPhoneExists(requestDto.getPhone())).thenReturn(false);
            when(keycloakService.createKeycloakUser(any())).thenReturn(ConstUtil.KEYCLOAK_ID);
            when(userService.createCompanyUser(requestDto, ConstUtil.KEYCLOAK_ID)).thenReturn(
                ConstUtil.USER_ID);

            MessageUserResponseDto responseDto = securityService.registerCompanyUser(requestDto);

            assertEquals(ConstUtil.COMPANY_USER_CREATE_EMAIL_SENT, responseDto.getMessage());
            assertEquals(ConstUtil.USER_ID, responseDto.getUserId());
            verify(userService).createCompanyUser(requestDto, ConstUtil.KEYCLOAK_ID);
            verify(keycloakService).createKeycloakUser(any());
        }

        @Test
        @DisplayName("Негативный тест регистрации юр. лица, конфликт, если такой пользователь уже зарегистрирован")
        void testRegisterCompanyUser_IfExist_ReturnConflict() {
            RegisterCompanyUserRequestDto requestDto = RegisterCompanyUserRequestDtoUtil.getValidDto();

            when(keycloakService.isUserExists(requestDto.getEmail())).thenReturn(true);

            KeycloakUserAlreadyExistsException exception = assertThrows(
                KeycloakUserAlreadyExistsException.class, () ->
                securityService.registerCompanyUser(requestDto));

            assertEquals(ConstUtil.USERNAME_TAKEN, exception.getMessage());
            assertEquals(HttpStatus.CONFLICT, exception.getStatus());
            verify(userService, never()).createCompanyUser(requestDto, ConstUtil.KEYCLOAK_ID);
            verify(keycloakService, never()).createKeycloakUser(any());
        }

        @Test
        @DisplayName("Негативный тест регистрации пользователя, конфликт, если такой пользователь уже зарегистрирован")
        void testRegisterCompanyUser_IfCreateUserError_DeleteKeycloakUserAndReturnInternalServerError() {
            RegisterCompanyUserRequestDto requestDto = RegisterCompanyUserRequestDtoUtil.getValidDto();

            when(keycloakService.isUserExists(requestDto.getEmail())).thenReturn(false);
            when(keycloakService.createKeycloakUser(any())).thenReturn(ConstUtil.KEYCLOAK_ID);
            when(userService.createCompanyUser(requestDto, ConstUtil.KEYCLOAK_ID)).thenThrow(
                new EntityExistsException());

            KeycloakUserCreationException exception = assertThrows(KeycloakUserCreationException.class, () ->
                securityService.registerCompanyUser(requestDto));

            assertEquals(ConstUtil.FAILED_TO_CREATE_USER_IN_KEYCLOAK, exception.getMessage());
            assertEquals(HttpStatus.INTERNAL_SERVER_ERROR, exception.getStatus());
            verify(userService).createCompanyUser(requestDto, ConstUtil.KEYCLOAK_ID);
            verify(keycloakService).createKeycloakUser(any());
            verify(keycloakService).deleteKeycloakUser(ConstUtil.KEYCLOAK_ID.toString());
        }

        @Test
        @DisplayName("Тест проверяет нормальную регистрацию сотрудника")
        void registerEmployeeUserSuccess() {
            RegisterEmployeeRequestDto dto = RegisterEmployeeRequestDtoUtil.getValidEmployeeRequest();

            UUID keycloakId = UUID.randomUUID();
            UUID userId = UUID.randomUUID();

            when(keycloakService.isUserExists(dto.email())).thenReturn(false);
            when(userService.isUserWithPhoneExists(dto.phone())).thenReturn(false);
            when(keycloakService.createKeycloakUser(any())).thenReturn(keycloakId);
            when(userService.createEmployeeUser(dto, keycloakId)).thenReturn(userId);

            MessageUserResponseDto response = securityService.registerEmployeeUser(dto);

            assertEquals(userId, response.getUserId());
            assertEquals(ConstantsUtil.EMPLOYEE_USER_CREATE_EMAIL_SENT, response.getMessage());

            verify(keycloakService).verifyEmail(keycloakId.toString());
        }

        @Test
        @DisplayName("Если пользователь с телефоном уже существует, бросается EntityExistsException")
        void registerEmployeeUserThrowsWhenPhoneExists() {
            RegisterEmployeeRequestDto dto = RegisterEmployeeRequestDtoUtil.getValidEmployeeRequest();

            when(keycloakService.isUserExists(dto.email())).thenReturn(false);
            when(userService.isUserWithPhoneExists(dto.phone())).thenReturn(true);

            ApplicationException exception = assertThrows(ApplicationException.class,
                () -> securityService.registerEmployeeUser(dto));

            assertEquals(ConstantsUtil.USERNAME_TAKEN, exception.getErrorMessage());

            verify(keycloakService).isUserExists(dto.email());
            verify(userService).isUserWithPhoneExists(dto.phone());
            verifyNoMoreInteractions(keycloakService, userService);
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

            AuthorizeResponseDto expectedResponse = AuthorizeResponseDtoUtil.getIndividualAuthorizeResponseDto();
            IndividualDto validIndividualDto = BaseUserDtoUtil.getValidIndividualDto();

            when(keycloakService.findUserByUsername(requestDto.email())).thenReturn(
                userRepresentation);
            when(keycloakService.authorize(eq(requestDto.password()), eq(userRepresentation)))
                .thenReturn(expectedResponse);
            when(userService.getByKeycloakId(any())).thenReturn(validIndividualDto);

            AuthorizeResponseDto responseDto = securityService.authorizeUser(requestDto);

            assertEquals(validIndividualDto, responseDto.getUser());
            assertEquals(expectedResponse.getJwtToken(), responseDto.getJwtToken());
            verify(userService).getByKeycloakId(ConstUtil.KEYCLOAK_ID.toString());
            verify(keycloakService).findUserByUsername(requestDto.email());
            verify(keycloakService).authorize(eq(requestDto.password()), eq(userRepresentation));
        }

        @Test
        @DisplayName("Тест авторизации пользователя по телефону")
        void testAuthorizeUserByPhoneReturnSuccess() {
            AuthorizePhoneRequestDto requestDto = AuthorizePhoneRequestDtoUtil.getValidDto();
            UserRepresentation userRepresentation = UserRepresentationUtil.getValidUserRepresentation();

            AuthorizeResponseDto expectedResponse = AuthorizeResponseDtoUtil.getIndividualAuthorizeResponseDto();
            IndividualDto validIndividualDto = BaseUserDtoUtil.getValidIndividualDto();

            when(userService.getByPhone(requestDto.phone())).thenReturn(validIndividualDto);
            when(
                keycloakService.findUserById(
                    validIndividualDto.getKeycloakId().toString())).thenReturn(
                userRepresentation);
            when(keycloakService.authorize(eq(requestDto.password()), eq(userRepresentation)))
                .thenReturn(expectedResponse);

            AuthorizeResponseDto responseDto = securityService.authorizeUserByPhone(requestDto);

            assertEquals(validIndividualDto, responseDto.getUser());
            assertEquals(expectedResponse.getJwtToken(), responseDto.getJwtToken());
            verify(userService).getByPhone(requestDto.phone());
            verify(keycloakService).findUserById(validIndividualDto.getKeycloakId().toString());
            verify(keycloakService).authorize(eq(requestDto.password()), eq(userRepresentation));
        }

        @Test
        @DisplayName("Негативный тест авторизации пользователя, доступ запрещен, если пользователь не верифицирован")
        void testAuthorizeUser_whenNotVerified_ReturnForbidden() {
            AuthorizeRequestDto requestDto = AuthorizeRequestDtoUtil.getValidDto();
            UserRepresentation userRepresentation = UserRepresentationUtil.getNotVerifiedUserRepresentation();

            when(keycloakService.findUserByUsername(eq(requestDto.email()))).thenReturn(
                userRepresentation);

            KeycloakUserVerificationException exception = assertThrows(KeycloakUserVerificationException.class,
                () -> securityService.authorizeUser(requestDto));

            assertEquals(ConstUtil.ERROR_VERIFICATION, exception.getMessage());
            assertEquals(HttpStatus.FORBIDDEN, exception.getStatus());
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

            KeycloakUserVerificationException exception = assertThrows(KeycloakUserVerificationException.class,
                () -> securityService.authorizeUser(requestDto));

            assertEquals(ConstUtil.ERROR_FORBIDDEN, exception.getMessage());
            assertEquals(HttpStatus.FORBIDDEN, exception.getStatus());
            verify(keycloakService).findUserByUsername(eq(requestDto.email()));
            verify(keycloakService, never()).authorize(eq(requestDto.password()),
                eq(userRepresentation));
            verify(keycloakService, never()).verifyEmail(eq(userRepresentation.getId()));
        }

        @Test
        @DisplayName("Негативный тест авторизации пользователя по телефону, доступ запрещен, если пользователь не верифицирован")
        void testAuthorizeUserByPhone_whenNotVerified_ReturnForbidden() {
            AuthorizeRequestDto requestDto = AuthorizeRequestDtoUtil.getValidDto();
            UserRepresentation userRepresentation = UserRepresentationUtil.getNotVerifiedUserRepresentation();

            when(keycloakService.findUserByUsername(eq(requestDto.email()))).thenReturn(
                userRepresentation);

            KeycloakUserVerificationException exception = assertThrows(KeycloakUserVerificationException.class,
                () -> securityService.authorizeUser(requestDto));

            assertEquals(ConstUtil.ERROR_VERIFICATION, exception.getMessage());
            assertEquals(HttpStatus.FORBIDDEN, exception.getStatus());
            verify(keycloakService).findUserByUsername(eq(requestDto.email()));
            verify(keycloakService, never()).authorize(eq(requestDto.password()),
                eq(userRepresentation));
            verify(keycloakService).verifyEmail(eq(userRepresentation.getId()));
        }

        @Test
        @DisplayName("Негативный тест авторизации пользователя по телефону, доступ запрещен, если пользователь не активен")
        void testAuthorizeUserByPhone_whenNotEnabled_ReturnForbidden() {
            AuthorizeRequestDto requestDto = AuthorizeRequestDtoUtil.getValidDto();
            UserRepresentation userRepresentation = UserRepresentationUtil.getNotEnabledUserRepresentation();

            when(keycloakService.findUserByUsername(eq(requestDto.email()))).thenReturn(
                userRepresentation);

            KeycloakUserVerificationException exception = assertThrows(KeycloakUserVerificationException.class,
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
            when(keycloakService.isUserExists(ConstUtil.LOGIN)).thenReturn(true);
            when(keycloakService.sendRestorePassword(ConstUtil.LOGIN)).thenReturn(
                ConstUtil.USER_ID);

            MessageUserResponseDto responseDto = securityService.restorePassword(ConstUtil.LOGIN);

            assertEquals(ConstUtil.RESET_PASSWORD_EMAIL_MESSAGE, responseDto.getMessage());
            assertEquals(ConstUtil.USER_ID, responseDto.getUserId());
            verify(keycloakService).sendRestorePassword(ConstUtil.LOGIN);
        }

        @Test
        @DisplayName("Негативный тест восстановления пароля, ошибка, если пользователя нет")
        void testRestorePassword_whenUserNotExist_ReturnNotFound() {
            when(keycloakService.isUserExists(ConstUtil.LOGIN)).thenReturn(false);

            KeycloakUserNotFoundException exception = assertThrows(KeycloakUserNotFoundException.class, () ->
                securityService.restorePassword(ConstUtil.LOGIN));

            assertEquals(ConstUtil.NOT_FOUND_USER_BY_EMAIL, exception.getMessage());
            assertEquals(HttpStatus.NOT_FOUND, exception.getStatus());
            verify(keycloakService, never()).sendRestorePassword(ConstUtil.LOGIN);
        }

        @Test
        @DisplayName("Тест смены пароля")
        void testChangePasswordSuccess() {
            ChangePasswordRequestDto requestDto = ChangePasswordRequestDtoUtil.getChangePasswordRequestDto();
            IndividualDto userDto = BaseUserDtoUtil.getValidIndividualDto();
            UserRepresentation userRepresentation = UserRepresentationUtil.getValidUserRepresentation();
            ChangePasswordResponseDto expectedResponse = new ChangePasswordResponseDto(
                "newPass!1234");

            when(userService.getById(requestDto.userId())).thenReturn(userDto);
            when(keycloakService.findUserById(userDto.getKeycloakId().toString())).thenReturn(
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
            UserInfoResponseDto userInfoResponseDto = UserInfoResponseDtoUtil.getValid();
            IndividualDto dto = BaseUserDtoUtil.getValidIndividualDto();

            when(keycloakService.exchangeToken(ConstUtil.CODE)).thenReturn(accessTokenResponse);
            when(keycloakService.findUserInfoByToken(accessTokenResponse.getToken())).thenReturn(
                userInfoResponseDto);
            when(userService.createUserIfNotExists(userInfoResponseDto)).thenReturn(dto);

            AuthorizeResponseDto responseDto = securityService.tokenExchange(ConstUtil.CODE);

            assertEquals(accessTokenResponse.getToken(), responseDto.getJwtToken());
            assertEquals(dto, responseDto.getUser());
            verify(keycloakService, never()).sendRestorePassword(ConstUtil.LOGIN);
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
            userRepresentation.setEmail(ConstUtil.LOGIN);
            userRepresentation.setEmailVerified(true);

            when(keycloakService.findUserByUsername(ConstUtil.LOGIN))
                .thenReturn(userRepresentation);

            securityService.blockUserByEmail(ConstUtil.LOGIN);

            verify(keycloakService, times(1)).blockKeycloakUser(userRepresentation);
            verify(userService, times(1)).blockUser(userRepresentation.getId(),
                userRepresentation.isEmailVerified());
        }
    }
}
