package ru.astondevs.mycare.service.impl

import org.assertj.core.api.Assertions.assertThatThrownBy
import org.junit.jupiter.api.Assertions
import org.junit.jupiter.api.Assertions.assertEquals
import org.junit.jupiter.api.Assertions.assertNotNull
import org.junit.jupiter.api.BeforeEach
import org.junit.jupiter.api.DisplayName
import org.junit.jupiter.api.Nested
import org.junit.jupiter.api.Test
import org.junit.jupiter.api.extension.ExtendWith
import org.mockito.InjectMocks
import org.mockito.Mock
import org.mockito.Mockito
import org.mockito.junit.jupiter.MockitoExtension
import org.mockito.kotlin.any
import org.mockito.kotlin.times
import org.mockito.kotlin.verify
import org.mockito.kotlin.whenever
import ru.astondevs.mycare.dto.PropertyInsuranceDto
import ru.astondevs.mycare.dto.PropertyInsuranceSaveDto
import ru.astondevs.mycare.dto.request.building.BuildingInsuranceRenewRequestBody
import ru.astondevs.mycare.dto.request.commercial.CommercialInsuranceRenewRequestBody
import ru.astondevs.mycare.dto.request.house.IndividualHouseInsuranceRequestBody
import ru.astondevs.mycare.dto.response.PropertyInsuranceByIndividualIdResponseDto
import ru.astondevs.mycare.dto.response.PropertyTypeInsuranceDto
import ru.astondevs.mycare.mapper.*
import ru.astondevs.mycare.model.entity.Address
import ru.astondevs.mycare.model.entity.Property
import ru.astondevs.mycare.model.entity.PropertyInsurance
import ru.astondevs.mycare.model.enums.InsuranceStatus
import ru.astondevs.mycare.model.enums.PaymentFrequency
import ru.astondevs.mycare.model.enums.PropertyType
import ru.astondevs.mycare.repository.PropertyInsuranceRepository
import ru.astondevs.mycare.repository.PropertyRepository
import ru.astondevs.mycare.service.impl.chain.build.BuildingPropertyInsuranceCreateChainPart
import ru.astondevs.mycare.service.impl.chain.commercial.CommercialInsuranceCreateChainPart
import ru.astondevs.mycare.service.impl.chain.insurance.PropertyInsuranceCreateChainPart
import ru.astondevs.mycare.starterexceptionhandler.exception.NotFoundException
import ru.astondevs.mycare.util.ObjectMapperUtils
import ru.astondevs.mycare.util.constants.TextConstants
import java.math.BigDecimal
import java.time.LocalDate
import java.util.*


/**
 * Модульные тесты для [PropertyInsuranceServiceImpl]
 *
 * @author Pavel Zhykhar
 */
@ExtendWith(MockitoExtension::class)
class PropertyInsuranceServiceImplTest {
    @Mock
    private lateinit var addressService: AddressServiceImpl

    @Mock
    private lateinit var propertyInsuranceRepository: PropertyInsuranceRepository

    @Mock
    private lateinit var propertyRepository: PropertyRepository

    @Mock
    private lateinit var propertyInsuranceMapper: PropertyInsuranceMapper

    @Mock
    private lateinit var individualHouseMapper: IndividualHouseMapper

    @Mock
    private lateinit var buildingInsuranceMapper: BuildingInsuranceMapper

    @Mock
    private lateinit var propertyInsuranceCreateChainParts: MutableList<PropertyInsuranceCreateChainPart>

    @Mock
    private lateinit var apartmentInsuranceMapper: ApartmentInsuranceMapper

    @Mock
    private lateinit var buildingPropertyInsuranceCreateChainParts: List<BuildingPropertyInsuranceCreateChainPart>
    @Mock
    private lateinit var commercialInsuranceCreateChainParts: List<CommercialInsuranceCreateChainPart>
    @Mock
    private lateinit var commercialInsuranceMapper: CommercialInsuranceMapper


    @InjectMocks
    private lateinit var propertyInsuranceService: PropertyInsuranceServiceImpl

    private lateinit var requestBody: BuildingInsuranceRenewRequestBody
    private lateinit var propertyInsurance: PropertyInsurance
    private lateinit var propertyInsuranceId: UUID
    private lateinit var propertyId: UUID
    private lateinit var addressId: UUID

    @BeforeEach
    fun setUp() {
        propertyInsuranceService = PropertyInsuranceServiceImpl(
            addressService,
            propertyInsuranceRepository,
            propertyRepository,
            propertyInsuranceMapper,
            individualHouseMapper,
            buildingInsuranceMapper,
            apartmentInsuranceMapper,
            commercialInsuranceMapper,
            propertyInsuranceCreateChainParts,
            commercialInsuranceCreateChainParts,
            buildingPropertyInsuranceCreateChainParts
        )


        propertyInsuranceId = UUID.randomUUID()
        propertyId = UUID.randomUUID()
        addressId = UUID.randomUUID()

        requestBody = BuildingInsuranceRenewRequestBody(
            property = Property(
                propertyId = propertyId
            ),
            addressId = addressId
        )

        propertyInsurance = PropertyInsurance()
        propertyInsurance.propertyInsuranceId = propertyInsuranceId


        propertyInsuranceCreateChainParts = mutableListOf()
        propertyInsuranceCreateChainParts.add(
            Mockito.mock(
                PropertyInsuranceCreateChainPart::class.java
            )
        )
    }


    @Test
    @DisplayName(
        ("Тест проверяет, что метод createIndividualHouseInsurance" + " корректно вызывает executeIndividualHouseProcedure")
    )
    fun testCreateIndividualHouseInsurance() {
        val request = IndividualHouseInsuranceRequestBody()

        propertyInsuranceService.createIndividualHouseInsurance(request)

        verify(propertyInsuranceRepository).executeIndividualHouseProcedure(
            individualHouseMapper.requestBodyToProcedureDto(request)
        )
    }

    /**
     * Проверяет получение списка страховок по ID физического лица.
     *
     *
     * Настраивает мок-репозиторий и маппер для возврата тестовых данных, затем вызывает
     * [AgreementServiceImpl.getAgreementById] (UUID)} и проверяет, что результат
     * соответствует ожидаемому списку [PropertyInsuranceDto]
     *
     *
     * @throws AssertionError если результат или вызовы методов не соответствуют ожиданиям
     */
    @Test
    fun testGetPropertyInsurancesByIndividualId() {
        val ids = UUID.randomUUID()
        val propertyInsurances = listOf(
            createPropertyInsurances(), createPropertyInsurances()
        )
        val propertyInsuranceDto = listOf(
            createPropertyInsurancesDto(), createPropertyInsurancesDto()
        )

        whenever(
            propertyInsuranceRepository.findAllByIndividualId(
                ids
            )
        ).thenReturn(propertyInsurances)

        whenever(
            propertyInsuranceMapper.mapToDto(
                any<PropertyInsurance>()
            )
        ).thenReturn(propertyInsuranceDto[0], propertyInsuranceDto[1])

        val result: List<PropertyInsuranceDto> = propertyInsuranceService.propertyById(ids)

        println("Expected: $propertyInsuranceDto")
        println("Actual: $result")

        assertEquals(propertyInsuranceDto, result)

        verify(propertyInsuranceRepository).findAllByIndividualId(ids)
        verify(
            propertyInsuranceMapper, times(propertyInsurances.size)
        ).mapToDto(
            any<PropertyInsurance>()
        )
    }

    @Nested
    internal inner class SavePropertyInsuranceRenewTests {
        private lateinit var insuranceSaveDto: PropertyInsuranceSaveDto
        private lateinit var generatedId: UUID

        @BeforeEach
        fun setUp() {
            generatedId = UUID.randomUUID()
            insuranceSaveDto = PropertyInsuranceSaveDto(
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
            )
        }

        /**
         * Проверяет, что метод savePropertyInsuranceRenew() сохраняет данные страховки недвижимости
         * и возвращает сгенерированный идентификатор.
         */
        @Test
        fun shouldSavePropertyInsuranceAndReturnGeneratedId() {
            whenever(
                propertyInsuranceRepository.savePropertyInsurance(
                    insuranceSaveDto
                )
            ).thenReturn(
                generatedId
            )

            val result = propertyInsuranceService.savePropertyInsuranceRenew(insuranceSaveDto)

            assertEquals(generatedId, result)
        }
    }

    private fun createPropertyInsurances(): PropertyInsurance {
        return PropertyInsurance()
    }

    private fun createPropertyInsurancesDto(): PropertyInsuranceDto {
        return PropertyInsuranceDto()
    }

    @Test
    @DisplayName("Возвращает корректный список заявлений")
    fun testGetPropertyAgreement_WhenAgreementsExist() {
        val individualId = UUID.randomUUID()
        val propertyInsurance = PropertyInsurance()
        val dto = ObjectMapperUtils.getObject(
            "propertyInsuranceByIndividualId.json",
            PropertyInsuranceByIndividualIdResponseDto::class.java
        )

        whenever(
            propertyInsuranceRepository.findByIndividualId(
                individualId
            )
        ).thenReturn(listOf(propertyInsurance))
        whenever(
            propertyInsuranceMapper.toIndividualIdResponseToDto(
                propertyInsurance
            )
        ).thenReturn(
            dto
        )

        val result: List<PropertyInsuranceByIndividualIdResponseDto?> =
            propertyInsuranceService.getInsuranceByIndividualId(
                individualId
            )

        assertNotNull(result)
        assertEquals(1, result.size)
        assertEquals(dto, result[0])

        verify(propertyInsuranceRepository).findByIndividualId(individualId)
        verify(propertyInsuranceMapper).toIndividualIdResponseToDto(propertyInsurance)
    }

    /**
     * Тест на метод [PropertyInsuranceServiceImpl.getInsuranceByIndividualId]
     * Проверят, что метод getInsuranceByIndividualId выбрасывает корректное исключение
     * NotFoundException
     */
    @Test
    @DisplayName("Выбрасывает корректное исключение NotFoundException")
    fun testGetPropertyAgreement_WhenNoAgreements() {
        val individualId = UUID.randomUUID()

        whenever(
            propertyInsuranceRepository.findByIndividualId(
                individualId
            )
        ).thenReturn(mutableListOf<PropertyInsurance>())

        val exception = Assertions.assertThrows(
            NotFoundException::class.java
        ) { propertyInsuranceService.getInsuranceByIndividualId(individualId) }

        assertEquals(
            TextConstants.PROPERTY_INSURANCE_NOT_FOUND.description.format(individualId),
            exception.message
        )

        verify(propertyInsuranceRepository).findByIndividualId(individualId)
    }

    @Nested
    internal inner class GetInsurancesByTypeAndIndividualIdTests {
        private lateinit var propertyInsurancesExpected: List<PropertyInsurance>
        private lateinit var propertyTypeInsurancesDtoExpected: List<PropertyTypeInsuranceDto>
        private lateinit var individualId: UUID
        private lateinit var propertyType: PropertyType

        @BeforeEach
        fun setUp() {
            individualId = UUID.randomUUID()
            propertyType = PropertyType.APARTMENT_PROPERTY
            propertyInsurancesExpected = listOf(PropertyInsurance())
            propertyTypeInsurancesDtoExpected = listOf(
                PropertyTypeInsuranceDto(propertyType = propertyType)
            )
        }


        @Test
        @DisplayName(
            ("Should return valid response List DTO if insurance with input individualId" + " and propertyType exists")
        )
        fun getInsurancesByTypeAndIndividualId() {
            whenever(
                propertyInsuranceRepository.findByIndividualIdAndPropertyIdPropertyType(
                    individualId, propertyType
                )
            ).thenReturn(propertyInsurancesExpected)
            whenever(
                propertyInsuranceMapper.mapToListPropertyTypeInsuranceDto(
                    propertyInsurancesExpected
                )
            ).thenReturn(propertyTypeInsurancesDtoExpected)

            val propertyTypeInsuranceDtoActual: List<PropertyTypeInsuranceDto?> =
                propertyInsuranceService.getInsurancesByTypeAndIndividualId(
                    individualId, propertyType
                )

            assertEquals(
                propertyTypeInsurancesDtoExpected, propertyTypeInsuranceDtoActual
            )
            verify(propertyInsuranceRepository).findByIndividualIdAndPropertyIdPropertyType(
                individualId, propertyType
            )
            verify(propertyInsuranceMapper).mapToListPropertyTypeInsuranceDto(
                propertyInsurancesExpected
            )
        }

        @Test
        @DisplayName(
            ("Review should throw NotFoundException when List DTO if insurance " + "with input individualId and propertyType does not exist")
        )
        fun getInsurancesByTypeAndIndividualIdNotFound() {
            whenever(
                propertyInsuranceRepository.findByIndividualIdAndPropertyIdPropertyType(
                    individualId, propertyType
                )
            ).thenReturn(mutableListOf())

            assertThatThrownBy {
                propertyInsuranceService.getInsurancesByTypeAndIndividualId(
                    individualId, propertyType
                )
            }.isInstanceOf(NotFoundException::class.java).hasMessage(
                TextConstants.INSURANCE_NOT_FOUND_BY_INDIVIDUAL_ID_AND_TYPE.description.format(
                    individualId, propertyType.description
                )
            )

            verify(
                propertyInsuranceRepository
            ).findByIndividualIdAndPropertyIdPropertyType(
                individualId, propertyType
            )
            verify(
                propertyInsuranceMapper, Mockito.never()
            ).mapToListPropertyTypeInsuranceDto(any())
        }

        @Test
        @DisplayName("Проверка успешного сохранения страховки")
        fun shouldSavePropertyInsuranceRenewSuccessfully() {
            whenever(
                propertyInsuranceMapper.mapBuildingInsuranceRenewRequestBodyToEntity(
                    requestBody
                )
            ).thenReturn(propertyInsurance)

            whenever(propertyRepository.findById(propertyId)).thenReturn(
                Optional.of(Property())
            )

            whenever(addressService.findAddressById(addressId)).thenReturn(
                Address()
            )

            whenever(
                propertyInsuranceRepository.save<PropertyInsurance?>(
                    propertyInsurance
                )
            ).thenReturn(propertyInsurance)

            val result = propertyInsuranceService.savePropertyInsuranceRenew(requestBody)

            assertEquals(propertyInsuranceId, result)
            verify(propertyInsuranceRepository).save<PropertyInsurance?>(
                propertyInsurance
            )
        }

        @Test
        @DisplayName("Проверка, что выбрасывается NotFoundException, если parentId не найден")
        fun shouldThrowExceptionWhenPropertyNotFound() {
            val requestBody = CommercialInsuranceRenewRequestBody()
            val property = Property()
            val propertyId = UUID.randomUUID()
            property.propertyId = propertyId
            requestBody.property = property
            requestBody.parentInsuranceId = UUID.randomUUID()

            whenever(
                propertyInsuranceRepository.findById(
                    requestBody.parentInsuranceId!!
                )
            ).thenReturn(Optional.of(PropertyInsurance()))

            whenever(propertyRepository.findById(propertyId))
                .thenReturn(
                    Optional.empty()
                )

            val exception: NotFoundException = Assertions.assertThrows(
                NotFoundException::class.java
            ) { propertyInsuranceService.savePropertyInsuranceRenew(requestBody) }

            assertEquals(
                "CommercialProperty with id: $propertyId not found.", exception.message
            )
            verify(
                propertyInsuranceRepository, Mockito.never()
            ).save<PropertyInsurance>(any())
        }

        @Test
        @DisplayName(
            ("Проверка, что выбрасывается NotFoundException, " + "когда parentId (родительский идентификатор страховки) найден, " + "но propertyId отсутствует")
        )
        fun shouldThrowExceptionWhenParentInsuranceNotFound() {
            val requestBody = CommercialInsuranceRenewRequestBody()
            requestBody.parentInsuranceId = UUID.randomUUID()

            whenever(
                propertyInsuranceRepository.findById(
                    requestBody.parentInsuranceId!!
                )
            ).thenReturn(Optional.empty())

            val exception: NotFoundException = Assertions.assertThrows(
                NotFoundException::class.java
            ) { propertyInsuranceService.savePropertyInsuranceRenew(requestBody) }

            assertEquals("parentInsurance not found.", exception.message)
            verify(
                propertyInsuranceRepository, Mockito.never()
            ).save<PropertyInsurance>(any())
        }
    }


    @Test
    @DisplayName("Проверка, что выбрасывается NotFoundException, если propertyId не найден")
    fun shouldThrowExceptionWhenPropertyNotFound() {
        whenever(propertyRepository.findById(propertyId)).thenReturn(
            Optional.empty()
        )

        val exception: NotFoundException = Assertions.assertThrows(
            NotFoundException::class.java
        ) {
            propertyInsuranceService.savePropertyInsuranceRenew(
                requestBody
            )
        }

        assertEquals(
            "BuildingProperty with id: $propertyId not found.", exception.message
        )
        verify(
            propertyInsuranceRepository, Mockito.never()
        ).save<PropertyInsurance>(any())
    }
}
