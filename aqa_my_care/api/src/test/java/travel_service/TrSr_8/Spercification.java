package travel_service.TrSr_8;

import io.restassured.RestAssured;
import io.restassured.builder.RequestSpecBuilder;
import io.restassured.builder.ResponseBuilder;
import io.restassured.builder.ResponseSpecBuilder;
import io.restassured.http.ContentType;
import io.restassured.specification.RequestSpecification;
import io.restassured.specification.ResponseSpecification;

public class Spercification {
    public static RequestSpecification requestSpec(String url){
        return new RequestSpecBuilder()
                .setBaseUri(url) //базовый адрес
                .setContentType(ContentType.JSON)// тип ответа
                .build();
    }

    public static ResponseSpecification responseSpecOK201(){
        return new ResponseSpecBuilder()
                .expectStatusCode(201) // ожидаемый статус код
                .build();
    }
    public static ResponseSpecification responseSpecOK200(){
        return new ResponseSpecBuilder()
                .expectStatusCode(200) // ожидаемый статус код
                .build();
    }
    public static ResponseSpecification responseSpecError400(){
        return new ResponseSpecBuilder()
                .expectStatusCode(400) // ожидаемый статус код
                .build();
    }
    public static ResponseSpecification responseSpecError404(){
        return new ResponseSpecBuilder()
                .expectStatusCode(404) // ожидаемый статус код
                .build();
    }
    // теперь нужно применить эти статичные методы
    public static void installSpecification(RequestSpecification request, ResponseSpecification response){
        RestAssured.requestSpecification = request;
        RestAssured.responseSpecification = response;
    }
}
