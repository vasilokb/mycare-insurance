package dms_service.DMSSr_2;

import com.google.gson.Gson;
import dictionary.AnnotationForTag;
import io.qameta.allure.*;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Tag;
import utils.ApiTestUtils;
import utils.DmsInsuranceResponse;
import utils.DependentPerson;
import utils.DmsProgram;
import utils.Document;
import utils.ErrorResponse;
import io.restassured.http.ContentType;
import org.junit.jupiter.api.Test;
import static io.restassured.RestAssured.given;
import static org.junit.jupiter.api.Assertions.*;

@Tag(AnnotationForTag.API)
@Epic("DMS Service")
@Feature("DMS Sr2")
@Owner("Прокопьева Регина")
@Link(value = "MYCR-3190", url = "https://jira.astondevs.ru/browse/MYCR-3190")
@Severity(SeverityLevel.CRITICAL)

public class GetDmsInsurancePositiveTest {
    private static final String ENDPOINT = "/api/v1/dms-service/insurance";

    @Test
    @Tag("POSITIVE")
    @DisplayName("Получение информации о полисе ДМС по валидному individualId")
    public void testGetInsuranceByValidIndividualId() {
        String validIndividualId = "3fa85f64-5717-4562-b3fc-2c963f66afa6";

        DmsInsuranceResponse[] response = executeGetRequestAndVerify(validIndividualId);
        verifyResponseContent(response);
    }

    @Step("Выполнение GET-запроса с individualId = {individualId} и проверка кода ответа")
    private DmsInsuranceResponse[] executeGetRequestAndVerify(String individualId) {
        DmsInsuranceResponse[] response = sendGetRequestWithIndividualId(individualId)
                .then()
                .log().all()
                .statusCode(200)
                .extract().as(DmsInsuranceResponse[].class);

        attachResponseToReport(response);
        return response;
    }

    @Step("Проверка содержимого ответа")
    private void verifyResponseContent(DmsInsuranceResponse[] response) {
        assertNotNull(response, "Ответ не должен быть null");
        assertEquals(1, response.length, "Ожидается один элемент в массиве ответа");

        DmsInsuranceResponse insurance = response[0];
        DmsProgram program = insurance.getDmsProgram();
        DependentPerson person = insurance.getDependentPersonId();

        attachInsuranceDetailsToReport(insurance);

        assertAll("Проверка ответа на запрос информации о полисе ДМС",
                // Основные поля полиса
                () -> assertEquals("29a03b87-811e-464b-ab79-3500d3345fe5", insurance.getDmsInsuranceId(), "ID полиса не соответствует"),
                () -> assertEquals("PENDING", insurance.getInsuranceStatus(), "Статус полиса не соответствует"),
                () -> assertNull(insurance.getSumInsured(), "SumInsured должен быть null"),
                () -> assertEquals("2025-03-05T20:02:24", insurance.getCreationDate(), "Дата создания не соответствует"),
                () -> assertEquals("2025-04-10", insurance.getStartDate(), "Дата начала действия не соответствует"),
                () -> assertEquals("2025-05-10", insurance.getEndDate(), "Дата окончания действия не соответствует"),
                () -> assertNull(insurance.getIsDeleted(), "IsDeleted должен быть null"),
                () -> assertEquals("ONCE_IN_MONTH", insurance.getPaymentFrequency(), "Частота платежей не соответствует"),
                () -> assertEquals(23423, insurance.getCost(), "Стоимость не соответствует"),
                () -> assertEquals(23423, insurance.getPaymentSum(), "Сумма платежа не соответствует"),
                () -> assertNull(insurance.getRejectionReport(), "RejectionReport должен быть null"),

                // Проверки DmsProgram
                () -> assertEquals("19a03b87-811e-464b-ab79-3590d3345fe4", program.getDmsProgramId(), "ID программы ДМС не соответствует"),
                () -> assertEquals("BASIC", program.getDmsType(), "Тип программы ДМС не соответствует"),
                () -> assertTrue(program.isClinicService(), "ClinicService должен быть true"),
                () -> assertTrue(program.isHospitalization(), "Hospitalization должен быть true"),
                () -> assertTrue(program.isStomatology(), "Stomatology должен быть true"),
                () -> assertTrue(program.isAmbulance(), "Ambulance должен быть true"),
                () -> assertTrue(program.isCallingDoctor(), "CallingDoctor должен быть true"),

                // Проверки DependentPerson
                () -> assertEquals("80a03b87-811e-464b-ab79-3590d3345fe8", person.getDependentPersonId(), "ID зависимого лица не соответствует"),
                () -> assertEquals("Иванов", person.getFirstName(), "Имя не соответствует"),
                () -> assertEquals("Иван", person.getLastName(), "Фамилия не соответствует"),
                () -> assertEquals("Иванович", person.getMiddleName(), "Отчество не соответствует"),
                () -> assertEquals("MALE", person.getGender(), "Пол не соответствует"),
                () -> assertEquals("2013-04-05", person.getBirthDate(), "Дата рождения не соответствует"),
                () -> assertEquals("РФ, г. Москва, ул. Большая д.5 кв.10", person.getAddressReg(), "Адрес регистрации не соответствует"),
                () -> assertEquals("example@gmail.com", person.getEmail(), "Email не соответствует"),
                () -> assertEquals("+712345678", person.getPhone(), "Телефон не соответствует"),
                () -> assertEquals("PASSPORT", person.getIdentityDocumentType(), "Тип документа не соответствует"),
                () -> assertEquals("1234", person.getIdentityDocumentSeries(), "Серия документа не соответствует"),
                () -> assertEquals(1234456, person.getIdentityDocumentNumber(), "Номер документа не соответствует"),
                () -> assertEquals("2023-04-06", person.getIdentityDocumentIssueDate(), "Дата выдачи документа не соответствует"),
                () -> assertEquals("УФМС России по г. Москве", person.getIdentityDocumentIssuedBy(), "Кем выдан документ не соответствует"),

                // Проверки документов
                () -> assertEquals(2, person.getConfirmationDocuments().size(), "Количество документов не соответствует"),
                () -> verifyDocument(person.getConfirmationDocuments().get(0),
                        "55a03b87-811e-464b-ab79-3590d3345fe5",
                        "Свидетельство",
                        "pdf",
                        "https://www.example.com/doc.pdf"),
                () -> verifyDocument(person.getConfirmationDocuments().get(1),
                        "70a03b87-811e-464b-ab79-3590d3345fe7",
                        "Свидетельство о рождении ребёнка",
                        "doc",
                        "https://www.example.com/doc1.pdf")
        );
    }

    @Step("Проверка документа {index}")
    private void verifyDocument(Document document,
                                String expectedId,
                                String expectedName,
                                String expectedType,
                                String expectedUrl) {
        assertAll("Проверка документа",
                () -> assertEquals(expectedId, document.getDocumentFileId(), "ID документа не соответствует"),
                () -> assertEquals(expectedName, document.getDocumentFileName(), "Название документа не соответствует"),
                () -> assertEquals(expectedType, document.getDocumentFileType(), "Тип документа не соответствует"),
                () -> assertEquals(expectedUrl, document.getDocumentFileUrl(), "URL документа не соответствует")
        );
    }

    @Attachment(value = "Response JSON", type = "application/json")
    private String attachResponseToReport(DmsInsuranceResponse[] response) {
        return new Gson().toJson(response);
    }

    @Attachment(value = "Insurance Details", type = "text/plain")
    private String attachInsuranceDetailsToReport(DmsInsuranceResponse insurance) {
        return String.format(
                "DMS Insurance ID: %s\n" +
                        "Status: %s\n" +
                        "Start Date: %s\n" +
                        "End Date: %s\n" +
                        "Cost: %d\n" +
                        "Program Type: %s",
                insurance.getDmsInsuranceId(),
                insurance.getInsuranceStatus(),
                insurance.getStartDate(),
                insurance.getEndDate(),
                insurance.getCost(),
                insurance.getDmsProgram().getDmsType()
        );
    }

    @Step("GET-запрос с individualId = {individualId}")
    private io.restassured.response.Response sendGetRequestWithIndividualId(String individualId) {
        return given()
                .spec(ApiTestUtils.getRequestSpec())
                .contentType(ContentType.JSON)
                .queryParam("individualId", individualId)
                .when()
                .get(ENDPOINT);
    }
}