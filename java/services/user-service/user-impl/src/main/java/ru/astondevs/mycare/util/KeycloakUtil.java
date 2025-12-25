package ru.astondevs.mycare.util;

import java.util.Collections;
import lombok.experimental.UtilityClass;
import org.keycloak.representations.idm.CredentialRepresentation;
import org.keycloak.representations.idm.UserRepresentation;
import ru.astondevs.mycare.dto.auth.request.RegisterEmployeeRequestDto;
import ru.astondevs.mycare.dto.auth.request.RegisterIndividualUserRequestDto;
import ru.astondevs.mycare.dto.auth.response.UserInfoResponseDto;

@UtilityClass
public class KeycloakUtil {

    public UserRepresentation getUserRepresentation(RegisterIndividualUserRequestDto dto) {
        return buildUserRepresentation(dto.getEmail(), dto.getFirstName(), dto.getLastName(), dto.getPassword());
    }

    public UserRepresentation getUserRepresentation(RegisterEmployeeRequestDto dto) {
        return buildUserRepresentation(dto.email(), dto.firstName(), dto.lastName(), dto.password());
    }

    private UserRepresentation buildUserRepresentation(String email, String firstName, String lastName, String password) {
        UserRepresentation user = new UserRepresentation();
        user.setUsername(email);
        user.setFirstName(firstName);
        user.setLastName(lastName);
        user.setEnabled(true);
        user.setEmail(email);
        user.setEmailVerified(false);

        CredentialRepresentation credential = new CredentialRepresentation();
        credential.setType(CredentialRepresentation.PASSWORD);
        credential.setValue(password);
        credential.setTemporary(false);
        user.setCredentials(Collections.singletonList(credential));

        return user;
    }

    public static String getBearerToken(String token) {
        return String.format(ConstantsUtil.BEARER_MASK, token);
    }

    public static String getRole(UserInfoResponseDto user) {
        return user.getRoles().stream().filter(x -> x.startsWith(
            ConstantsUtil.PREFIX)).findFirst().orElse(null);
    }

    public static CredentialRepresentation createCredential(String password) {
        CredentialRepresentation credential = new CredentialRepresentation();
        credential.setType(CredentialRepresentation.PASSWORD);
        credential.setValue(password);
        credential.setTemporary(false);
        return credential;
    }
}


