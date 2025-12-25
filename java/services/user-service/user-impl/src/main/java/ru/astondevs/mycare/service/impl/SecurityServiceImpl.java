package ru.astondevs.mycare.service.impl;

import jakarta.ws.rs.NotAuthorizedException;
import java.util.UUID;
import lombok.RequiredArgsConstructor;
import org.keycloak.representations.AccessTokenResponse;
import org.keycloak.representations.idm.UserRepresentation;
import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Service;
import ru.astondevs.mycare.dto.security.response.RefreshTokenResponseDto;
import ru.astondevs.mycare.dto.user.response.BaseUserDto;
import ru.astondevs.mycare.dto.auth.request.AuthorizePhoneRequestDto;
import ru.astondevs.mycare.dto.auth.request.AuthorizeRequestDto;
import ru.astondevs.mycare.dto.auth.response.AuthorizeResponseDto;
import ru.astondevs.mycare.dto.security.request.ChangePasswordRequestDto;
import ru.astondevs.mycare.dto.security.response.ChangePasswordResponseDto;
import ru.astondevs.mycare.dto.auth.request.RegisterCompanyUserRequestDto;
import ru.astondevs.mycare.dto.auth.request.RegisterEmployeeRequestDto;
import ru.astondevs.mycare.dto.auth.request.RegisterIndividualUserRequestDto;
import ru.astondevs.mycare.dto.auth.response.MessageUserResponseDto;
import ru.astondevs.mycare.dto.auth.response.UserInfoResponseDto;
import ru.astondevs.mycare.exception.KeycloakUserAlreadyExistsException;
import ru.astondevs.mycare.exception.KeycloakUserCreationException;
import ru.astondevs.mycare.exception.KeycloakUserNotFoundException;
import ru.astondevs.mycare.exception.KeycloakUserVerificationException;
import ru.astondevs.mycare.service.KeycloakService;
import ru.astondevs.mycare.service.SecurityService;
import ru.astondevs.mycare.service.UserService;
import ru.astondevs.mycare.starterexceptionhandler.exception.ApplicationException;
import ru.astondevs.mycare.util.ConstantsUtil;
import ru.astondevs.mycare.util.KeycloakUtil;

@Service
@RequiredArgsConstructor
public class SecurityServiceImpl implements SecurityService {

    private final KeycloakService keycloakService;
    private final UserService userService;

    @Override
    public MessageUserResponseDto registerIndividualUser(
        RegisterIndividualUserRequestDto requestDto) {
        if (keycloakService.isUserExists(requestDto.getEmail()) ||
            userService.isUserWithPhoneExists(requestDto.getPhone())) {
            throw new KeycloakUserCreationException(ConstantsUtil.USERNAME_TAKEN);
        }
        UserRepresentation representation = KeycloakUtil.getUserRepresentation(requestDto);

        UUID keycloakUserId = keycloakService.createKeycloakUser(representation);
        try {
            UUID userId = userService.createIndividualUser(requestDto, keycloakUserId);
            keycloakService.verifyEmail(keycloakUserId.toString());

            return MessageUserResponseDto.builder()
                .userId(userId)
                .message(ConstantsUtil.INDIVIDUAL_USER_CREATE_EMAIL_SENT)
                .build();
        } catch (Exception e) {
            if (keycloakUserId != null) {
                keycloakService.deleteKeycloakUser(keycloakUserId.toString());
            }
            throw new ApplicationException(HttpStatus.INTERNAL_SERVER_ERROR,
                ConstantsUtil.FAILED_TO_CREATE_USER_IN_KEYCLOAK);
        }
    }

    @Override
    public MessageUserResponseDto registerCompanyUser(RegisterCompanyUserRequestDto requestDto) {
        if (keycloakService.isUserExists(requestDto.getEmail()) ||
            userService.isUserWithPhoneExists(requestDto.getPhone())) {
            throw new KeycloakUserAlreadyExistsException(ConstantsUtil.USERNAME_TAKEN);
        }
        UserRepresentation representation = KeycloakUtil.getUserRepresentation(requestDto);

        UUID keycloakUserId = keycloakService.createKeycloakUser(representation);

        try {
            UUID userId = userService.createCompanyUser(requestDto, keycloakUserId);

            return MessageUserResponseDto.builder()
                .userId(userId)
                .message(ConstantsUtil.COMPANY_USER_CREATE_EMAIL_SENT)
                .build();

        } catch (Exception e) {
            if (keycloakUserId != null) {
                keycloakService.deleteKeycloakUser(keycloakUserId.toString());
            }
            throw new KeycloakUserCreationException(ConstantsUtil.FAILED_TO_CREATE_USER_IN_KEYCLOAK);
        }
    }

    @Override
    public MessageUserResponseDto registerEmployeeUser(RegisterEmployeeRequestDto requestDto) {
        if (keycloakService.isUserExists(requestDto.email())
            || userService.isUserWithPhoneExists(requestDto.phone())
        ) {
            throw new ApplicationException(HttpStatus.CONFLICT, ConstantsUtil.USERNAME_TAKEN);
        }
        UserRepresentation representation = KeycloakUtil.getUserRepresentation(requestDto);
        UUID keycloakId = keycloakService.createKeycloakUser(representation);
        try {
            UUID employeeId = userService.createEmployeeUser(requestDto, keycloakId);

            keycloakService.verifyEmail(keycloakId.toString());

            return MessageUserResponseDto.builder()
                .userId(employeeId)
                .message(ConstantsUtil.EMPLOYEE_USER_CREATE_EMAIL_SENT)
                .build();

        } catch (Exception e) {
            if (keycloakId != null) {
                keycloakService.deleteKeycloakUser(keycloakId.toString());
            }
            throw new ApplicationException(
                HttpStatus.INTERNAL_SERVER_ERROR, ConstantsUtil.FAILED_TO_CREATE_USER_IN_KEYCLOAK);
        }
    }


    @Override
    public AuthorizeResponseDto authorizeUser(AuthorizeRequestDto requestDto) {
        UserRepresentation keycloakUser = keycloakService.findUserByUsername(requestDto.email());
        if (keycloakUser == null) {
            throw new KeycloakUserNotFoundException("User not found");
        }
        verifyUser(keycloakUser);

        BaseUserDto user = userService.getByKeycloakId(keycloakUser.getId());
        AuthorizeResponseDto responseDto = keycloakService.authorize(requestDto.password(), keycloakUser);
        responseDto.setUser(user);

        return responseDto;
    }

    @Override
    public AuthorizeResponseDto authorizeUserByPhone(AuthorizePhoneRequestDto requestDto) {
        BaseUserDto user = userService.getByPhone(requestDto.phone());
        UserRepresentation keycloakUser = keycloakService.findUserById(
            user.getKeycloakId().toString());

        verifyUser(keycloakUser);

        AuthorizeResponseDto responseDto =
            keycloakService.authorize(requestDto.password(), keycloakUser);
        responseDto.setUser(user);

        return responseDto;
    }


    @Override
    public MessageUserResponseDto restorePassword(String email) {
        if (!keycloakService.isUserExists(email)) {
            throw new KeycloakUserNotFoundException(ConstantsUtil.NOT_FOUND_USER_BY_EMAIL);
        }

        UUID userId = keycloakService.sendRestorePassword(email);

        return MessageUserResponseDto.builder()
            .message(ConstantsUtil.RESET_PASSWORD_EMAIL_MESSAGE)
            .userId(userId)
            .build();
    }

    @Override
    public AuthorizeResponseDto tokenExchange(String code) {
        AccessTokenResponse response = keycloakService.exchangeToken(code);
        UserInfoResponseDto userKeycloak = keycloakService.findUserInfoByToken(response.getToken());
        BaseUserDto user =
            userService.createUserIfNotExists(userKeycloak);

        return AuthorizeResponseDto.builder()
            .user(user)
            .userRole(KeycloakUtil.getRole(userKeycloak))
            .jwtToken(response.getToken())
            .tokenLifetime(response.getExpiresIn())
            .build();
    }

    @Override
    public void blockUserByEmail(String email) {
        UserRepresentation user = keycloakService.findUserByUsername(email);

        keycloakService.blockKeycloakUser(user);
        userService.blockUser(user.getId(), user.isEmailVerified());
    }

    private void verifyUser(UserRepresentation user) {
        if (!user.isEmailVerified()) {
            keycloakService.verifyEmail(user.getId());
            throw new KeycloakUserVerificationException(ConstantsUtil.ERROR_VERIFICATION);
        }

        if (!user.isEnabled()) {
            throw new KeycloakUserVerificationException(ConstantsUtil.ERROR_FORBIDDEN);
        }
    }


    @Override
    public ChangePasswordResponseDto changePassword(ChangePasswordRequestDto requestDto) {
        BaseUserDto user = userService.getById(requestDto.userId());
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

}