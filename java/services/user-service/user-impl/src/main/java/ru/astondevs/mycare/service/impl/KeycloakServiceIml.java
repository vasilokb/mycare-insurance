package ru.astondevs.mycare.service.impl;

import io.micrometer.common.util.StringUtils;
import jakarta.ws.rs.BadRequestException;
import jakarta.ws.rs.NotAuthorizedException;
import jakarta.ws.rs.core.Response;
import java.nio.file.attribute.UserPrincipalNotFoundException;
import java.util.List;
import java.util.UUID;
import lombok.extern.slf4j.Slf4j;
import org.keycloak.admin.client.Keycloak;
import org.keycloak.admin.client.resource.RealmResource;
import org.keycloak.admin.client.resource.UserResource;
import org.keycloak.representations.AccessTokenResponse;
import org.keycloak.representations.idm.UserRepresentation;
import org.springframework.http.HttpEntity;
import org.springframework.http.HttpHeaders;
import org.springframework.http.HttpMethod;
import org.springframework.http.HttpStatus;
import org.springframework.http.MediaType;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Service;
import org.springframework.util.CollectionUtils;
import org.springframework.util.LinkedMultiValueMap;
import org.springframework.util.MultiValueMap;
import org.springframework.web.client.HttpClientErrorException;
import org.springframework.web.client.RestTemplate;
import ru.astondevs.mycare.config.KeycloakConfig;
import ru.astondevs.mycare.dto.auth.response.AuthorizeResponseDto;
import ru.astondevs.mycare.dto.security.response.ChangePasswordResponseDto;
import ru.astondevs.mycare.dto.auth.response.UserInfoResponseDto;
import ru.astondevs.mycare.dto.security.response.RefreshTokenResponseDto;
import ru.astondevs.mycare.exception.KeycloakUserCreationException;
import ru.astondevs.mycare.exception.KeycloakUserNotFoundException;
import ru.astondevs.mycare.exception.KeycloakUserVerificationException;
import ru.astondevs.mycare.exception.LogoutException;
import ru.astondevs.mycare.exception.RefreshTokenExpiredException;
import ru.astondevs.mycare.exception.TokenNotValidException;
import ru.astondevs.mycare.exception.UnauthorizedException;
import ru.astondevs.mycare.service.KeycloakService;
import ru.astondevs.mycare.starterexceptionhandler.exception.ApplicationException;
import ru.astondevs.mycare.starterexceptionhandler.exception.NotFoundException;
import ru.astondevs.mycare.util.ConstantsUtil;
import ru.astondevs.mycare.util.KeycloakUtil;

@Slf4j
@Service
public class KeycloakServiceIml implements KeycloakService {

    private final KeycloakConfig keycloakConfig;
    private final Keycloak keycloakAdminClient;
    private final RestTemplate restTemplate;


    public KeycloakServiceIml(KeycloakConfig keycloakConfig, Keycloak keycloakAdminClient,
        RestTemplate restTemplate) {
        this.keycloakConfig = keycloakConfig;
        this.keycloakAdminClient = keycloakAdminClient;
        this.restTemplate = restTemplate;
    }

    @Override
    public UUID createKeycloakUser(UserRepresentation user) {
        RealmResource realmResource = getRealm();
        try (Response response = realmResource.users().create(user)) {
            if (response.getStatus() != HttpStatus.CREATED.value()) {
                throw new KeycloakUserCreationException(ConstantsUtil.FAILED_TO_CREATE_USER_IN_KEYCLOAK);
            }

            String[] parts = response.getLocation().getPath().split("/");
            String id = parts[parts.length - 1];
            return UUID.fromString(id);
        }
    }

    @Override
    public AuthorizeResponseDto authorize(String password,
        UserRepresentation user) {
        try(Keycloak userClient = keycloakConfig.authorize(user.getUsername(), password)) {

            AccessTokenResponse tokenResponse = userClient.tokenManager().getAccessToken();

            return AuthorizeResponseDto.builder()
                .jwtToken(tokenResponse.getToken())
                .userRole(ConstantsUtil.BASE_ROLE)
                .tokenLifetime(tokenResponse.getExpiresIn())
                .refreshToken(tokenResponse.getRefreshToken()).build();
        } catch (NotAuthorizedException ex) {
            throw new UnauthorizedException(ConstantsUtil.NOT_MATCH_PASSWORD_MESSAGE);
        } catch (BadRequestException ex) {
            throw new KeycloakUserVerificationException(ConstantsUtil.ERROR_VERIFICATION);
        }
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
                AccessTokenResponse.class)
            .getBody();
    }

    @Override
    public UserRepresentation findUserByUsername(String username) {
        if (StringUtils.isBlank(username)) {
            throw new ApplicationException(HttpStatus.BAD_REQUEST,
                ConstantsUtil.USERNAME_BLANK_EXCEPTION_MESSAGE);
        }

        List<UserRepresentation> users = getRealm()
            .users().search(username);

        if (CollectionUtils.isEmpty(users)) {
            throw new NotFoundException(ConstantsUtil.NOT_FOUND_USER_BY_EMAIL);
        }

        return users.get(0);
    }

    @Override
    public UserRepresentation findUserById(String keycloakId) {
        if (StringUtils.isBlank(keycloakId)) {
            throw new ApplicationException(HttpStatus.BAD_REQUEST,
                ConstantsUtil.BLANK_ID_EXCEPTION_MESSAGE);
        }

        UserResource user = getRealm()
            .users().get(keycloakId);

        if (user == null) {
            throw new NotFoundException(ConstantsUtil.NOT_FOUND_USER_BY_KEYCLOAK_ID);
        }

        return user.toRepresentation();
    }

    @Override
    public UserInfoResponseDto findUserInfoByToken(String accessToken) {
        if (StringUtils.isBlank(accessToken)) {
            throw new TokenNotValidException(ConstantsUtil.BLANK_TOKEN_EXCEPTION_MESSAGE);
        }

        HttpHeaders headers = new HttpHeaders();
        headers.set(ConstantsUtil.AUTHORIZATION_HEADER, KeycloakUtil.getBearerToken(accessToken));

        HttpEntity<String> entity = new HttpEntity<>(headers);

        ResponseEntity<UserInfoResponseDto> userInfoResponse = restTemplate.exchange(
            keycloakConfig.getUserInfoUrl(), HttpMethod.GET, entity, UserInfoResponseDto.class);

        return userInfoResponse.getBody();
    }

    @Override
    public void verifyEmail(String id) {
        getRealm().users().get(id).sendVerifyEmail();
    }

    @Override
    public UUID sendRestorePassword(String email) {
        UserRepresentation userRepresentation = findUserByUsername(email);

        getRealm().users().get(userRepresentation.getId()).executeActionsEmail(List.of(
            ConstantsUtil.KEYCLOAK_UPDATE_PASSWORD_ACTION));

        return UUID.fromString(userRepresentation.getId());
    }

    @Override
    public boolean isUserExists(String username) {
        return !getRealm().users().search(username)
            .isEmpty();
    }

    @Override
    public void deleteKeycloakUser(String keycloakId) {
        try {
            UserResource userResource = getRealm().users().get(keycloakId);
            UserRepresentation userRepresentation = userResource.toRepresentation();
            if (userRepresentation == null) {
                throw new KeycloakUserNotFoundException(ConstantsUtil.USER_NOT_FOUND);
            }

            userResource.remove();

        } catch (KeycloakUserNotFoundException e) {
            throw new KeycloakUserCreationException(ConstantsUtil.USER_NOT_FOUND);
        } catch (Exception e) {
            throw new KeycloakUserNotFoundException(ConstantsUtil.FAILED_TO_DELETE_USER_IN_KEYCLOAK);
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
                throw new ApplicationException(HttpStatus.UNAUTHORIZED,
                    ConstantsUtil.NOT_MATCH_PASSWORD_MESSAGE);
            }
            UserResource userResource = getRealm().users().get(user.getId());
            userResource.resetPassword(KeycloakUtil.createCredential(newPassword));
            UserRepresentation userRepresentation = userResource.toRepresentation();
            userResource.update(userRepresentation);
            return ChangePasswordResponseDto.builder().newPassword(newPassword).build();
        } catch (BadRequestException ex) {
            throw new ApplicationException(HttpStatus.BAD_REQUEST,
                ConstantsUtil.ERROR_VERIFICATION);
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
            body.add(ConstantsUtil.GRANT_TYPE_FORM, ConstantsUtil.REFRESH_TOKEN);
            body.add(ConstantsUtil.CLIENT_ID_FORM, keycloakConfig.getClientId());
            body.add(ConstantsUtil.CLIENT_SECRET_FORM, keycloakConfig.getClientSecret());
            body.add(ConstantsUtil.REFRESH_TOKEN, refreshToken);

            HttpEntity<MultiValueMap<String, String>> request = new HttpEntity<>(body, headers);

            ResponseEntity<AccessTokenResponse> response = restTemplate.exchange(
                keycloakConfig.getTokenUrl(), HttpMethod.POST, request, AccessTokenResponse.class
            );
            AccessTokenResponse token = response.getBody();
            assert token != null;
            return RefreshTokenResponseDto.builder()
                .accessToken(token.getToken())
                .expiresIn(token.getExpiresIn())
                .refreshToken(token.getRefreshToken())
                .tokenType(token.getTokenType())
                .build();
        } catch (HttpClientErrorException e) {
            log.error("Token refresh failed: {}", e.getMessage());
            throw new RefreshTokenExpiredException(ConstantsUtil.FAILED_TO_REFRESH_TOKEN);
        } catch (Exception e) {
            log.error("Unexpected error during token refresh", e);
            throw new UnauthorizedException(ConstantsUtil.FAILED_TO_REFRESH_TOKEN);
        }
    }

    @Override
    public void logout(String refreshToken) {
        try {
            HttpHeaders headers = new HttpHeaders();
            String logoutUrl = keycloakConfig.getUrl() + "/realms/" + keycloakConfig.getRealm()
                               + "/protocol/openid-connect/logout";
            log.info("Logout URL: {}", logoutUrl);

            headers.setContentType(MediaType.APPLICATION_FORM_URLENCODED);

            MultiValueMap<String, String> body = new LinkedMultiValueMap<>();
            body.add(ConstantsUtil.CLIENT_ID_FORM, keycloakConfig.getClientId());
            body.add(ConstantsUtil.CLIENT_SECRET_FORM, keycloakConfig.getClientSecret());
            body.add(ConstantsUtil.REFRESH_TOKEN, refreshToken);

            HttpEntity<MultiValueMap<String, String>> request = new HttpEntity<>(body, headers);

            restTemplate.exchange(logoutUrl,
                HttpMethod.POST, request, Void.class);
        } catch (Exception e) {
            log.error("Unexpected error during logout", e);
            throw new LogoutException(ConstantsUtil.FAILED_TO_LOGOUT);
        }
    }
}
