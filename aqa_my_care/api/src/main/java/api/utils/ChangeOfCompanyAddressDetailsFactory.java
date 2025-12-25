package api.utils;

import com.google.gson.Gson;

import java.util.HashMap;
import java.util.Map;

public class ChangeOfCompanyAddressDetailsFactory {

    private static Map<String, Object> requestFactory() {
        Map<String, Object> requestBody = new HashMap<>();
        requestBody.put("country", "Беларусь");
        requestBody.put("district", "Минский");
        requestBody.put("city", "Минск");
        requestBody.put("street", "Ленина");
        requestBody.put("house", "10");
        requestBody.put("porch", "5");
        requestBody.put("apartment", 10);
        return requestBody;
    }

    public static String createRequestBody() {
        return new Gson().toJson(requestFactory());
    }
}
