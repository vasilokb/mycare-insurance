package ru.astondevs.mycare.service.impl;

import static org.assertj.core.api.Assertions.assertThatThrownBy;
import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertNotNull;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.mockito.ArgumentMatchers.any;
import static org.mockito.Mockito.mock;
import static org.mockito.Mockito.never;
import static org.mockito.Mockito.times;
import static org.mockito.Mockito.verify;
import static org.mockito.Mockito.when;

import java.math.BigDecimal;
import java.time.LocalDate;
import java.util.Collections;
import java.util.List;
import java.util.Optional;
import java.util.UUID;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Nested;
import org.junit.jupiter.api.Test;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.MockitoAnnotations;
import ru.astondevs.mycare.dto.PropertyInsuranceDto;
import ru.astondevs.mycare.dto.PropertyInsuranceSaveDto;
import ru.astondevs.mycare.dto.request.building.BuildingInsuranceRenewRequestBody;
import ru.astondevs.mycare.dto.request.commercial.CommercialInsuranceRenewRequestBody;
import ru.astondevs.mycare.dto.request.house.IndividualHouseInsuranceRequestBody;
import ru.astondevs.mycare.dto.response.PropertyInsuranceByIndividualIdResponseDto;
import ru.astondevs.mycare.dto.response.PropertyTypeInsuranceDto;
import ru.astondevs.mycare.exception.notfound.BuildingPropertyNotFoundException;
import ru.astondevs.mycare.exception.notfound.CommercialPropertyNotFoundException;
import ru.astondevs.mycare.exception.notfound.InsuranceNotFoundException;
import ru.astondevs.mycare.exception.notfound.ParentInsuranceNotFoundException;
import ru.astondevs.mycare.exception.notfound.PropertyInsuranceNotFoundException;
import ru.astondevs.mycare.mapper.IndividualHouseMapper;
import ru.astondevs.mycare.mapper.PropertyInsuranceMapper;
import ru.astondevs.mycare.model.entity.Address;
import ru.astondevs.mycare.model.entity.Property;
import ru.astondevs.mycare.model.entity.PropertyInsurance;
import ru.astondevs.mycare.model.enums.InsuranceStatus;
import ru.astondevs.mycare.model.enums.PaymentFrequency;
import ru.astondevs.mycare.model.enums.PropertyType;
import ru.astondevs.mycare.repository.PropertyInsuranceRepository;
import ru.astondevs.mycare.repository.PropertyRepository;
import ru.astondevs.mycare.service.impl.chain.insurance.PropertyInsuranceCreateChainPart;
import ru.astondevs.mycare.util.ConstantsUtil;
import ru.astondevs.mycare.util.ObjectMapperUtils;

/**
 * Модульные тесты для {@linkplain PropertyInsuranceServiceImpl}
 *
 * @author Pavel Zhykhar
 */
public class PropertyInsuranceServiceImplTest {

    @Mock
    private AddressServiceImpl addressService;

    @Mock
    private PropertyInsuranceRepository propertyInsuranceRepository;

    @Mock
    private PropertyRepository propertyRepository;

    @Mock
    private PropertyInsuranceMapper propertyInsuranceMapper;

    @Mock
    private IndividualHouseMapper individualHouseMapper;

    @Mock
    private List<PropertyInsuranceCreateChainPart> propertyInsuranceCreateChainParts;

    @InjectMocks
    private PropertyInsuranceServiceImpl propertyInsuranceService;

    private BuildingInsuranceRenewRequestBody requestBody;
    private PropertyInsurance propertyInsurance;
    private UUID propertyInsuranceId;
    private UUID propertyId;
    private UUID addressId;

    @BeforeEach
    void setUp() {
        MockitoAnnotations.openMocks(this);

        propertyInsuranceId = UUID.randomUUID();
        propertyId = UUID.randomUUID();
        addressId = UUID.randomUUID();

        requestBody = new BuildingInsuranceRenewRequestBody();
        Property property = new Property();
        property.setPropertyId(propertyId);
        requestBody.setPropertyId(property);
        requestBody.setAddressId(addressId);

        propertyInsurance = new PropertyInsurance();
        propertyInsurance.setPropertyInsuranceId(propertyInsuranceId);

        PropertyInsuranceCreateChainPart chainPartMock = mock(
            PropertyInsuranceCreateChainPart.class);
        when(chainPartMock.process(any(
            ru.astondevs.mycare.service.impl.dto.ApartmentInsuranceProcessDto.class))).thenAnswer(
            invocation -> invocation.getArgument(0));
        when(propertyInsuranceCreateChainParts.iterator()).thenReturn(
            Collections.singletonList(chainPartMock).iterator());

    }

    @Test
    @DisplayName("Тест проверяет, что метод createIndividualHouseInsurance"
                 + " корректно вызывает executeIndividualHouseProcedure")
    void testCreateIndividualHouseInsurance() {

        IndividualHouseInsuranceRequestBody request = new IndividualHouseInsuranceRequestBody();

        propertyInsuranceService.createIndividualHouseInsurance(request);

        verify(propertyInsuranceRepository)
            .executeIndividualHouseProcedure(
                individualHouseMapper.requestBodyToProcedureDto(request));
    }

    /**
     * Проверяет получение списка страховок по ID физического лица.
     * <p>
     * Настраивает мок-репозиторий и маппер для возврата тестовых данных, затем вызывает
     * {@link AgreementServiceImpl#getAgreementById(UUID)} (UUID)} и проверяет, что результат
     * соответствует ожидаемому списку {@link PropertyInsuranceDto}
     * </p>
     *
     * @throws AssertionError если результат или вызовы методов не соответствуют ожиданиям
     */
    @Test
    void testGetPropertyInsurancesByIndividualId() {
        UUID ids = UUID.randomUUID();
        List<PropertyInsurance> propertyInsurances = List.of(createPropertyInsurances(),
            createPropertyInsurances());
        List<PropertyInsuranceDto> propertyInsuranceDto = List.of(createPropertyInsurancesDto(),
            createPropertyInsurancesDto());

        when(propertyInsuranceRepository.findAllByIndividualId(ids)).thenReturn(propertyInsurances);
        when(propertyInsuranceMapper.mapToDto(any(PropertyInsurance.class)))
            .thenReturn(propertyInsuranceDto.get(0), propertyInsuranceDto.get(1));

        List<PropertyInsuranceDto> result = propertyInsuranceService.propertyById(ids);

        System.out.println("Expected: " + propertyInsuranceDto);
        System.out.println("Actual: " + result);

        assertEquals(propertyInsuranceDto, result);

        verify(propertyInsuranceRepository).findAllByIndividualId(ids);
        verify(propertyInsuranceMapper, times(propertyInsurances.size())).mapToDto(
            any(PropertyInsurance.class));
    }

    @Nested
    class SavePropertyInsuranceRenewTests {

        private PropertyInsuranceSaveDto insuranceSaveDto;
        private UUID generatedId;

        @BeforeEach
        void setUp() {
            generatedId = UUID.randomUUID();
            insuranceSaveDto = new PropertyInsuranceSaveDto(
                UUID.randomUUID(),
                UUID.randomUUID(),
                UUID.randomUUID(),
                UUID.randomUUID(),
                UUID.randomUUID(),
                BigDecimal.valueOf(40000),
                LocalDate.now(),
                LocalDate.now().plusYears(1),
                BigDecimal.valueOf(150000),
                BigDecimal.valueOf(15000),
                "https://example.com/doc",
                InsuranceStatus.PENDING,
                PaymentFrequency.ONCE_IN_MONTH
            );
        }

        /**
         * Проверяет, что метод savePropertyInsuranceRenew() сохраняет данные страховки недвижимости
         * и возвращает сгенерированный идентификатор.
         */
        @Test
        void shouldSavePropertyInsuranceAndReturnGeneratedId() {
            when(propertyInsuranceRepository.savePropertyInsurance(insuranceSaveDto)).thenReturn(
                generatedId);

            UUID result = propertyInsuranceService.savePropertyInsuranceRenew(insuranceSaveDto);

            assertEquals(generatedId, result);
        }
    }

    private PropertyInsurance createPropertyInsurances() {
        return new PropertyInsurance();
    }

    private PropertyInsuranceDto createPropertyInsurancesDto() {
        return new PropertyInsuranceDto();
    }

    @Test
    @DisplayName("Возвращает корректный список заявлений")
    void testGetPropertyAgreement_WhenAgreementsExist() {
        UUID individualId = UUID.randomUUID();
        PropertyInsurance propertyInsurance = new PropertyInsurance();
        PropertyInsuranceByIndividualIdResponseDto dto = ObjectMapperUtils
            .getObject("propertyInsuranceByIndividualId.json",
                PropertyInsuranceByIndividualIdResponseDto.class);

        when(propertyInsuranceRepository.findByIndividualId(individualId))
            .thenReturn(List.of(propertyInsurance));
        when(propertyInsuranceMapper.toIndividualIdResponseToDto(propertyInsurance)).thenReturn(
            dto);

        List<PropertyInsuranceByIndividualIdResponseDto> result = propertyInsuranceService
            .getInsuranceByIndividualId(
                individualId);

        assertNotNull(result);
        assertEquals(1, result.size());
        assertEquals(dto, result.get(0));

        verify(propertyInsuranceRepository).findByIndividualId(individualId);
        verify(propertyInsuranceMapper).toIndividualIdResponseToDto(propertyInsurance);
    }

    /**
     * Тест на метод {@linkplain PropertyInsuranceServiceImpl#getInsuranceByIndividualId(UUID)}
     * Проверят, что метод getInsuranceByIndividualId выбрасывает корректное исключение
     * NotFoundException
     */

    @Test
    @DisplayName("Выбрасывает корректное исключение NotFoundException")
    void testGetPropertyAgreement_WhenNoAgreements() {
        UUID individualId = UUID.randomUUID();

        when(propertyInsuranceRepository.findByIndividualId(individualId))
            .thenReturn(List.of());

        PropertyInsuranceNotFoundException exception = assertThrows(
            PropertyInsuranceNotFoundException.class,
            () -> propertyInsuranceService.getInsuranceByIndividualId(individualId)
        );

        assertEquals(ConstantsUtil.PROPERTY_INSURANCE_NOT_FOUND.formatted(individualId),
            exception.getMessage());

        verify(propertyInsuranceRepository).findByIndividualId(individualId);
    }

    @Nested
    class GetInsurancesByTypeAndIndividualIdTests {

        private static UUID individualId;
        private static PropertyType propertyType;
        private List<PropertyInsurance> propertyInsurancesExpected;
        private List<PropertyTypeInsuranceDto> propertyTypeInsurancesDtoExpected;

        @BeforeEach
        void setUp() {
            individualId = UUID.randomUUID();
            propertyType = PropertyType.APARTMENT_PROPERTY;
            propertyInsurancesExpected = List.of(new PropertyInsurance());
            propertyTypeInsurancesDtoExpected = List.of(
                PropertyTypeInsuranceDto.builder()
                    .propertyType(propertyType)
                    .build());
        }


        @Test
        @DisplayName("Should return valid response List DTO if insurance with input individualId"
                     + " and propertyType exists")
        void getInsurancesByTypeAndIndividualId() {
            when(propertyInsuranceRepository.findByIndividualIdAndPropertyIdPropertyType(
                individualId, propertyType))
                .thenReturn(propertyInsurancesExpected);
            when(propertyInsuranceMapper.mapToListPropertyTypeInsuranceDto(
                propertyInsurancesExpected))
                .thenReturn(propertyTypeInsurancesDtoExpected);

            List<PropertyTypeInsuranceDto> propertyTypeInsuranceDtoActual =
                propertyInsuranceService.getInsurancesByTypeAndIndividualId(individualId,
                    propertyType);

            assertEquals(propertyTypeInsurancesDtoExpected, propertyTypeInsuranceDtoActual);
            verify(propertyInsuranceRepository).findByIndividualIdAndPropertyIdPropertyType(
                individualId,
                propertyType);
            verify(propertyInsuranceMapper).mapToListPropertyTypeInsuranceDto(
                propertyInsurancesExpected);
        }

        @Test
        @DisplayName("Review should throw NotFoundException when List DTO if insurance "
                     + "with input individualId and propertyType does not exist")
        void getInsurancesByTypeAndIndividualIdNotFound() {
            when(propertyInsuranceRepository.findByIndividualIdAndPropertyIdPropertyType(
                individualId, propertyType))
                .thenReturn(Collections.emptyList());

            assertThatThrownBy(
                () -> propertyInsuranceService.getInsurancesByTypeAndIndividualId(individualId,
                    propertyType))
                .isInstanceOf(InsuranceNotFoundException.class)
                .hasMessage(ConstantsUtil.INSURANCE_NOT_FOUND_BY_INDIVIDUAL_WHIT_ID_AND_TYPE
                    .formatted(individualId, propertyType.getDescription()));

            verify(propertyInsuranceRepository).findByIndividualIdAndPropertyIdPropertyType(
                individualId, propertyType);
            verify(propertyInsuranceMapper, never()).mapToListPropertyTypeInsuranceDto(any());
        }

        @Test
        @DisplayName("Проверка успешного сохранения страховки")
        void shouldSavePropertyInsuranceRenewSuccessfully() {
            when(propertyInsuranceMapper.mapBuildingInsuranceRenewRequestBodyToEntity(requestBody))
                .thenReturn(propertyInsurance);

            when(propertyRepository.findById(propertyId)).thenReturn(Optional.of(new Property()));

            when(addressService.findAddressById(addressId)).thenReturn(new Address());

            when(propertyInsuranceRepository.save(propertyInsurance)).thenReturn(propertyInsurance);

            UUID result = propertyInsuranceService.savePropertyInsuranceRenew(requestBody);

            assertEquals(propertyInsuranceId, result);
            verify(propertyInsuranceRepository).save(propertyInsurance);
        }

        @Test
        @DisplayName("Проверка, что выбрасывается NotFoundException, если parentId не найден")
        void shouldThrowExceptionWhenPropertyNotFound() {
            CommercialInsuranceRenewRequestBody requestBody = new CommercialInsuranceRenewRequestBody();
            Property property = new Property();
            UUID propertyId = UUID.randomUUID();
            property.setPropertyId(propertyId);
            requestBody.setPropertyId(property);
            requestBody.setParentInsuranceId(UUID.randomUUID());

            when(propertyInsuranceRepository.findById(requestBody.getParentInsuranceId()))
                .thenReturn(Optional.of(new PropertyInsurance()));

            when(propertyRepository.findById(propertyId)).thenReturn(Optional.empty());

            CommercialPropertyNotFoundException exception = assertThrows(
                CommercialPropertyNotFoundException.class, () ->
                    propertyInsuranceService.savePropertyInsuranceRenew(requestBody)
            );

            assertEquals(ConstantsUtil.COMMERCIAL_PROPERTY_NOT_FOUND_WITH_ID.formatted(propertyId),
                exception.getMessage());
            verify(propertyInsuranceRepository, never()).save(any());
        }

        @Test
        @DisplayName("Проверка, что выбрасывается NotFoundException, "
                     + "когда parentId (родительский идентификатор страховки) найден, "
                     + "но propertyId отсутствует")
        void shouldThrowExceptionWhenParentInsuranceNotFound() {
            CommercialInsuranceRenewRequestBody requestBody = new CommercialInsuranceRenewRequestBody();
            requestBody.setParentInsuranceId(UUID.randomUUID());

            when(propertyInsuranceRepository.findById(requestBody.getParentInsuranceId()))
                .thenReturn(Optional.empty());

            ParentInsuranceNotFoundException exception = assertThrows(
                ParentInsuranceNotFoundException.class, () ->
                    propertyInsuranceService.savePropertyInsuranceRenew(requestBody)
            );

            assertEquals(ConstantsUtil.PARENT_INSURANCE_NOT_FOUND, exception.getMessage());
            verify(propertyInsuranceRepository, never()).save(any());
        }
    }


    @Test
    @DisplayName("Проверка, что выбрасывается NotFoundException, если propertyId не найден")
    void shouldThrowExceptionWhenPropertyNotFound() {
        when(propertyRepository.findById(propertyId)).thenReturn(Optional.empty());

        BuildingPropertyNotFoundException exception = assertThrows(
            BuildingPropertyNotFoundException.class, () ->
                propertyInsuranceService.savePropertyInsuranceRenew(requestBody)
        );

        assertEquals(ConstantsUtil.BUILDING_PROPERTY_NOT_FOUND_WITH_ID.formatted(propertyId),
            exception.getMessage());
        verify(propertyInsuranceRepository, never()).save(any());
    }


}
