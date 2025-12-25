package autoService3;

import io.restassured.builder.RequestSpecBuilder;
import io.restassured.builder.ResponseSpecBuilder;
import io.restassured.filter.log.LogDetail;
import io.restassured.specification.RequestSpecification;

    public class ApiTestUtils {
        private static final String BASE_URI = "http://172.17.1.36:7007";

        public static RequestSpecification getRequestSpec() {
        return new RequestSpecBuilder()
                .setBaseUri(BASE_URI)
                .setAccept("*/*")
                .log(LogDetail.ALL)                  // Логирование запроса
                .build();
        }
    }