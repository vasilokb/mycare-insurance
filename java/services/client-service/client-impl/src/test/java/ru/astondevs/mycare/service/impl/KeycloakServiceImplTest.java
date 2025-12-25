package ru.astondevs.mycare.service.impl;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.mockito.ArgumentMatchers.any;
import static org.mockito.ArgumentMatchers.anyString;
import static org.mockito.ArgumentMatchers.argThat;
import static org.mockito.ArgumentMatchers.eq;
import static org.mockito.Mockito.doThrow;
import static org.mockito.Mockito.never;
import static org.mockito.Mockito.times;
import static org.mockito.Mockito.verify;
import static org.mockito.Mockito.verifyNoInteractions;
import static org.mockito.Mockito.when;

import jakarta.ws.rs.NotAuthorizedException;
import java.net.URISyntaxException;
import java.util.List;
import java.util.UUID;
import joptsimple.internal.Strings;
import org.junit.Assert;
import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Nested;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.keycloak.admin.client.Keycloak;
import org.keycloak.admin.client.resource.RealmResource;
import org.keycloak.admin.client.resource.UserResource;
import org.keycloak.admin.client.resource.UsersResource;
import org.keycloak.admin.client.token.TokenManager;
import org.keycloak.representations.AccessTokenResponse;
import org.keycloak.representations.idm.UserRepresentation;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;
import org.springframework.http.HttpEntity;
import org.springframework.http.HttpMethod;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.util.MultiValueMap;
import org.springframework.web.client.HttpClientErrorException;
import org.springframework.web.client.RestTemplate;
import ru.astondevs.mycare.config.KeycloakConfig;
import ru.astondevs.mycare.dto.auth.response.AuthorizeResponseDto;
import ru.astondevs.mycare.dto.auth.response.ClientInfoResponseDto;
import ru.astondevs.mycare.dto.security.response.ChangePasswordResponseDto;
import ru.astondevs.mycare.dto.security.response.RefreshTokenResponseDto;
import ru.astondevs.mycare.exception.ClientNotFoundException;
import ru.astondevs.mycare.exception.auth.ClientAuthorizationException;
import ru.astondevs.mycare.exception.auth.CustomBadRequestException;
import ru.astondevs.mycare.exception.auth.KeycloakUserCreationException;
import ru.astondevs.mycare.utils.ConstUtil;
import ru.astondevs.mycare.utils.dto.response.AccessTokenResponseUtil;
import ru.astondevs.mycare.utils.dto.response.ResponseUtil;
import ru.astondevs.mycare.utils.dto.response.UserInfoResponseDtoUtil;

@ExtendWith(MockitoExtension.class)
@DisplayName("Тестирование KeycloakServiceImpl")
class KeycloakServiceImplTest {

    @InjectMocks
    private KeycloakServiceImpl keycloakService;

    @Mock
    private KeycloakConfig keycloakConfig;

    @Mock
    private Keycloak keycloakClient;

    @Mock
    private RestTemplate restTemplate;

    @Mock
    private TokenManager tokenManager;

    @Mock
    private RealmResource realmResource;

    @Mock
    private UserResource userResource;

    @Mock
    private UsersResource usersResource;

    private final UserRepresentation user = new UserRepresentation();

    @BeforeEach
    void setUp() {
        user.setUsername(ConstUtil.EMAIL);
        user.setId(ConstUtil.TEST_CLIENT_ID.toString());
    }

    @Nested
    @DisplayName("Тесты для createKeycloakUser")
    class CreateKeycloakUserTests {

        @Test
        @DisplayName("Тест создание пользователя keycloak")
        void testCreateKeycloakUserReturnSuccess() throws URISyntaxException {
            mockKeycloakUserResources();
            when(usersResource.create(any())).thenReturn(ResponseUtil.getCreatedResponse());
            when(realmResource.users().get(any(String.class))).thenReturn(userResource);
            when(userResource.toRepresentation()).thenReturn(user);

            UUID userId = keycloakService.createKeycloakUser(user, ConstUtil.TEST_CLIENT_ID);

            assertEquals(ConstUtil.TEST_CLIENT_ID, userId);
            verify(realmResource, times(3)).users();
            verify(usersResource).create(any());
        }

        @Test
        @DisplayName("Негативный тест создание пользователя keycloak")
        void testCreateKeycloakUser_whenNotCreated_ReturnException() {
            mockKeycloakUserResources();
            when(usersResource.create(any())).thenReturn(ResponseUtil.getErrorResponse());

            KeycloakUserCreationException applicationException = assertThrows(
                KeycloakUserCreationException.class,
                () -> keycloakService.createKeycloakUser(user, ConstUtil.TEST_CLIENT_ID));

            assertEquals(HttpStatus.INTERNAL_SERVER_ERROR, applicationException.getStatus());
            assertEquals(ConstUtil.FAILED_TO_CREATE_USER_IN_KEYCLOAK,
                applicationException.getMessage());
            verify(usersResource).create(any());
        }
    }

    @Nested
    @DisplayName("Тесты для authorize")
    class AuthorizeTests {

        @Test
        @DisplayName("Тест авторизации пользователя keycloak")
        void testAuthorizeReturnSuccess() {
            when(keycloakConfig.authorize(ConstUtil.EMAIL, ConstUtil.PASSWORD)).thenReturn(
                keycloakClient);
            when(keycloakClient.tokenManager()).thenReturn(tokenManager);
            when(tokenManager.getAccessToken()).thenReturn(
                AccessTokenResponseUtil.getAccessTokenResponse());

            AuthorizeResponseDto dto = keycloakService.authorize(ConstUtil.PASSWORD, user);

            assertEquals(ConstUtil.JWT_TOKEN, dto.getJwtToken());
            assertEquals(ConstUtil.BASE_ROLE, dto.getClientRole());
            verify(keycloakClient).tokenManager();
            verify(keycloakConfig).authorize(ConstUtil.EMAIL, ConstUtil.PASSWORD);
        }

        @Test
        @DisplayName("Негативный тест авторизации пользователя keycloak, если пароль неверный")
        void testAuthorize_whenNotMatchPassword_ReturnUnauthorized() {
            when(keycloakConfig.authorize(ConstUtil.EMAIL, ConstUtil.PASSWORD))
                .thenThrow(new NotAuthorizedException(ResponseUtil.getErrorNotAuthorizeResponse()));

            ClientAuthorizationException exception = assertThrows(
                ClientAuthorizationException.class, () ->
                    keycloakService.authorize(ConstUtil.PASSWORD, user));

            assertEquals(HttpStatus.UNAUTHORIZED, exception.getStatus());
            assertEquals(ConstUtil.NOT_MATCH_PASSWORD_MESSAGE, exception.getMessage());
        }

        @Test
        @DisplayName("Негативный тест авторизации пользователя keycloak, если аккаунт не верифицирован")
        void testAuthorize_whenBadRequest_ReturnBadRequest() {
            when(keycloakConfig.authorize(ConstUtil.EMAIL, ConstUtil.PASSWORD))
                .thenThrow(new CustomBadRequestException(ConstUtil.ERROR_VERIFICATION));

            CustomBadRequestException exception = assertThrows(CustomBadRequestException.class,
                () ->
                    keycloakService.authorize(ConstUtil.PASSWORD, user));

            assertEquals(HttpStatus.BAD_REQUEST, exception.getStatus());
            assertEquals(ConstUtil.ERROR_VERIFICATION, exception.getMessage());
        }
    }

    @Nested
    @DisplayName("Тесты для exchangeToken")
    class ExchangeTokenTests {

        @Test
        @DisplayName("Тест обмена токена Google на jwt")
        void testExchangeTokenReturnSuccess() {
            when(keycloakConfig.getTokenUrl()).thenReturn(ConstUtil.TOKEN_URL);
            when(restTemplate.exchange(eq(ConstUtil.TOKEN_URL), eq(HttpMethod.POST), any(),
                eq(AccessTokenResponse.class))).thenReturn(
                ResponseEntity.ok(AccessTokenResponseUtil.getAccessTokenResponse()));

            AccessTokenResponse dto = keycloakService.exchangeToken(ConstUtil.CODE);

            assertEquals(ConstUtil.JWT_TOKEN, dto.getToken());
            verify(restTemplate).exchange(eq(ConstUtil.TOKEN_URL), eq(HttpMethod.POST), any(),
                eq(AccessTokenResponse.class));
        }
    }

    @Nested
    @DisplayName("Тесты для поиска пользователей")
    class FindUserTests {

        @Test
        @DisplayName("Тест поиска пользователя keycloak по username")
        void testFindByUsernameReturnSuccess() {
            mockKeycloakUserResources();
            when(usersResource.searchByUsername(ConstUtil.EMAIL, true)).thenReturn(List.of(user));

            UserRepresentation responseUser = keycloakService.findUserByUsername(ConstUtil.EMAIL);

            assertEquals(user.getUsername(), responseUser.getUsername());
            verify(usersResource).searchByUsername(ConstUtil.EMAIL, true);

        }

        @Test
        @DisplayName("Негативный Тест поиска пользователя keycloak по username, пользователь не найден")
        void testFindByUsername_whenNotFoundUser_ReturnNotFound() {
            mockKeycloakUserResources();
            when(usersResource.searchByUsername(ConstUtil.EMAIL, true)).thenReturn(List.of());

            ClientNotFoundException exception = assertThrows(ClientNotFoundException.class, () ->
                keycloakService.findUserByUsername(ConstUtil.EMAIL));

            assertEquals(ConstUtil.NOT_FOUND_USER_BY_EMAIL, exception.getMessage());
        }

        @Test
        @DisplayName("Негативный Тест поиска пользователя keycloak по username, username пустой")
        void testFindByUsername_whenBlankUsername_ReturnBadRequest() {
            CustomBadRequestException exception = assertThrows(CustomBadRequestException.class,
                () ->
                    keycloakService.findUserByUsername(Strings.EMPTY));

            assertEquals(ConstUtil.USERNAME_BLANK_EXCEPTION_MESSAGE, exception.getMessage());
            verify(usersResource, never()).search(ConstUtil.EMAIL);
        }

        @Test
        @DisplayName("Тест поиска пользователя keycloak по id")
        void testFindByIdReturnSuccess() {
            mockKeycloakUserResources();
            when(usersResource.get(ConstUtil.TEST_CLIENT_ID.toString())).thenReturn(userResource);
            when(userResource.toRepresentation()).thenReturn(user);

            UserRepresentation response = keycloakService.findUserById(
                ConstUtil.TEST_CLIENT_ID.toString());

            assertEquals(user.getUsername(), response.getUsername());
            verify(usersResource).get(ConstUtil.TEST_CLIENT_ID.toString());
        }

        @Test
        @DisplayName("Негативный Тест поиска пользователя keycloak по Id, Id пустой")
        void testFindById_whenBlankUsername_ReturnBadRequest() {
            CustomBadRequestException exception = assertThrows(CustomBadRequestException.class,
                () ->
                    keycloakService.findUserById(Strings.EMPTY));

            assertEquals(ConstUtil.BLANK_ID_EXCEPTION_MESSAGE, exception.getMessage());
            verifyNoInteractions(usersResource);
        }

        @Test
        @DisplayName("Негативный Тест поиска пользователя keycloak по Id, пользователь не найден")
        void testFindById_whenNotFoundUser_ReturnNotFound() {
            mockKeycloakUserResources();
            when(usersResource.get(ConstUtil.TEST_CLIENT_ID.toString())).thenReturn(null);

            ClientNotFoundException exception = assertThrows(ClientNotFoundException.class, () ->
                keycloakService.findUserById(ConstUtil.TEST_CLIENT_ID.toString()));

            assertEquals(ConstUtil.NOT_FOUND_USER_BY_KEYCLOAK_ID, exception.getMessage());
        }
    }

    @Nested
    @DisplayName("Тесты для работы с токенами")
    class TokenTests {

        @Test
        @DisplayName("Тест поиска пользователя keycloak по токену")
        void testFindUserInfoByTokenReturnSuccess() {
            ClientInfoResponseDto expectedResponse = UserInfoResponseDtoUtil.getValid();
            when(keycloakConfig.getUserInfoUrl()).thenReturn(ConstUtil.USERINFO_URL);
            when(restTemplate.exchange(eq(ConstUtil.USERINFO_URL), eq(HttpMethod.GET), any(),
                eq(ClientInfoResponseDto.class))).thenReturn(ResponseEntity.ok(expectedResponse));

            ClientInfoResponseDto response = keycloakService.findUserInfoByToken(
                ConstUtil.JWT_TOKEN);

            assertEquals(expectedResponse.getUsername(), response.getUsername());
            assertEquals(expectedResponse.getEmail(), response.getEmail());

            verify(restTemplate).exchange(eq(ConstUtil.USERINFO_URL), eq(HttpMethod.GET), any(),
                eq(ClientInfoResponseDto.class));
        }

        @Test
        @DisplayName("Негативный тест поиска пользователя keycloak по токену, когда токен пустой")
        void testFindUserInfoByToken_whenBlankToken_ReturnBadRequest() {
            CustomBadRequestException exception = assertThrows(CustomBadRequestException.class,
                () ->
                    keycloakService.findUserInfoByToken(Strings.EMPTY));

            assertEquals(ConstUtil.BLANK_TOKEN_EXCEPTION_MESSAGE, exception.getMessage());
            assertEquals(HttpStatus.BAD_REQUEST, exception.getStatus());
            verify(restTemplate, never()).exchange(eq(ConstUtil.USERINFO_URL), eq(HttpMethod.GET),
                any(),
                eq(ClientInfoResponseDto.class));
        }

        @Test
        @DisplayName("Тест успешного обновления токена через refreshToken")
        void testRefreshTokenReturnValidDto() {
            when(keycloakConfig.getTokenUrl()).thenReturn(ConstUtil.TOKEN_URL);
            when(restTemplate.exchange(anyString(), eq(HttpMethod.POST), any(),
                eq(AccessTokenResponse.class)))
                .thenReturn(ResponseEntity.ok(AccessTokenResponseUtil.getAccessTokenResponse()));

            RefreshTokenResponseDto dto = keycloakService.refreshToken("refresh-token");

            Assertions.assertNotNull(dto);
            assertEquals(ConstUtil.JWT_TOKEN, dto.getAccessToken());
        }

        @Test
        @DisplayName("Тест обновления токенов с ошибкой")
        void testRefreshTokenFailure() {
            when(keycloakConfig.getTokenUrl()).thenReturn(ConstUtil.TOKEN_URL);
            when(restTemplate.exchange(anyString(), eq(HttpMethod.POST), any(),
                eq(AccessTokenResponse.class)))
                .thenThrow(new HttpClientErrorException(HttpStatus.UNAUTHORIZED));

            ClientAuthorizationException exception = assertThrows(
                ClientAuthorizationException.class,
                () -> keycloakService.refreshToken("invalid-token"));

            assertEquals(HttpStatus.UNAUTHORIZED, exception.getStatus());
        }
    }

    @Nested
    @DisplayName("Тесты для работы с email")
    class EmailTests {

        @Test
        @DisplayName("Тест отправки верификации keycloak")
        void testVerifyEmailSuccess() {
            mockKeycloakUserResources();
            when(usersResource.get(ConstUtil.TEST_CLIENT_ID.toString())).thenReturn(userResource);

            keycloakService.verifyEmail(ConstUtil.TEST_CLIENT_ID.toString());

            verify(userResource).sendVerifyEmail();
        }

        @Test
        @DisplayName("Тест отправки восстановления пароля keyclock")
        void testSendRestorePasswordSuccess() {
            mockKeycloakUserResources();
            when(usersResource.get(ConstUtil.TEST_CLIENT_ID.toString())).thenReturn(userResource);
            when(usersResource.searchByUsername(ConstUtil.EMAIL, true)).thenReturn(List.of(user));

            keycloakService.sendRestorePassword(ConstUtil.EMAIL);

            verify(userResource).executeActionsEmail(List.of(
                ConstUtil.KEYCLOAK_UPDATE_PASSWORD_ACTION));
        }
    }

    @Nested
    @DisplayName("Тесты для logout")
    class LogoutTests {

        @Test
        @DisplayName("Тест успешного выхода из системы")
        void testLogoutSuccess() {
            String refreshToken = "valid_refresh_token";

            when(keycloakConfig.getUrl()).thenReturn("http://keycloak");
            when(keycloakConfig.getRealm()).thenReturn("test_realm");
            when(keycloakConfig.getClientId()).thenReturn("test_client");
            when(keycloakConfig.getClientSecret()).thenReturn("test_secret");

            keycloakService.logout(refreshToken);

            verify(restTemplate).exchange(
                eq("http://keycloak/realms/test_realm/protocol/openid-connect/logout"),
                eq(HttpMethod.POST),
                argThat((HttpEntity<MultiValueMap<String, String>> entity) -> {
                    MultiValueMap<String, String> body = entity.getBody();
                    return body != null &&
                           body.getFirst("client_id").equals("test_client") &&
                           body.getFirst("client_secret").equals("test_secret") &&
                           body.getFirst("refresh_token").equals("valid_refresh_token");
                }),
                eq(Void.class)
            );
        }

        @Test
        @DisplayName("Тест выхода из системы с ошибкой")
        void testLogoutFailure() {

            String refreshToken = "invalid_refresh_token";

            when(keycloakConfig.getUrl()).thenReturn("http://keycloak");
            when(keycloakConfig.getRealm()).thenReturn("test_realm");
            when(keycloakConfig.getClientId()).thenReturn("test_client");
            when(keycloakConfig.getClientSecret()).thenReturn("test_secret");

            doThrow(new HttpClientErrorException(HttpStatus.BAD_REQUEST))
                .when(restTemplate).exchange(
                    anyString(),
                    eq(HttpMethod.POST),
                    any(),
                    eq(Void.class)
                );

            CustomBadRequestException exception = assertThrows(CustomBadRequestException.class,
                () -> keycloakService.logout(refreshToken));

            assertEquals(HttpStatus.BAD_REQUEST, exception.getStatus());
            assertEquals("Failed to logout", exception.getMessage());
        }
    }

    @Nested
    @DisplayName("Тесты для deleteKeycloakUser")
    class DeleteUserTests {

        @Test
        @DisplayName("Тест проверяет, что существующий пользователь нормально удаляется")
        void deleteKeycloakUserWhenUserExists() {
            mockKeycloakUserResources();
            when(usersResource.get(ConstUtil.TEST_CLIENT_ID.toString())).thenReturn(userResource);

            UserRepresentation userRepresentation = new UserRepresentation();
            when(userResource.toRepresentation()).thenReturn(userRepresentation);

            keycloakService.deleteKeycloakUser(String.valueOf(ConstUtil.TEST_CLIENT_ID));

            verify(usersResource).get(ConstUtil.TEST_CLIENT_ID.toString());
            verify(userResource).toRepresentation();
            verify(userResource).remove();
        }

        @Test
        @DisplayName("Тест проверяет, что  ловим ошибку при удалении несуществующего пользователя")
        void deleteKeycloakUserWhenUserNotFound() {
            when(keycloakConfig.getRealm()).thenReturn(ConstUtil.REALM);
            when(keycloakClient.realm(ConstUtil.REALM)).thenReturn(realmResource);
            when(realmResource.users()).thenReturn(usersResource);
            when(usersResource.get(String.valueOf(ConstUtil.TEST_CLIENT_ID))).thenReturn(
                userResource);
            when(userResource.toRepresentation()).thenReturn(null);

            Assert.assertThrows(ClientNotFoundException.class, () ->
                keycloakService.deleteKeycloakUser(String.valueOf(ConstUtil.TEST_CLIENT_ID))
            );
        }
    }

    @Nested
    @DisplayName("Дополнительные тесты")
    class AdditionalTests {

        @Test
        @DisplayName("Тест проверки существования пользователя")
        void testIsUserExists() {
            mockKeycloakUserResources();
            when(usersResource.search(ConstUtil.EMAIL)).thenReturn(List.of(user));

            boolean exists = keycloakService.isUserExists(ConstUtil.EMAIL);

            Assertions.assertTrue(exists);
            verify(usersResource).search(ConstUtil.EMAIL);
        }

        @Test
        @DisplayName("Тест блокировки пользователя")
        void testBlockKeycloakUser() {
            mockKeycloakUserResources();
            when(usersResource.get(user.getId())).thenReturn(userResource);

            keycloakService.blockKeycloakUser(user);

            verify(userResource).update(user);
            Assertions.assertFalse(user.isEnabled());
        }

        @Test
        @DisplayName("Тест смены пароля")
        void testChangeUserPassword() {
            mockKeycloakUserResources();
            when(usersResource.get(user.getId())).thenReturn(userResource);
            when(keycloakConfig.authorize(anyString(), anyString())).thenReturn(keycloakClient);
            when(keycloakClient.tokenManager()).thenReturn(tokenManager);

            ChangePasswordResponseDto response =
                keycloakService.changeUserPassword("old", "new", user);

            Assertions.assertNotNull(response);
            assertEquals("new", response.getNewPassword());
            verify(userResource).resetPassword(any());
        }
    }

    private void mockKeycloakUserResources() {
        when(keycloakClient.realm(any())).thenReturn(realmResource);
        when(realmResource.users()).thenReturn(usersResource);
    }
}
