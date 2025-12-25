package autoService8;

import db.DataFromSQL;
import io.restassured.RestAssured;
import io.restassured.response.Response;
import travel_service.TrSr_8.Spercification;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public class CreateOperations_8 {

    private static final String BASE_URL = "http://172.17.1.36:7007";

    public void gettingList(String individualId){
        Spercification.installSpecification(Spercification.requestSpec(BASE_URL), Spercification.responseSpecOK200());

        String fullUrl = BASE_URL + "/api/v1/auto-service/auto-insurance/" + individualId;
        Response patchResponse = RestAssured.given()
                .get(fullUrl);
        System.out.println(patchResponse);
    }
}
