package dms_service.DMSSr_5;

import dictionary.AnnotationForEpic;
import dictionary.AnnotationForTag;
import dictionary.TypeOfTest;
import io.qameta.allure.*;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Tag;
import org.junit.jupiter.api.Test;


import static dictionary.MyCareAnnotation.POSITIVE;
import static org.junit.jupiter.api.Assertions.assertEquals;

@Tag(AnnotationForTag.API)
@TypeOfTest(POSITIVE)
@Epic(AnnotationForEpic.EPIC_5)
@Feature(value = "DMS_SERVICE")
@Owner(value = "Ранковская Даяна")
@DisplayName("Продление полиса ДМС")
@Severity(SeverityLevel.NORMAL)
@Link(value = "MYCR-3563", url = "https://jira.astondevs.ru/browse/MYCR-3563")


public class PolicyExtensionPositiveTests {

    @Test
    @DisplayName("Успешное продление полиса ДМС")
    public void testSuccessfulExtensionPolicy() {
        var response = PolicyExtension.successfulPolicyExtension();
        assertEquals(201, response.statusCode());
    }
}

