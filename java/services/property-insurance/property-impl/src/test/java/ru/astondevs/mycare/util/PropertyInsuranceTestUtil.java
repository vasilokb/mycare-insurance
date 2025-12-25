package ru.astondevs.mycare.util;

import java.math.BigDecimal;
import java.time.LocalDate;
import java.time.LocalDateTime;
import java.util.UUID;
import ru.astondevs.mycare.dto.PropertyInsuranceDto;
import ru.astondevs.mycare.dto.PropertyInsuranceSaveDto;
import ru.astondevs.mycare.dto.request.apartment.ApartmentAddressRequest;
import ru.astondevs.mycare.dto.request.apartment.ApartmentInsuranceRequestBody;
import ru.astondevs.mycare.dto.request.apartment.ApartmentPropertyInsuranceRequest;
import ru.astondevs.mycare.dto.request.apartment.ApartmentPropertyRequest;
import ru.astondevs.mycare.dto.response.PropertyInsuranceByIndividualIdResponseDto;
import ru.astondevs.mycare.dto.response.PropertyInsuranceCreationResponseDto;
import ru.astondevs.mycare.dto.response.PropertyTypeInsuranceDto;
import ru.astondevs.mycare.model.entity.Address;
import ru.astondevs.mycare.model.entity.Property;
import ru.astondevs.mycare.model.enums.InsuranceStatus;
import ru.astondevs.mycare.model.enums.PaymentFrequency;
import ru.astondevs.mycare.model.enums.PropertyType;
import ru.astondevs.mycare.model.enums.Usage;
import ru.astondevs.mycare.model.enums.WallMaterial;

public class PropertyInsuranceTestUtil {

    public static final UUID DEFAULT_INDIVIDUAL_ID = UUID.fromString(
        "3fa85f64-5717-4562-b3fc-2c963f66afa6");
    public static final UUID DEFAULT_PROPERTY_INSURANCE_ID = UUID.fromString(
        "4fa85f64-5717-4562-b3fc-2c963f66afa6");
    public static final UUID DEFAULT_ADDRESS_ID = UUID.fromString(
        "5fa85f64-5717-4562-b3fc-2c963f66afa6");
    public static final UUID DEFAULT_PROPERTY_ID = UUID.fromString(
        "6fa85f64-5717-4562-b3fc-2c963f66afa6");
    public static final UUID DEFAULT_COMPANY_ID = UUID.fromString(
        "7fa85f64-5717-4562-b3fc-2c963f66afa6");
    public static final UUID DEFAULT_PARENT_INSURANCE_ID = UUID.fromString(
        "8fa85f64-5717-4562-b3fc-2c963f66afa6");
    public static final PropertyType DEFAULT_PROPERTY_TYPE = PropertyType.APARTMENT_PROPERTY;

    public static ApartmentAddressRequest getApartmentAddressRequest() {
        return new ApartmentAddressRequest(
            "Россия",
            "Московская область",
            "Центральный",
            "Москва",
            "ул. Тверская",
            "15",
            "1",
            "25"
        );
    }

    public static ApartmentPropertyRequest getApartmentPropertyRequest() {
        return new ApartmentPropertyRequest(
            75,
            200000,
            300000,
            2010,
            Usage.SELF,
            false,
            WallMaterial.BRICK,
            PropertyType.APARTMENT_PROPERTY
        );
    }

    public static ApartmentPropertyInsuranceRequest getApartmentPropertyInsuranceRequest() {
        return new ApartmentPropertyInsuranceRequest(
            new BigDecimal("30000"),
            LocalDate.of(2024, 10, 1),
            LocalDate.of(2025, 10, 1),
            new BigDecimal("1500000"),
            new BigDecimal("15000"),
            InsuranceStatus.PENDING,
            PaymentFrequency.ONCE_IN_MONTH,
            true,
            false,
            true,
            false,
            "https://example.com/document.jpg"
        );
    }

    public static ApartmentInsuranceRequestBody getApartmentInsuranceRequestBody() {
        return new ApartmentInsuranceRequestBody(
            DEFAULT_INDIVIDUAL_ID,
            getApartmentAddressRequest(),
            getApartmentPropertyRequest(),
            getApartmentPropertyInsuranceRequest()
        );
    }

    public static PropertyInsuranceCreationResponseDto getPropertyInsuranceCreationResponseDto() {
        return new PropertyInsuranceCreationResponseDto(DEFAULT_PROPERTY_INSURANCE_ID);
    }

    public static PropertyInsuranceSaveDto getPropertyInsuranceSaveDto() {
        return new PropertyInsuranceSaveDto(
            DEFAULT_PROPERTY_ID,
            DEFAULT_ADDRESS_ID,
            DEFAULT_INDIVIDUAL_ID,
            DEFAULT_COMPANY_ID,
            DEFAULT_PARENT_INSURANCE_ID,
            new BigDecimal("25000"),
            LocalDate.now(),
            LocalDate.now().plusYears(1),
            new BigDecimal("2000000"),
            new BigDecimal("5000"),
            "https://example.com/document.pdf",
            InsuranceStatus.PENDING,
            PaymentFrequency.ONCE_IN_MONTH
        );
    }

    public static PropertyInsuranceDto getPropertyInsuranceDto() {
        Address address = new Address();
        address.setAddressId(DEFAULT_ADDRESS_ID);

        Property property = new Property();
        property.setPropertyId(DEFAULT_PROPERTY_ID);

        return PropertyInsuranceDto.builder()
            .propertyInsuranceId(DEFAULT_PROPERTY_INSURANCE_ID)
            .individualId(DEFAULT_INDIVIDUAL_ID)
            .address(address)
            .cost(new BigDecimal("25000"))
            .creationDate(LocalDateTime.now())
            .startDate(LocalDate.of(2024, 1, 1))
            .endDate(LocalDate.of(2025, 1, 1))
            .insuranceStatus(InsuranceStatus.PENDING)
            .parentInsuranceId(DEFAULT_PARENT_INSURANCE_ID)
            .rejectionReport(null)
            .rejectionDate(null)
            .sumInsured(new BigDecimal("2000000"))
            .paymentFrequency(PaymentFrequency.ONCE_IN_MONTH)
            .paymentSum(new BigDecimal("2083.33"))
            .companyId(DEFAULT_COMPANY_ID)
            .propertyId(property)
            .risksTheft(true)
            .risksFire(false)
            .risksFlooding(true)
            .risksDisasters(false)
            .documents("https://example.com/document.pdf")
            .build();
    }

    public static PropertyInsuranceByIndividualIdResponseDto getPropertyInsuranceByIndividualIdResponseDto() {
        return new PropertyInsuranceByIndividualIdResponseDto(
            DEFAULT_PROPERTY_INSURANCE_ID,
            DEFAULT_ADDRESS_ID,
            InsuranceStatus.PENDING,
            DEFAULT_INDIVIDUAL_ID,
            DEFAULT_PARENT_INSURANCE_ID,
            new BigDecimal("2000000"),
            true,
            false,
            true,
            false,
            LocalDateTime.now(),
            LocalDate.of(2024, 1, 1),
            LocalDate.of(2025, 1, 1),
            PaymentFrequency.ONCE_IN_MONTH,
            new BigDecimal("25000"),
            new BigDecimal("2083.33"),
            null
        );
    }

    public static PropertyTypeInsuranceDto getPropertyTypeInsuranceDto() {
        return PropertyTypeInsuranceDto.builder()
            .country("Россия")
            .region("Московская область")
            .district("Центральный")
            .city("Москва")
            .street("ул. Тверская")
            .houseNumber("15")
            .buildNumber("1")
            .apartmentNumber("25")
            .yearBuild(2010)
            .wallMaterial(WallMaterial.BRICK)
            .propertyType(DEFAULT_PROPERTY_TYPE)
            .cost(new BigDecimal("25000"))
            .creationDate(LocalDateTime.now())
            .startDate(LocalDate.of(2024, 1, 1))
            .endDate(LocalDate.of(2025, 1, 1))
            .insuranceStatus(InsuranceStatus.PENDING)
            .sumInsured(new BigDecimal("2000000"))
            .paymentFrequency(PaymentFrequency.ONCE_IN_MONTH)
            .build();
    }

    public static ApartmentInsuranceRequestBody getInvalidApartmentInsuranceRequestBody() {
        return new ApartmentInsuranceRequestBody(
            null,
            null,
            null,
            null
        );
    }

    public static PropertyInsuranceSaveDto getInvalidPropertyInsuranceSaveDto() {
        return new PropertyInsuranceSaveDto(
            null,
            null,
            null,
            null,
            null,
            null,
            null,
            null,
            null,
            null,
            null,
            null,
            null
        );
    }
}
