package api.utils;

import api.model.Individual;
import org.json.JSONObject;

public class UserCreationJSON {

    public static JSONObject invoke(Individual user) {
        return new JSONObject()
                .put("individualId", user.getIndividualId())
                .put("firstName", user.getFirstName())
                .put("middleName", user.getMiddleName())
                .put("lastName", user.getLastName())
                .put("birthday", user.getBirthday())
                .put("gender", user.getGender())
                .put("email", user.getEmail())
                .put("series", user.getSeries())
                .put("number", user.getNumber())
                .put("issuedBy", user.getIssuedBy())
                .put("issueDate", user.getIssueDate())
                .put("validUntil", user.getValidUntil())
                .put("registrationDate", user.getIndividualArchives())
                .put("isFeedbackAllowed", user.getIsFeedbackAllowed());
    }
}