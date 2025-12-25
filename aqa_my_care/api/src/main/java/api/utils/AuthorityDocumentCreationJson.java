package api.utils;

import api.model.userservice.authority.Authority;
import com.google.gson.Gson;

public class AuthorityDocumentCreationJson {
    //найти способ установки individualId после создания пользователя и регистрации, когда разрабы сделают это возможным, с помощью newUser.getIndividualId, etc

    static Gson gson = new Gson();

    public static String createAuthorityDocumentAllInputs() {
        return gson.toJson(Authority.builder().build());
    }

    public static String createAuthorityDocumentInvalidIndividualId(String individualId) {
        return gson.toJson(Authority.builder().individualId(individualId).build());
    }

    public static String createAuthorityDocumentInvalidNumber(String number) {
        return gson.toJson(Authority.builder().number(number).build());
    }

    public static String createAuthorityDocumentInvalidPosition(String position) {
        return gson.toJson(Authority.builder().position(position).build());
    }


    public static String createAuthorityDocumentInvalidType(String type) {
        return gson.toJson(Authority.builder().type(type).build());
    }

    public static String createAuthorityDocumentStartDate(String startDate) {
        return gson.toJson(Authority.builder().startDate(startDate).build());
    }

    public static String createAuthorityDocumentInvalidExpirationDate(String expireDate) {
        return gson.toJson(Authority.builder().expirationDate(expireDate).build());
    }

    public static String createAuthorityDocumentStartDateExpirationDate(String startDate, String endDate) {
        return gson.toJson(Authority.builder().startDate(startDate).expirationDate(endDate).build());
    }
}