package auto_service.auSr_4;

import dictionary.AnnotationForEpic;
import dictionary.AnnotationForTag;
import dictionary.MyCareAnnotation;
import http.client.AutoService.AuSr_4.GetAutoInsuranceClaim;
import http.models.AutoService.AutoInsuranceClaim;
import io.qameta.allure.Epic;
import io.qameta.allure.Feature;
import io.qameta.allure.Link;
import io.qameta.allure.Owner;
import io.qameta.allure.Severity;
import io.qameta.allure.SeverityLevel;
import io.qameta.allure.Story;
import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Tag;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertAll;

@Tag(AnnotationForTag.API)
@Epic(AnnotationForEpic.EPIC_10)
@Feature(value = "Auto Service")
@Owner(value = "Сергеева Анастасия")
@DisplayName("Проверка просмотра информаmvn -vции по заявке на выплату (Автострахование)")
@Story(value = "US-10.4 Посмотреть подробную информацию по заявке на выплату (Автострахование)")
@Severity(SeverityLevel.NORMAL)
@Link(value = "MYCR-2006", url = "https://jira.astondevs.ru/browse/MYCR-2006")
public class SendAutoInsuranceClaimTests {

    @Test
    @Tag(MyCareAnnotation.POSITIVE)
    @DisplayName("Отправка запроса с валидным ID")
    public void sendValidIdAutoClaimTest() {
        GetAutoInsuranceClaim getRequest = new GetAutoInsuranceClaim();
        String claimId = "ee59dd50-ae4c-4c15-a071-c4c0058a37fc";
        AutoInsuranceClaim response = getRequest.getAutoInsuranceClaim(claimId, 200);
        assertAll("Проверка тела ответа на соответствие содержимого",
                () -> Assertions.assertEquals("AUT-125010002", response.getAutoAgreementNumber(), "Номер договора не соответствует"),
                () -> Assertions.assertEquals(1234567.89, response.getClaimAmount(), "Сумма выплаты по заявлению не соответствует"),
                () -> Assertions.assertEquals("20-01-2025", response.getDataOfAccident(), "Дата инцидента не соответствует"),
                () -> Assertions.assertEquals("20-01-2025 10:06:34", response.getDataOfClaim(), "Дата и время подачи заявки не соответствует"),
                () -> Assertions.assertEquals("REJECTED", response.getClaimStatus(), "Статус заявки не соответствует"),
                () -> Assertions.assertEquals("Водитель ВАЗ-2106 (клиент MyCare) в состоянии алкогольного опьянения не справился с управлением и съехал в кювет, повредив ЛКП",
                        response.getDescriptionOfDamage(), "Описание повреждений не соответствует"),
                () -> Assertions.assertEquals(1, response.getDocuments().size(), "Кол-во документов не соответствует")
        );
    }

    @Test
    @Tag(MyCareAnnotation.NEGATIVE)
    @DisplayName("Отправка запроса с невалидным ID")
    public void sendInvalidIdAutoClaimTest() {
        GetAutoInsuranceClaim getRequest = new GetAutoInsuranceClaim();
        String claimId = "se45rt6d4hs65";
        String message = "Неверный аргумент: Invalid UUID string: " + claimId;
        AutoInsuranceClaim response = getRequest.getAutoInsuranceClaim(claimId, 400);
        Assertions.assertEquals(message, response.getMessage(), "Сообщение о неверном аргументе не соответствует");
    }

    @Test
    @Tag(MyCareAnnotation.NEGATIVE)
    @DisplayName("Отправка запроса c отсутствующим id в БД")
    public void sendMissingIdAutoClaimTest() {
        GetAutoInsuranceClaim getRequest = new GetAutoInsuranceClaim();
        String claimId = "3e59dd50-ae4c-4c15-a071-c4c0058a37fc";
        String expectedMessage = "Заявление на получение страховой выплаты с идентфикатором " + claimId + " не найдено.";
        AutoInsuranceClaim response = getRequest.getAutoInsuranceClaim(claimId, 404);
        Assertions.assertEquals(expectedMessage, response.getMessage(), "Сообщение об отсутствии заявки не соответствует");
    }
}