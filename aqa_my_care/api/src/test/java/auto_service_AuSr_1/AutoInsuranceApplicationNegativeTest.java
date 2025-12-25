package auto_service_AuSr_1;

import dictionary.AnnotationForEpic;
import dictionary.AnnotationForTag;
import dictionary.TypeOfTest;
import io.qameta.allure.*;
import io.restassured.RestAssured;
import org.apache.hc.core5.http.HttpStatus;
import org.junit.jupiter.api.*;
import java.util.Map;
import java.util.Random;
import java.util.UUID;
import static dictionary.MyCareAnnotation.NEGATIVE;
import static org.hamcrest.Matchers.*;


@Tag(AnnotationForTag.API)
@TypeOfTest(NEGATIVE)
@Epic(AnnotationForEpic.EPIC_10)
@Feature(value = "Auto Service")
@Owner(value = "Морозова Александра")
@DisplayName("Отправка заявления на оформление полиса по страхованию авто")
@Severity(SeverityLevel.NORMAL)
@Link(value = "MYCR-2486", url = "https://jira.astondevs.ru/browse/MYCR-2486")
public class AutoInsuranceApplicationNegativeTest {

    private AutoInsurance autoInsurance;
    private String createInsuranceId;

    @BeforeEach
    public void setUp() {
        autoInsurance = new AutoInsurance();
    }

    @AfterEach
    public void tearDown() {
        if (createInsuranceId != null) {
            autoInsurance.deleteIds(createInsuranceId);
        }
    }
    @Test
    @DisplayName("Оформление полиса по страхованию авто с несуществующим individualId")
    public void testCreateAutoInsuranceWithInvalidIndividualId() {
        // Получение валидных данных из позитивного теста
        Map<String, Object> requestData = AutoInsurance.getStringObjectMap();

        // Модификация данных для негативного теста - устанавление невалидного IndividualId
        Map<String, Object> autoInsurance = (Map<String, Object>) requestData.get("autoInsurance");
        // генерация невалидного IndividualId
        String fullIndividualId = UUID.randomUUID().toString();
        Random random = new Random();
        int indexToRemove = random.nextInt(fullIndividualId.length());
        String invalidIndividualId = fullIndividualId.substring(0, indexToRemove) + fullIndividualId.substring(indexToRemove + 1);
        autoInsurance.put("individualId", invalidIndividualId);

        // Отправка запроса
        RestAssured.given()
                .spec(Specifications.requestSpecification(AutoInsurance.URL))
                .log().all()
                .body(requestData)
                .post("/auto-insurance")
                .then()
                .spec(Specifications.responseSpecificationBadRequest400())
                .log().all()
                .body("message", containsString("Неверный формат UUID")); // Проверка сообщения об ошибке

    }

    @Test
    @DisplayName("Оформление полиса по страхованию авто без заполнения обязательного поля (responsibility)")
    public void testCreateAutoInsuranceWithoutResponsibility() {
        // Получение валидных данных из позитивного теста
        Map<String, Object> requestData = AutoInsurance.getStringObjectMap();

        // Модификация данных для негативного теста - устанавление невалидного IndividualId
        Map<String, Object> autoInsurance = (Map<String, Object>) requestData.get("autoProgram");
        // Оставить поле Responsibility пустым
        autoInsurance.put("responsibility", "");

        // Отправка запроса
        RestAssured.given()
                .spec(Specifications.requestSpecification(AutoInsurance.URL))
                .log().all()
                .body(requestData)
                .post("/auto-insurance")
                .then()
                .spec(Specifications.responseSpecificationBadRequest400())
                .log().all()
                .body("message", equalTo("Поле responsibility не может быть null"));
    }

  @Test
  @DisplayName("Оформление полиса по страхованию авто c ошибкой в URL")
  public void testCreateAutoInsuranceWithErrorInUrl() {
      // Получение валидных данных из позитивного теста
      Map<String, Object> requestData = AutoInsurance.getStringObjectMap();

      // Отправка запроса
      RestAssured.given()
              .spec(Specifications.requestSpecification(AutoInsurance.URL))
              .log().all()
              .body(requestData)
              .post("/?auto-insurance") // Некорректный endpoint
              .then()
              .spec(Specifications.responseSpecificationNotFound404())
              .log().all()
              .body("timestamp", matchesPattern("\\d{4}-\\d{2}-\\d{2}T\\d{2}:\\d{2}:\\d{2}\\.\\d{3}\\+\\d{2}:\\d{2}"))
              .body("status", equalTo(HttpStatus.SC_NOT_FOUND))
              .body("error", equalTo("Not Found"))
              .body("path", containsString("/api/v1/auto-service/"));
  }
}
