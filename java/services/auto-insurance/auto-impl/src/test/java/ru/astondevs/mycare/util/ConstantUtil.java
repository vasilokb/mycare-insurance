package ru.astondevs.mycare.util;

import java.math.BigDecimal;
import java.time.LocalDate;
import java.time.LocalDateTime;
import java.time.Year;
import java.util.List;
import java.util.UUID;
import lombok.experimental.UtilityClass;
import ru.astondevs.mycare.model.enums.Category;
import ru.astondevs.mycare.model.enums.ClaimStatus;
import ru.astondevs.mycare.model.enums.DocumentType;
import ru.astondevs.mycare.model.enums.InsuranceStatus;
import ru.astondevs.mycare.model.enums.InsuranceType;
import ru.astondevs.mycare.model.enums.PaymentFrequency;
import ru.astondevs.mycare.model.enums.PaymentStatus;

@UtilityClass
public class ConstantUtil {

    public final UUID INDIVIDUAL_ID = UUID.fromString("70ba21bb-4173-4383-8b02-cbc989c2fefc");
    public final UUID INSURANCE_ID = UUID.fromString("41e1f2b5-1ed6-4598-8df7-3a6d5a6d7e1e");
    public final UUID INSURANCE_ID_RENEWAL = UUID.fromString(
        "0e39537e-cdfc-4c4f-a0b3-e04cc2b5f206");
    public final UUID AGREEMENT_ID = UUID.fromString("66134c31-b603-41a5-b9b1-6613db5ba48a");
    public final UUID AUTO_ID = UUID.fromString("f743deb3-181e-4f0f-a435-53c36c331946");
    public final UUID AUTO_PROGRAM_ID = UUID.fromString("bb4afd48-bf5e-4789-bb30-2d299a9a8119");
    public final UUID CLAIM_ID = UUID.fromString("80194c31-b603-41a5-b9b1-8019db5ba48a");
    public final UUID DOCUMENT_ID = UUID.fromString("cfd55ca1-0a99-4cfe-8846-58293e616d12");
    public final String DAMAGE_DESCRIPTION = "Valid damage description";
    public final String AUTO_REG_NUMBER = "K777PA";
    public final String REGISTERED_CITY = "Grozniy";
    public final String PTS = "62SR011899";
    public final String VIN = "1032ER1G65WE4HG6E";
    public final String DOCUMENT_NAME = "damage_photo_1.jpg";
    public final String DOCUMENT_URL = "https://example.com/documents/damage_photo_1.jpg";
    public final String AGREEMENT_NUMBER = "AUT-124090001";
    public final String AUTO_BRAND = "Rolls-Royce";
    public final String AUTO_MODEL = "Phantom";
    public final String AUTO_MODIFICATION = "Sedan";
    public final Integer AUTO_POWER = 571;
    public final BigDecimal CLAIM_AMOUNT = new BigDecimal("1337.49");
    public final BigDecimal INSURANCE_COST = new BigDecimal("12345.67");
    public final BigDecimal INSURANCE_COST_RENEWAL = new BigDecimal("13245.21");
    public final LocalDate INSURANCE_START_DATE = LocalDate.of(2023, 5, 12);
    public final LocalDate INSURANCE_START_DATE_RENEWAL = LocalDate.of(2024, 6, 19);
    public final LocalDate INSURANCE_END_DATE = LocalDate.of(2024, 5, 11);
    public final LocalDate INSURANCE_END_DATE_RENEWAL = LocalDate.of(2025, 6, 18);
    public final Year AUTO_YEAR = Year.of(2023);
    public final PaymentFrequency INSURANCE_PAYMENT_FREQUENCY = PaymentFrequency.ONCE_IN_TWELVE_MONTHS;
    public final PaymentFrequency INSURANCE_PAYMENT_FREQUENCY_RENEWAL = PaymentFrequency.ONCE_IN_SIX_MONTHS;
    public final BigDecimal INSURANCE_PAYMENT_SUM = new BigDecimal("1234567.89");
    public final BigDecimal INSURANCE_PAYMENT_SUM_RENEWAL = new BigDecimal("1432567.07");
    public final DocumentType DOCUMENT_TYPE = DocumentType.PHOTOGRAPH;
    public final InsuranceType INSURANCE_TYPE = InsuranceType.CASCO;
    public final LocalDate LOCAL_OF_AGREEMENT = LocalDate.of(2024, 9, 3);
    public final LocalDate DATE_OF_ACCIDENT = LocalDate.of(2024, 11, 20);
    public final LocalDateTime DATE_OF_CLAIM = LocalDateTime.of(2021, 3, 15, 12, 42, 24);
    public final LocalDateTime DOCUMENT_UPLOAD_DATE = LocalDateTime.of(2020, 2, 14, 7, 12, 37);
    public final ClaimStatus CLAIM_STATUS = ClaimStatus.PENDING;
    public final Category CATEGORY = Category.CAR;
    public final PaymentStatus PAYMENT_STATUS = PaymentStatus.PENDING;
    public final LocalDateTime INSURANCE_CREATION_DATE = LocalDateTime.of(2023, 5, 12, 13, 37, 42);
    public final LocalDateTime INSURANCE_CREATION_DATE_RENEWAL = LocalDateTime.of(2024, 6, 15, 12,
        28, 24);
    public final InsuranceStatus INSURANCE_STATUS = InsuranceStatus.PENDING;
    public final String INSURANCE_REJECTION_REPORT = "Причина отклонения заявки на оформление страхового договора";
    public final BigDecimal INSURANCE_SUM_INSURED = new BigDecimal("159842.32");
    public final int ZERO_AFFECTED_ROWS = 0;
    public final boolean AGREEMENT_IS_ACTIVE = true;
    public final String AUTO_AGREEMENT_URL = "/api/v1/auto-service/auto-agreement";
    public final String DOCUMENTS_URL = "/api/v1/auto-service/documents";
    public final String INSURANCE_BASE_URL = "/api/v1/auto-service/auto-insurance";
    public final List<String> FILE_ID_LIST = List.of("6806a483e8e49020a7fa8329");
    public final byte[] DATA_DOCUMENT = new byte[]{1, 2, 24, 23, 32, 42,};
    public final PaymentStatus EXPECTED_PAYMENT_STATUS = PaymentStatus.PAID;
    public final String GENERATED_AGREEMENT_NUMBER = "AGR-2025-0001";
    public final UUID EXISTING_INSURANCE_ID = UUID.randomUUID();
    public final UUID NON_EXISTING_INSURANCE_ID = UUID.randomUUID();
}
