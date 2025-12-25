package ru.astondevs.mycare.util;

import java.math.BigDecimal;
import java.time.LocalDate;
import java.util.UUID;
import lombok.experimental.UtilityClass;
import ru.astondevs.mycare.model.enums.DocumentType;
import ru.astondevs.mycare.model.enums.InsuranceStatus;

@UtilityClass
public final class ConstUtil {

    public final UUID INSURANCE_ID = UUID.fromString("71a007cd-df23-45c2-bfa7-bddc488c4205");
    public final UUID INSURANCE_ID_FAKE = UUID.fromString("2619890d-6223-4602-99ea-2c77638268a2");
    public final UUID ADDRESS_ID = UUID.fromString("855e2c32-6a0c-4ec5-87a4-30481073e8bf");
    public final UUID PROPERTY_AGREEMENT_ID = UUID.fromString(
        "3fa85f64-5717-4562-b3fc-2c963f66afa6");
    public final UUID PROPERTY_AGREEMENT_ID_2 = UUID.fromString("3fa85f64-5717-4562-b3fc-2c963f66afa7");
    public final UUID PROPERTY_AGREEMENT_ID_3 = UUID.fromString("3fa85f64-5717-4562-b3fc-2c963f66afa8");
    public final UUID PROPERTY_ID = UUID.fromString("944c948e-51e8-43e7-87d2-5fd0a3c478e9");
    public final UUID DOCUMENT_ID = UUID.fromString("b2c3d4e5-f6f7-8901-abcd-ef1234567890");
    public final UUID INDIVIDUAL_ID = UUID.fromString("3fa85f64-5717-4562-b3fc-2c963f66afa6");
    public final UUID CLAIM_ID_2 = UUID.fromString("3fa85f64-5717-4562-b3fc-2c963f66afa7");
    public static final UUID TEST_PROPERTY_AGREEMENT_ID = UUID.fromString("3fa85f64-5717-4562-b3fc-2c963f66afa6");
    public static final UUID TEST_CLAIM_ID = UUID.fromString("4fa85f64-5717-4562-b3fc-2c963f66afa6");

    public static final String PROPERTY_INSURANCE_BASE_URL = "/api/v1/property-service/property-insurance";
    public static final String PROPERTY_INSURANCE_RENEW_URL = PROPERTY_INSURANCE_BASE_URL + "/renew";
    public static final String PROPERTY_INSURANCE_AGREEMENTS_URL = PROPERTY_INSURANCE_BASE_URL + "/agreements";
    public static final String PROPERTY_INSURANCE_BY_ID_URL = PROPERTY_INSURANCE_BASE_URL + "/{individualId}";
    public static final String DOCUMENTS_BASE_URL = "/api/v1/property-service/documents";
    public static final String DOCUMENTS_BY_ID_URL = DOCUMENTS_BASE_URL + "/{documentId}";
    public static final String AGREEMENTS_BASE_URL = "/api/v1/property-service/agreements";
    public static final String AGREEMENTS_BY_ID_URL = AGREEMENTS_BASE_URL + "/{id}";
    public static final String AGREEMENT_BY_INDIVIDUAL_ID_URL = "/api/v1/property-service/agreement/{individualId}";
    public static final String PROPERTY_AGREEMENT_URL = "/api/v1/property-service/propertyagreement";
    public static final String AGREEMENTS_CLAIMS_URL = AGREEMENTS_BASE_URL + "/{propertyAgreementId}/claims/{claimId}";
    public static final String CLAIMS_BASE_URL = "/api/v1/property-service/claims";
    public static final String SUBMIT_COMMERCIAL_PROPERTY_URL = CLAIMS_BASE_URL + "/submit-commercial-property";

    public static final String INSURANCE_NOT_FOUND_MESSAGE = "Заявки не найдены";
    public static final String INSURANCES_NOT_FOUND_MESSAGE = "Страховки не найдены";
    public static final String AGREEMENT_NOT_FOUND_MESSAGE = "Договор не найден";
    public static final String USER_NOT_FOUND_MESSAGE = "Пользователь не найден";

    public static final String TEST_CITY = "Москва";
    public static final String TEST_STREET = "ул. Тверская";
    public static final int TEST_COST = 25000;
    public static final int TEST_SUM_INSURED = 2000000;
    public static final String TEST_INSURANCE_STATUS = "PENDING";
    public static final String TEST_DOCUMENT_RESPONSE_NAME = "Test Document";
    public static final String TEST_AGREEMENT_NUMBER = "AG12345";
    public static final LocalDate TEST_AGREEMENT_DATE = LocalDate.of(1999, 9, 19);
    public static final String TEST_PAYMENT_STATUS = "PAID";
    public static final String SUCCESS_MESSAGE = "Договор успешно создан";
    public static final BigDecimal TEST_CLAIM_AMOUNT = BigDecimal.valueOf(10000);
    public static final String TEST_DESCRIPTION_OF_DAMAGE = "Повреждения крыши";
    public static final LocalDate TEST_DATE_OF_INCIDENT = LocalDate.of(2024, 9, 25);
    public static final String TEST_DOCUMENT_NAME = "Damage Photo";
    public static final String TEST_DOCUMENT_URL = "http://example.com/photo.jpg";
    public static final InsuranceStatus TEST_CLAIM_STATUS = InsuranceStatus.PENDING;
    public static final DocumentType TEST_DOCUMENT_TYPE = DocumentType.PHOTOGRAPH;

    public static final String JSON_PATH_PROPERTY_INSURANCE_ID = "$[0].propertyInsuranceId";
    public static final String JSON_PATH_INDIVIDUAL_ID = "$[0].individualId";
    public static final String JSON_PATH_COST = "$[0].cost";
    public static final String JSON_PATH_INSURANCE_STATUS = "$[0].insuranceStatus";
    public static final String JSON_PATH_SUM_INSURED = "$[0].sumInsured";
    public static final String JSON_PATH_PROPERTY_TYPE = "$[0].propertyType";
    public static final String JSON_PATH_CITY = "$[0].city";
    public static final String JSON_PATH_STREET = "$[0].street";
    public static final String JSON_PATH_DOCUMENT_ID = "$.documentId";
    public static final String JSON_PATH_DOCUMENT_TYPE = "$.documentType";
    public static final String JSON_PATH_DOCUMENT_NAME = "$.documentName";
    public static final String JSON_PATH_PROPERTY_AGREEMENT_ID = "$.propertyAgreementId";
    public static final String JSON_PATH_AGREEMENT_NUMBER = "$.agreementNumber";
    public static final String JSON_PATH_DATE = "$.date";
    public static final String JSON_PATH_PAYMENT_STATUS = "$.paymentStatus";
    public static final String JSON_PATH_ACTIVE = "$.active";
    public static final String JSON_PATH_MESSAGE = "$.message";
    public static final String JSON_PATH_ARRAY = "$";
    public static final String JSON_PATH_CLAIM_ID_RESPONSE = "$.claimId";
}
