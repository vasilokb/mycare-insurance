package ru.astondevs.mycare.service.impl;

import static ru.astondevs.mycare.util.ConstantsUtil.EXCEPTION_MESSAGE_PATTERN;

import io.micrometer.common.util.StringUtils;
import jakarta.ws.rs.BadRequestException;
import jakarta.ws.rs.NotAuthorizedException;
import jakarta.ws.rs.core.Response;
import java.text.MessageFormat;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.UUID;
import lombok.extern.slf4j.Slf4j;
import org.keycloak.admin.client.Keycloak;
import org.keycloak.admin.client.resource.RealmResource;
import org.keycloak.admin.client.resource.UserResource;
import org.keycloak.admin.client.resource.UsersResource;
import org.keycloak.representations.AccessTokenResponse;
import org.keycloak.representations.idm.RoleRepresentation;
import org.keycloak.representations.idm.UserRepresentation;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.http.HttpEntity;
import org.springframework.http.HttpHeaders;
import org.springframework.http.HttpMethod;
import org.springframework.http.HttpStatus;
import org.springframework.http.MediaType;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Service;
import org.springframework.util.LinkedMultiValueMap;
import org.springframework.util.MultiValueMap;
import org.springframework.web.client.HttpClientErrorException;
import org.springframework.web.client.HttpStatusCodeException;
import org.springframework.web.client.RestTemplate;
import ru.astondevs.mycare.config.KeycloakConfig;
import ru.astondevs.mycare.dto.auth.request.Submit2faRequestDto;
import ru.astondevs.mycare.dto.auth.request.Verify2faRequestDto;
import ru.astondevs.mycare.dto.auth.response.AuthorizeResponseDto;
import ru.astondevs.mycare.dto.auth.response.EmployeeInfoResponseDto;
import ru.astondevs.mycare.dto.auth.response.QrResponseDto;
import ru.astondevs.mycare.dto.auth.response.Submit2faResponseDto;
import ru.astondevs.mycare.dto.auth.response.Verify2faResponseDto;
import ru.astondevs.mycare.dto.security.response.ChangePasswordResponseDto;
import ru.astondevs.mycare.dto.security.response.RefreshTokenResponseDto;
import ru.astondevs.mycare.exception.auth.AuthenticationFailedException;
import ru.astondevs.mycare.exception.auth.InvalidPasswordException;
import ru.astondevs.mycare.exception.auth.KeycloakAccessTokenException;
import ru.astondevs.mycare.exception.auth.KeycloakGetQrException;
import ru.astondevs.mycare.exception.auth.KeycloakSubmit2FaException;
import ru.astondevs.mycare.exception.auth.KeycloakUserCreationException;
import ru.astondevs.mycare.exception.auth.KeycloakUserDeletionException;
import ru.astondevs.mycare.exception.auth.LogoutFailedException;
import ru.astondevs.mycare.exception.auth.VerificationFailedException;
import ru.astondevs.mycare.exception.general.BlankUsernameException;
import ru.astondevs.mycare.exception.general.EmployeeNotFoundException;
import ru.astondevs.mycare.exception.security.BlankAccessTokenException;
import ru.astondevs.mycare.exception.security.InvalidRefreshTokenException;
import ru.astondevs.mycare.exception.security.RoleNotFoundException;
import ru.astondevs.mycare.service.KeycloakService;
import ru.astondevs.mycare.util.ConstantsUtil;
import ru.astondevs.mycare.util.KeycloakUtil;

/**
 * Реализация интерфейса {@linkplain KeycloakService}. Предоставляет методы для взаимодействия
 * сервиса с Keycloak
 *
 * @author igor.borzenkov
 */

@Slf4j
@Service
public class KeycloakServiceImpl implements KeycloakService {

    private final KeycloakConfig keycloakConfig;
    private final Keycloak keycloakAdminClient;
    private final RestTemplate restTemplate;

    @Value("${keycloak.2fa-base-url}")
    private String base2FaUrl;

    public KeycloakServiceImpl(KeycloakConfig keycloakConfig, Keycloak keycloakAdminClient,
        RestTemplate restTemplate) {
        this.keycloakConfig = keycloakConfig;
        this.keycloakAdminClient = keycloakAdminClient;
        this.restTemplate = restTemplate;
    }

    @Override
    public UUID createKeycloakUser(UserRepresentation user, UUID employeeId) {
        RealmResource realm = getRealm();

        Response response = realm.users().create(user);
        if (response.getStatus() != HttpStatus.CREATED.value()) {
            throw new KeycloakUserCreationException(ConstantsUtil.KEYCLOAK_USER_CREATION_FAILED);
        }

        String path = response.getLocation().getPath();
        String[] segments = path.split("/");
        String keycloakUserId = segments[segments.length - 1];
        response.close();

        UserResource userResource = realm.users().get(keycloakUserId);
        UserRepresentation createdUser = userResource.toRepresentation();

        Map<String, List<String>> attributes = new HashMap<>();
        attributes.put(ConstantsUtil.KEYCLOAK_USER_ATTRIBUTE, List.of(employeeId.toString()));
        createdUser.setAttributes(attributes);

        userResource.update(createdUser);

        return UUID.fromString(keycloakUserId);
    }

    @Override
    public void assignRoleToUser(String keycloakUserId, String roleName) {
        if (StringUtils.isBlank(keycloakUserId) || StringUtils.isBlank(roleName)) {
            throw new IllegalArgumentException(ConstantsUtil.BLANK_ID_EXCEPTION_MESSAGE);
        }

        RealmResource realm = getRealm();
        UsersResource users = realm.users();

        UserResource userResource;
        try {
            userResource = users.get(keycloakUserId);
            if (userResource.toRepresentation() == null) {
                throw new EmployeeNotFoundException(MessageFormat.format(EXCEPTION_MESSAGE_PATTERN,
                    ConstantsUtil.NOT_FOUND_USER_BY_KEYCLOAK_ID,
                    keycloakUserId));
            }
        } catch (jakarta.ws.rs.NotFoundException e) {
            throw new EmployeeNotFoundException(MessageFormat.format(EXCEPTION_MESSAGE_PATTERN,
                ConstantsUtil.NOT_FOUND_USER_BY_KEYCLOAK_ID,
                keycloakUserId));
        }

        RoleRepresentation role;
        try {
            role = realm.roles().get(roleName).toRepresentation();
        } catch (jakarta.ws.rs.NotFoundException e) {
            throw new RoleNotFoundException(ConstantsUtil.ROLE_NOT_FOUND, roleName);
        }

        userResource.roles().realmLevel().add(List.of(role));
    }

    @Override
    public AuthorizeResponseDto authorize(String password, UserRepresentation user) {

        try (Keycloak userClient = keycloakConfig.authorize(user.getUsername(), password)) {

            AccessTokenResponse tokenResponse = userClient.tokenManager().getAccessToken();

            return AuthorizeResponseDto.builder().jwtToken(tokenResponse.getToken())
                .tokenLifetime(tokenResponse.getExpiresIn())
                .refreshToken(tokenResponse.getRefreshToken()).build();

        } catch (NotAuthorizedException ex) {
            throw new InvalidPasswordException(ConstantsUtil.NOT_MATCH_PASSWORD_MESSAGE);
        } catch (BadRequestException ex) {
            throw new VerificationFailedException(ConstantsUtil.ERROR_VERIFICATION);
        } catch (Exception ex) {
            throw new AuthenticationFailedException(ConstantsUtil.AUTHENTIFICATION_FAILED);
        }
    }

    @Override
    public boolean is2FaEnable(String keycloakUserId) {
        UserResource userResource = getRealm().users().get(keycloakUserId);
        return userResource.credentials().stream()
            .anyMatch(cred -> "otp".equals(cred.getType()));
    }

    @Override
    public QrResponseDto getQrRequest(String keycloakUserId, String accessToken) {
        QrResponseDto qrResponseDto;
        HttpHeaders headers = new HttpHeaders();
        headers.setBearerAuth(accessToken);
        headers.setContentType(MediaType.APPLICATION_JSON);

        MultiValueMap<String, String> body = new LinkedMultiValueMap<>();
        HttpEntity<MultiValueMap<String, String>> requestEntity = new HttpEntity<>(body, headers);

        String getQrUrl = base2FaUrl + keycloakUserId + "/generate-2fa";

        try {
            qrResponseDto = restTemplate.exchange(getQrUrl, HttpMethod.GET, requestEntity,
                QrResponseDto.class).getBody();
        } catch (HttpClientErrorException e) {
            log.warn("Error: {} - {}", e.getStatusCode(), e.getResponseBodyAsString());
            throw new KeycloakGetQrException(ConstantsUtil.GET_QR_CODE_ERROR);
        }

        return qrResponseDto;
    }

    @Override
    public Submit2faResponseDto submit2fa(Submit2faRequestDto submit2faRequestDto,
        String authHeader) {
        Submit2faResponseDto submit2faResponseDto = new Submit2faResponseDto();
        HttpHeaders headers = new HttpHeaders();
        String token = authHeader.substring(7);
        headers.setBearerAuth(token);

        headers.setContentType(MediaType.APPLICATION_JSON);
        headers.add("Accept", "application/json");

        Map<String, String> body = new HashMap<>();
        body.put(ConstantsUtil.OTP_INIT_CODE, submit2faRequestDto.getTotpInitialCode());
        body.put(ConstantsUtil.ENCODED_OTP_SECRET, submit2faRequestDto.getEncodedTotpSecret());
        body.put(ConstantsUtil.OVERWRITE, "true");
        body.put(ConstantsUtil.DEVICE_NAME, "myCare");

        HttpEntity<Map<String, String>> requestEntity = new HttpEntity<>(body, headers);

        String url = base2FaUrl + submit2faRequestDto.getKeycloakId() + "/submit-2fa";

        try {
            restTemplate.exchange(url, HttpMethod.POST, requestEntity, String.class);
        } catch (HttpStatusCodeException e) {
            log.warn("Error: {} - {}", e.getStatusCode(), e.getResponseBodyAsString());
            throw new KeycloakSubmit2FaException(ConstantsUtil.SUBMIT_2FA_ERROR);
        }

        return submit2faResponseDto;
    }

    @Override
    public Verify2faResponseDto verify2fa(Verify2faRequestDto verify2faRequestDto, String email,
        String password) {
        Verify2faResponseDto verify2faResponseDto = new Verify2faResponseDto();

        HttpHeaders headers = new HttpHeaders();

        headers.setContentType(MediaType.APPLICATION_FORM_URLENCODED);

        MultiValueMap<String, String> body = new LinkedMultiValueMap<>();
        body.add(ConstantsUtil.GRANT_TYPE_FORM, ConstantsUtil.GRANT_TYPE_PASSWORD);
        body.add(ConstantsUtil.CLIENT_ID_FORM, keycloakConfig.getClientId());
        body.add(ConstantsUtil.CLIENT_USERNAME_FORM, email);
        body.add(ConstantsUtil.CLIENT_PASSWORD_FORM, password);
        body.add(ConstantsUtil.CLIENT_SECRET_FORM, keycloakConfig.getClientSecret());
        body.add("totp", verify2faRequestDto.getTotp());

        HttpEntity<MultiValueMap<String, String>> requestEntity = new HttpEntity<>(body, headers);

        try {
            AccessTokenResponse response = restTemplate.exchange(
                keycloakConfig.getTokenUrl(), HttpMethod.POST, requestEntity,
                AccessTokenResponse.class).getBody();

            verify2faResponseDto.setAccessToken(response.getToken());
            verify2faResponseDto.setExpiresIn(response.getExpiresIn());
            verify2faResponseDto.setRefreshToken(response.getRefreshToken());
        } catch (HttpStatusCodeException e) {
            log.warn("Error: {} - {}", e.getStatusCode(), e.getResponseBodyAsString());
            throw new KeycloakAccessTokenException(ConstantsUtil.GET_ACCESS_TOKEN_ERROR);
        }

        return verify2faResponseDto;
    }

    @Override
    public AccessTokenResponse exchangeToken(String code) {
        HttpHeaders headers = new HttpHeaders();

        headers.setContentType(MediaType.APPLICATION_FORM_URLENCODED);

        MultiValueMap<String, String> body = new LinkedMultiValueMap<>();
        body.add(ConstantsUtil.GRANT_TYPE_FORM, ConstantsUtil.GRANT_TYPE);
        body.add(ConstantsUtil.CLIENT_ID_FORM, keycloakConfig.getClientId());
        body.add(ConstantsUtil.CLIENT_SECRET_FORM, keycloakConfig.getClientSecret());
        body.add(ConstantsUtil.CODE_FORM, code);
        body.add(ConstantsUtil.REDIRECT_URI_FORM, keycloakConfig.getCallbackAuthUrl());

        HttpEntity<MultiValueMap<String, String>> requestEntity = new HttpEntity<>(body, headers);

        return restTemplate.exchange(keycloakConfig.getTokenUrl(), HttpMethod.POST, requestEntity,
            AccessTokenResponse.class).getBody();
    }

    @Override
    public UserRepresentation findUserByUsername(String username) {
        if (StringUtils.isBlank(username)) {
            throw new BlankUsernameException(ConstantsUtil.USERNAME_BLANK_EXCEPTION_MESSAGE);
        }

        List<UserRepresentation> users = getRealm().users().searchByUsername(username, true);

        return users.stream().findFirst()
            .orElseThrow(
                () -> new EmployeeNotFoundException(MessageFormat.format(EXCEPTION_MESSAGE_PATTERN,
                    ConstantsUtil.EMPLOYEE_NOT_FOUND_BY_USERNAME,
                    username)));
    }

    @Override
    public UserRepresentation findUserById(String keycloakId) {
        if (StringUtils.isBlank(keycloakId)) {
            throw new BlankUsernameException(ConstantsUtil.BLANK_ID_EXCEPTION_MESSAGE);
        }

        UserResource user = getRealm().users().get(keycloakId);

        if (user == null) {
            throw new EmployeeNotFoundException(MessageFormat.format(EXCEPTION_MESSAGE_PATTERN,
                ConstantsUtil.NOT_FOUND_USER_BY_KEYCLOAK_ID,
                keycloakId));
        }

        return user.toRepresentation();
    }

    @Override

    public EmployeeInfoResponseDto findUserInfoByToken(String accessToken) {

        if (StringUtils.isBlank(accessToken)) {
            throw new BlankAccessTokenException(ConstantsUtil.BLANK_TOKEN_EXCEPTION_MESSAGE);
        }

        HttpHeaders headers = new HttpHeaders();
        headers.set(ConstantsUtil.AUTHORIZATION_HEADER, KeycloakUtil.getBearerToken(accessToken));

        HttpEntity<String> entity = new HttpEntity<>(headers);

        ResponseEntity<EmployeeInfoResponseDto> userInfoResponse = restTemplate.exchange(
            keycloakConfig.getUserInfoUrl(), HttpMethod.GET, entity, EmployeeInfoResponseDto.class);

        return userInfoResponse.getBody();
    }

    @Override
    public void verifyEmail(String id) {
        getRealm().users().get(id).sendVerifyEmail();
    }

    @Override
    public UUID sendRestorePassword(String email) {
        UserRepresentation userRepresentation = findUserByUsername(email);

        getRealm().users().get(userRepresentation.getId())
            .executeActionsEmail(List.of(ConstantsUtil.KEYCLOAK_UPDATE_PASSWORD_ACTION));

        return UUID.fromString(userRepresentation.getId());
    }

    @Override
    public boolean isUserExists(String username) {

        if (StringUtils.isBlank(username)) {
            throw new BlankUsernameException(ConstantsUtil.USERNAME_BLANK_EXCEPTION_MESSAGE);
        }

        List<UserRepresentation> users = getRealm().users().searchByUsername(username, true);

        return !users.isEmpty();
    }


    @Override
    public void deleteKeycloakUser(String keycloakId) {
        try {
            UserResource userResource = getRealm().users().get(keycloakId);
            UserRepresentation userRepresentation = userResource.toRepresentation();

            if (userRepresentation == null) {
                throw new EmployeeNotFoundException(
                    MessageFormat.format(EXCEPTION_MESSAGE_PATTERN,
                        ConstantsUtil.EMPLOYEE_NOT_FOUND_BY_KEYCLOAK_ID,
                        keycloakId));
            }

            userResource.remove();

        } catch (EmployeeNotFoundException e) {
            throw e;
        } catch (Exception e) {
            throw new KeycloakUserDeletionException(ConstantsUtil.FAILED_TO_DELETE_USER_IN_KEYCLOAK,
                keycloakId);
        }
    }


    @Override
    public void blockKeycloakUser(UserRepresentation user) {
        user.setEnabled(false);
        UserResource userResource = getRealm().users().get(user.getId());
        userResource.update(user);
    }

    private RealmResource getRealm() {
        return keycloakAdminClient.realm(keycloakConfig.getRealm());
    }

    public ChangePasswordResponseDto changeUserPassword(String oldPassword, String newPassword,
        UserRepresentation user) {
        try {
            boolean isPasswordCorrect = verifyPassword(user.getUsername(), oldPassword);
            if (!isPasswordCorrect) {
                throw new InvalidPasswordException(ConstantsUtil.NOT_MATCH_PASSWORD_MESSAGE);
            }
            UserResource userResource = getRealm().users().get(user.getId());
            userResource.resetPassword(KeycloakUtil.createCredential(newPassword));
            UserRepresentation userRepresentation = userResource.toRepresentation();
            userResource.update(userRepresentation);
            return ChangePasswordResponseDto.builder().newPassword(newPassword).build();
        } catch (BadRequestException ex) {
            throw new VerificationFailedException(ConstantsUtil.ERROR_VERIFICATION);
        }
    }

    public boolean verifyPassword(String username, String password) {
        try (Keycloak keycloak = keycloakConfig.authorize(username, password)) {
            keycloak.tokenManager().getAccessToken();
            return true;
        } catch (Exception ex) {
            return false;
        }
    }

    @Override
    public RefreshTokenResponseDto refreshToken(String refreshToken) {
        try {

            HttpHeaders headers = new HttpHeaders();

            headers.setContentType(MediaType.APPLICATION_FORM_URLENCODED);

            MultiValueMap<String, String> body = new LinkedMultiValueMap<>();
            body.add(ConstantsUtil.GRANT_TYPE_FORM, ConstantsUtil.GRANT_TYPE_REFRESH);
            body.add(ConstantsUtil.CLIENT_ID_FORM, keycloakConfig.getClientId());
            body.add(ConstantsUtil.CLIENT_SECRET_FORM, keycloakConfig.getClientSecret());
            body.add(ConstantsUtil.GRANT_TYPE_REFRESH, refreshToken);

            HttpEntity<MultiValueMap<String, String>> request = new HttpEntity<>(body, headers);

            ResponseEntity<AccessTokenResponse> response = restTemplate.exchange(
                keycloakConfig.getTokenUrl(), HttpMethod.POST, request, AccessTokenResponse.class);
            AccessTokenResponse token = response.getBody();
            assert token != null;
            return RefreshTokenResponseDto.builder()
                .accessToken(token.getToken())
                .expiresIn(token.getExpiresIn())
                .tokenType(token.getTokenType())
                .refreshToken(token.getRefreshToken())
                .build();
        } catch (HttpClientErrorException e) {
            log.error("Token refresh failed: {}", e.getMessage());
            throw new InvalidRefreshTokenException(ConstantsUtil.FAILED_TO_REFRESH_TOKEN);
        } catch (Exception e) {
            log.error("Unexpected error during token refresh", e);
            throw new InvalidRefreshTokenException(ConstantsUtil.FAILED_TO_REFRESH_TOKEN);
        }
    }

    @Override
    public void logout(String refreshToken) {
        try {
            HttpHeaders headers = new HttpHeaders();
            String logoutUrl = keycloakConfig.getUrl() + "/realms/" + keycloakConfig.getRealm() +
                               "/protocol/openid-connect/logout";

            headers.setContentType(MediaType.APPLICATION_FORM_URLENCODED);

            MultiValueMap<String, String> body = new LinkedMultiValueMap<>();
            body.add(ConstantsUtil.CLIENT_ID_FORM, keycloakConfig.getClientId());
            body.add(ConstantsUtil.CLIENT_SECRET_FORM, keycloakConfig.getClientSecret());
            body.add(ConstantsUtil.REFRESH_TOKEN, refreshToken);

            HttpEntity<MultiValueMap<String, String>> request = new HttpEntity<>(body, headers);

            restTemplate.exchange(logoutUrl, HttpMethod.POST, request, Void.class);
        } catch (HttpClientErrorException e) {
            log.error("Logout failed: {}", e.getMessage());
            throw new LogoutFailedException(ConstantsUtil.FAILED_TO_LOGOUT);
        } catch (Exception e) {
            log.error("Unexpected error during logout", e);
            throw new LogoutFailedException(ConstantsUtil.FAILED_TO_LOGOUT);
        }
    }

    @Override
    public void updateKeycloakUser(UserRepresentation updatedUser) {
        if (updatedUser == null || StringUtils.isBlank(updatedUser.getId())) {
            throw new IllegalArgumentException(ConstantsUtil.BLANK_ID_EXCEPTION_MESSAGE);
        }

        RealmResource realm = getRealm();
        UserResource userResource = realm.users().get(updatedUser.getId());

        UserRepresentation existingUser = userResource.toRepresentation();
        if (existingUser == null) {
            throw new EmployeeNotFoundException(
                MessageFormat.format(EXCEPTION_MESSAGE_PATTERN,
                    ConstantsUtil.NOT_FOUND_USER_BY_KEYCLOAK_ID,
                    updatedUser.getId()));
        }

        if (StringUtils.isNotBlank(updatedUser.getFirstName())) {
            existingUser.setFirstName(updatedUser.getFirstName());
        }
        if (StringUtils.isNotBlank(updatedUser.getLastName())) {
            existingUser.setLastName(updatedUser.getLastName());
        }
        if (StringUtils.isNotBlank(updatedUser.getEmail())) {
            existingUser.setEmail(updatedUser.getEmail());
            existingUser.setUsername(updatedUser.getEmail());
        }

        if (updatedUser.getAttributes() != null && !updatedUser.getAttributes().isEmpty()) {
            existingUser.setAttributes(updatedUser.getAttributes());
        }

        userResource.update(existingUser);
    }
}
