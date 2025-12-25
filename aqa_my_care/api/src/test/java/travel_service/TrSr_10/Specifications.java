package travel_service.TrSr_10;

import io.restassured.RestAssured;
import io.restassured.builder.RequestSpecBuilder;
import io.restassured.builder.ResponseSpecBuilder;
import io.restassured.http.ContentType;
import io.restassured.specification.RequestSpecification;
import io.restassured.specification.ResponseSpecification;
import org.apache.http.HttpStatus;

public class Specifications {

        public static RequestSpecification requestSpecification(String url){
            return new RequestSpecBuilder()
                    .setBaseUri(url)
                    .setContentType(ContentType.JSON)
                    .build();
        }

        public static ResponseSpecification responseSpecificationCreated201(){
            return new ResponseSpecBuilder()
                    .expectStatusCode(HttpStatus.SC_CREATED) // 201
                    .build();
        }

        public static ResponseSpecification responseSpecificationBadRequest400(){
            return new ResponseSpecBuilder()
                    .expectStatusCode(HttpStatus.SC_BAD_REQUEST) // 400
                    .build();
        }

        public static ResponseSpecification responseSpecificationNotFound404(){
            return new ResponseSpecBuilder()
                    .expectStatusCode(HttpStatus.SC_NOT_FOUND) // 404
                    .build();
        }

        public static void installSpecification(RequestSpecification request, ResponseSpecification response){
            RestAssured.requestSpecification = request;
            RestAssured.responseSpecification = response;
        }
    }
