package ru.astondevs.mycare.utils.dto;

import lombok.experimental.UtilityClass;
import org.keycloak.representations.idm.UserRepresentation;
import ru.astondevs.mycare.utils.ConstUtil;

@UtilityClass
public class UserRepresentationUtil {

    public static UserRepresentation getValidUserRepresentation() {
        UserRepresentation userRepresentation = new UserRepresentation();
        userRepresentation.setId(ConstUtil.KEYCLOAK_ID.toString());
        userRepresentation.setEmail(ConstUtil.EMAIL);
        userRepresentation.setEmailVerified(true);
        userRepresentation.setEnabled(true);
        return userRepresentation;
    }

    public static UserRepresentation getNotVerifiedUserRepresentation() {
        UserRepresentation userRepresentation = new UserRepresentation();
        userRepresentation.setId(ConstUtil.KEYCLOAK_ID.toString());
        userRepresentation.setEmail(ConstUtil.EMAIL);
        userRepresentation.setEmailVerified(false);
        userRepresentation.setEnabled(true);
        return userRepresentation;
    }

    public static UserRepresentation getNotEnabledUserRepresentation() {
        UserRepresentation userRepresentation = new UserRepresentation();
        userRepresentation.setId(ConstUtil.KEYCLOAK_ID.toString());
        userRepresentation.setEmail(ConstUtil.EMAIL);
        userRepresentation.setEmailVerified(true);
        userRepresentation.setEnabled(false);
        return userRepresentation;
    }
}
