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
import static net.logstash.logback.argument.StructuredArguments.keyValue;
import org.keycloak.admin.client.Keycloak;
import org.keycloak.admin.client.resource.RealmResource;
import org.keycloak.admin.client.resource.UserResource;
import org.keycloak.admin.client.resource.UsersResource;
import org.keycloak.representations.AccessTokenResponse;
import org.keycloak.representations.idm.RoleRepresentation;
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
import ru.astondevs.mycare.dto.auth.response.ClientInfoResponseDto;
import ru.astondevs.mycare.dto.security.response.ChangePasswordResponseDto;
import ru.astondevs.mycare.dto.security.response.RefreshTokenResponseDto;
import ru.astondevs.mycare.exception.ApplicationException;
import ru.astondevs.mycare.exception.ClientNotFoundException;
import ru.astondevs.mycare.exception.EmployeeNotFoundException;
import ru.astondevs.mycare.exception.RoleNotFoundException;
import ru.astondevs.mycare.exception.auth.ClientAuthorizationException;
import ru.astondevs.mycare.exception.auth.CustomBadRequestException;
import ru.astondevs.mycare.exception.auth.EmailVerificationException;
import ru.astondevs.mycare.exception.auth.KeycloakUserCreationException;
import ru.astondevs.mycare.service.KeycloakService;
import ru.astondevs.mycare.util.ConstantsUtil;
import ru.astondevs.mycare.util.KeycloakUtil;

@Slf4j
@Service
public class KeycloakServiceImpl implements KeycloakService {

    private final KeycloakConfig keycloakConfig;
    private final Keycloak keycloakAdminClient;
    private final RestTemplate restTemplate;


    public KeycloakServiceImpl(KeycloakConfig keycloakConfig, Keycloak keycloakAdminClient,
        RestTemplate restTemplate) {
        this.keycloakConfig = keycloakConfig;
        this.keycloakAdminClient = keycloakAdminClient;
        this.restTemplate = restTemplate;
    }

    @Override
    public UUID createKeycloakUser(UserRepresentation user, UUID clientId) {
        RealmResource realmResource = getRealm();
        try (Response response = realmResource.users().create(user)) {
            if (response.getStatus() != HttpStatus.CREATED.value()) {
                throw new KeycloakUserCreationException(
                    ConstantsUtil.FAILED_TO_CREATE_USER_IN_KEYCLOAK);
            }

            String[] parts = response.getLocation().getPath().split("/");
            String keycloakUserId = parts[parts.length - 1];

            UserResource userResource = realmResource.users().get(keycloakUserId);
            UserRepresentation createdUser = userResource.toRepresentation();

            Map<String, List<String>> attributes = new HashMap<>();
            attributes.put(ConstantsUtil.KEYCLOAK_USER_ATTRIBUTE, List.of(clientId.toString()));
            createdUser.setAttributes(attributes);

            userResource.update(createdUser);

            return UUID.fromString(keycloakUserId);
        }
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
        } catch (Exception e) {
            throw new EmployeeNotFoundException(MessageFormat.format(EXCEPTION_MESSAGE_PATTERN,
                ConstantsUtil.NOT_FOUND_USER_BY_KEYCLOAK_ID,
                keycloakUserId));
        }

        RoleRepresentation role;
        try {
            role = realm.roles().get(roleName).toRepresentation();
        } catch (Exception e) {
            throw new RoleNotFoundException(ConstantsUtil.ROLE_NOT_FOUND, roleName);
        }

        userResource.roles().realmLevel().add(List.of(role));
    }

    @Override
    public AuthorizeResponseDto authorize(String password,
        UserRepresentation user) {
        try (Keycloak userClient = keycloakConfig.authorize(user.getUsername(), password)) {

            AccessTokenResponse tokenResponse = userClient.tokenManager().getAccessToken();

            return AuthorizeResponseDto.builder()
                .jwtToken(tokenResponse.getToken())
                .clientRole(ConstantsUtil.BASE_ROLE)
                .tokenLifetime(tokenResponse.getExpiresIn())
                .refreshToken(tokenResponse.getRefreshToken()).build();
        } catch (NotAuthorizedException ex) {
            throw new ClientAuthorizationException(ConstantsUtil.NOT_MATCH_PASSWORD_MESSAGE);
        } catch (BadRequestException ex) {
            throw new EmailVerificationException(ConstantsUtil.ERROR_VERIFICATION);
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
            throw new CustomBadRequestException(ConstantsUtil.USERNAME_BLANK_EXCEPTION_MESSAGE);
        }

        List<UserRepresentation> users = getRealm()
            .users()
            .searchByUsername(username, true);

        if (CollectionUtils.isEmpty(users)) {
            throw new ClientNotFoundException(ConstantsUtil.NOT_FOUND_USER_BY_EMAIL);
        }

        return users.get(0);
    }

    @Override
    public UserRepresentation findUserById(String keycloakId) {
        if (StringUtils.isBlank(keycloakId)) {
            throw new CustomBadRequestException(ConstantsUtil.BLANK_ID_EXCEPTION_MESSAGE);
        }

        UserResource user = getRealm()
            .users().get(keycloakId);

        if (user == null) {
            throw new ClientNotFoundException(ConstantsUtil.NOT_FOUND_USER_BY_KEYCLOAK_ID);
        }

        return user.toRepresentation();
    }

    @Override
    public ClientInfoResponseDto findUserInfoByToken(String accessToken) {
        if (StringUtils.isBlank(accessToken)) {
            throw new CustomBadRequestException(ConstantsUtil.BLANK_TOKEN_EXCEPTION_MESSAGE);
        }

        HttpHeaders headers = new HttpHeaders();
        headers.set(ConstantsUtil.AUTHORIZATION_HEADER, KeycloakUtil.getBearerToken(accessToken));

        HttpEntity<String> entity = new HttpEntity<>(headers);

        ResponseEntity<ClientInfoResponseDto> userInfoResponse = restTemplate.exchange(
            keycloakConfig.getUserInfoUrl(), HttpMethod.GET, entity, ClientInfoResponseDto.class);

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
                throw new ClientNotFoundException(ConstantsUtil.USER_NOT_FOUND);
            }

            userResource.remove();

        } catch (ClientNotFoundException e) {
            throw new ClientNotFoundException(ConstantsUtil.USER_NOT_FOUND);
        } catch (Exception e) {
            throw new ClientNotFoundException(ConstantsUtil.FAILED_TO_DELETE_USER_IN_KEYCLOAK);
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
                throw new ApplicationException(ConstantsUtil.NOT_MATCH_PASSWORD_MESSAGE);
            }
            UserResource userResource = getRealm().users().get(user.getId());
            userResource.resetPassword(KeycloakUtil.createCredential(newPassword));
            UserRepresentation userRepresentation = userResource.toRepresentation();
            userResource.update(userRepresentation);
            return ChangePasswordResponseDto.builder().newPassword(newPassword).build();
        } catch (BadRequestException ex) {
            throw new ApplicationException(ConstantsUtil.ERROR_VERIFICATION);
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
                .expiresIn(token.getRefreshExpiresIn())
                .tokenType(token.getTokenType())
                .build();
        } catch (HttpClientErrorException e) {
            throw new ClientAuthorizationException(ConstantsUtil.FAILED_TO_REFRESH_TOKEN);
        } catch (Exception e) {
            throw new ClientAuthorizationException(ConstantsUtil.FAILED_TO_REFRESH_TOKEN);
        }
    }

    @Override
    public void logout(String refreshToken) {
        try {
            HttpHeaders headers = new HttpHeaders();
            String logoutUrl = keycloakConfig.getUrl() + "/realms/" + keycloakConfig.getRealm() +
                               "/protocol/openid-connect/logout";
            log.info("Logout URL: {}", logoutUrl);

            headers.setContentType(MediaType.APPLICATION_FORM_URLENCODED);

            MultiValueMap<String, String> body = new LinkedMultiValueMap<>();
            body.add(ConstantsUtil.CLIENT_ID_FORM, keycloakConfig.getClientId());
            body.add(ConstantsUtil.CLIENT_SECRET_FORM, keycloakConfig.getClientSecret());
            body.add(ConstantsUtil.REFRESH_TOKEN, refreshToken);

            HttpEntity<MultiValueMap<String, String>> request = new HttpEntity<>(body, headers);

            restTemplate.exchange(logoutUrl,
                HttpMethod.POST, request, Void.class);
        } catch (HttpClientErrorException e) {
            throw new CustomBadRequestException(ConstantsUtil.FAILED_TO_LOGOUT);
        } catch (Exception e) {
            throw new BadRequestException(ConstantsUtil.FAILED_TO_LOGOUT);
        }
    }
}
