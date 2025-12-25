package dms_service.DMSSr_5;

import dictionary.AnnotationForEpic;
import dictionary.AnnotationForTag;
import dictionary.TypeOfTest;
import io.qameta.allure.*;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Tag;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.EnumSource;
import dms_service.DMSSr_5.PolicyExtensionValidationsTypes.*;

import static dictionary.MyCareAnnotation.NEGATIVE;
import static org.junit.jupiter.api.Assertions.assertEquals;

@Tag(AnnotationForTag.API)
@TypeOfTest(NEGATIVE)
@Epic(AnnotationForEpic.EPIC_5)
@Feature(value = "DMS_SERVICE")
@Owner(value = "Ранковская Даяна")
@DisplayName("Продление полиса ДМС")
@Severity(SeverityLevel.NORMAL)
@Link(value = "MYCR-3563", url = "https://jira.astondevs.ru/browse/MYCR-3563")

public class PolicyExtensionNegativeTests {

    @Test
    @DisplayName("Продление полиса с некорректным URL")
    public void testExtensionPolicyWithWrongUrl() {
        var response = PolicyExtension.policyExtensionWithWrongURL();
        assertEquals(404, response.statusCode());
    }

    @ParameterizedTest
    @EnumSource(RequiredPolicyField.class)
    @DisplayName("Продление полиса без обязательных полей")
    public void testExtensionPolicyWithoutField(PolicyExtensionValidationsTypes.RequiredPolicyField field) {
        var response = PolicyExtension.policyExtensionWithoutField(field);
        assertEquals(400, response.statusCode());
    }

    @ParameterizedTest
    @EnumSource(InvalidPolicyField.class)
    @DisplayName("Продление полиса с некорректными параметрами")
    public void testExtensionPolicyWithWrongParameters(PolicyExtensionValidationsTypes.InvalidPolicyField field) {
        var response = PolicyExtension.policyExtensionWithWrongParameters(field);
        assertEquals(400, response.statusCode());
    }

    @Test
    @DisplayName("Продление полиса с пустым телом запроса")
    public void testExtensionWithEmptyRequestBody() {
        var response = PolicyExtension.policyExtensionWithEmptyRequestBody();
        assertEquals(400, response.statusCode());
    }

    @ParameterizedTest
    @EnumSource(RequiredPolicyField.class)
    @DisplayName("Продление полиса с пустым полем")
    public void testExtensionWithEmptyField(PolicyExtensionValidationsTypes.RequiredPolicyField field) {
        var response = PolicyExtension.policyExtensionWithEmptyField(field);
        assertEquals(400, response.statusCode());
    }
}
