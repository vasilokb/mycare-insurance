package base;

import io.restassured.path.json.JsonPath;
import io.restassured.response.Response;

public class BaseTests {

    protected synchronized JsonPath getResponseBody(Response responseBody) {
        return JsonPath.from(responseBody.getBody().asString());
    }
}
