package dms_service.DMSSr_5;

import io.qameta.allure.Step;

import java.util.Collections;
import java.util.HashMap;
import java.util.Map;

import dms_service.DMSSr_5.PolicyExtensionValidationsTypes.*;

public class PolicyExtensionData {

    @Step("Корректные данные")
    public static Map<String, Object> getPolicyData() {
        Map<String, Object> data = new HashMap<>();
        data.put("cost", 13245.21);
        data.put("startDate", "19-06-2024");
        data.put("endDate", "18-06-2025");
        data.put("paymentFrequency", "ONCE_IN_SIX_MONTHS");
        data.put("paymentSum", 1432567.07);
        return data;
    }

    @Step("Данные с некорректным значением")
    public static Map<String, Object> getInvalidPolicyData(PolicyExtensionValidationsTypes.InvalidPolicyField invalidData) {
        Map<String, Object> data = getPolicyData();
        data.put(invalidData.getFieldName(), invalidData.getInvalidValue());
        return data;
    }

    @Step("Данные без обязательного поля")
    public static Map<String, Object> getWithoutFieldPolicyData(String fieldName) {
        Map<String, Object> data = getPolicyData();
        data.remove(fieldName);
        return data;
    }

    @Step("Данные с пустым полем ")
    public static Map<String, Object> getWithEmptyFieldPolicyData(String fieldName) {
        Map<String, Object> data = getPolicyData();
        data.put(fieldName, "");
        return data;
    }

    @Step("Данные для пустого тела запроса")
    public static Map<String, Object> getEmptyRequestBodyData() {
        return Collections.emptyMap();
    }
}
