package ru.astondevs.mycare.util;

import java.math.BigDecimal;
import java.time.LocalDate;
import java.time.LocalDateTime;
import java.util.UUID;
import lombok.experimental.UtilityClass;
import ru.astondevs.mycare.model.enums.DocumentType;
import ru.astondevs.mycare.model.enums.Instalment;
import ru.astondevs.mycare.model.enums.InsuranceStatus;
import ru.astondevs.mycare.model.enums.InsuranceType;
import ru.astondevs.mycare.model.enums.PaymentStatus;

@UtilityClass
public class ConstantUtil {

    public final UUID INSURANCE_ID = UUID.fromString("2619890d-6223-4602-99ea-2c77638268a1");
    public final UUID INDIVIDUAL_ID = UUID.fromString("463df2c1-2869-4e0b-9b90-84911db39cfe");
    public final UUID TRAVEL_PROGRAM_ID = UUID.fromString("00cf946b-9fa0-475f-8ef0-60bdf5898a13");
    public final UUID AVIATION_PROGRAM_ID = UUID.fromString("026181b1-b21e-47af-af26-d1166648c872");
    public final UUID TRAVEL_CLAIM_ID = UUID.fromString("2619890d-6223-4602-99ea-2c77638268a1");
    public final UUID AGREEMENT_ID = UUID.fromString("0603bf3a-9aa7-4fdb-8dc6-a1cb303aa6b7");
    public final UUID INSURANCE_ID_FAKE = UUID.fromString("18260870-3ed4-4657-9c68-6031853dcc6b");

    public final String INSURANCE_REJECTION_REPORT = "Причина отклонения заявки";
    public final String CLAIM_DESCRIPTION_OF_DAMAGE = "";
    public final String CLAIM_REASON_FOR_REJECTION = "Недостаточно средств";
    public final String DOCUMENT_NAME = "photo_1.jpg";
    public final String DOCUMENT_URL = "https://example.com/documents/damage_photo_1.jpg";
    public final String AGREEMENT_NUMBER = "String";
    public final String INSURANCE_COUNTRY = "Росиия";
    public final String INSURANCE_SPORT = "Катание на лыжах";
    public final String INSURANCE_INSTALMENT_STRING = "3 платежа в течение 3х месяцев";
    public final String TEST_CREDENTIALS = "TEST";
    public final String SPRING_DATASOURCE = "spring.datasource";

    public final BigDecimal INSURANCE_SUM_INSURED = new BigDecimal("1234567.89");
    public final BigDecimal INSURANCE_COST = new BigDecimal("1234.56");
    public final BigDecimal CLAIM_AMOUNT = BigDecimal.valueOf(1000);

    public final LocalDateTime INSURANCE_CREATION_DATE = LocalDateTime.of(2024, 11, 14, 13, 10, 0);
    public final LocalDateTime CLAIM_DATE = LocalDateTime.now();
    public final LocalDate CLAIM_INVALID_DATE_OF_INCIDENT = LocalDate.of(2900, 1, 1);
    public final LocalDate CLAIM_VALID_DATE_OF_INCIDENT = LocalDate.of(2025, 1, 1);
    public final LocalDate INSURANCE_START_DATE = LocalDate.of(2024, 11, 15);
    public final LocalDate INSURANCE_END_DATE = LocalDate.of(2024, 11, 20);
    public final LocalDate AGREEMENT_DATE = LocalDate.of(2024, 12, 25);
    public final LocalDate BIRTHDAY_DATE = LocalDate.of(1980, 3, 14);

    public final InsuranceStatus INSURANCE_STATUS = InsuranceStatus.PENDING;
    public final Instalment INSTALMENT = Instalment.ONE;
    public final DocumentType DOCUMENT_TYPE_PHOTOGRAPH = DocumentType.PHOTOGRAPH;
    public final PaymentStatus PAYMENT_STATUS = PaymentStatus.PAID;
    public final InsuranceType INSURANCE_TYPE = InsuranceType.BASIC;


}