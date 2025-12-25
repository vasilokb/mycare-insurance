package ru.astondevs.mycare.service.impl

import org.springframework.stereotype.Service
import org.springframework.transaction.annotation.Transactional
import org.springframework.util.CollectionUtils
import ru.astondevs.mycare.dto.PropertyInsuranceDto
import ru.astondevs.mycare.dto.PropertyInsuranceSaveDto
import ru.astondevs.mycare.dto.request.apartment.ApartmentInsuranceRequestBody
import ru.astondevs.mycare.dto.request.building.BuildingInsuranceRenewRequestBody
import ru.astondevs.mycare.dto.request.building.BuildingInsuranceRequestBody
import ru.astondevs.mycare.dto.request.commercial.CommercialInsuranceRenewRequestBody
import ru.astondevs.mycare.dto.request.commercial.CommercialInsuranceRequestBody
import ru.astondevs.mycare.dto.request.house.IndividualHouseInsuranceRequestBody
import ru.astondevs.mycare.dto.response.PropertyInsuranceByIndividualIdResponseDto
import ru.astondevs.mycare.dto.response.PropertyInsuranceCreationResponseDto
import ru.astondevs.mycare.dto.response.PropertyTypeInsuranceDto
import ru.astondevs.mycare.mapper.ApartmentInsuranceMapper
import ru.astondevs.mycare.mapper.BuildingInsuranceMapper
import ru.astondevs.mycare.mapper.CommercialInsuranceMapper
import ru.astondevs.mycare.mapper.IndividualHouseMapper
import ru.astondevs.mycare.mapper.PropertyInsuranceMapper
import ru.astondevs.mycare.model.entity.PropertyInsurance
import ru.astondevs.mycare.model.enums.PropertyType
import ru.astondevs.mycare.repository.PropertyInsuranceRepository
import ru.astondevs.mycare.repository.PropertyRepository
import ru.astondevs.mycare.service.AddressService
import ru.astondevs.mycare.service.PropertyInsuranceService
import ru.astondevs.mycare.service.impl.chain.build.BuildingPropertyInsuranceCreateChainPart
import ru.astondevs.mycare.service.impl.chain.insurance.PropertyInsuranceCreateChainPart
import ru.astondevs.mycare.service.impl.chain.commercial.CommercialInsuranceCreateChainPart
import ru.astondevs.mycare.service.impl.dto.ApartmentInsuranceProcessDto
import ru.astondevs.mycare.service.impl.dto.BuildingInsuranceProcessDto
import ru.astondevs.mycare.service.impl.dto.CommercialInsuranceProcessDto
import ru.astondevs.mycare.starterexceptionhandler.exception.NotFoundException
import ru.astondevs.mycare.util.constants.TextConstants
import java.time.LocalDateTime
import java.util.*

/**
 * Реализация сервиса для работы с [PropertyInsurance]
 *
 * @author Pavel Zhykhar
 */
@Service
class PropertyInsuranceServiceImpl(
    private val addressService: AddressService,
    private val propertyInsuranceRepository: PropertyInsuranceRepository,
    private val propertyRepository: PropertyRepository,
    private val propertyInsuranceMapper: PropertyInsuranceMapper,
    private val individualHouseMapper: IndividualHouseMapper,
    private val buildingInsuranceMapper: BuildingInsuranceMapper,
    private val apartmentInsuranceMapper: ApartmentInsuranceMapper,
    private val commercialInsuranceMapper: CommercialInsuranceMapper,
    private var propertyInsuranceCreateChainParts: List<PropertyInsuranceCreateChainPart>,
    private var commercialInsuranceCreateChainParts: List<CommercialInsuranceCreateChainPart>,
    private var buildingPropertyInsuranceCreateChainParts: List<BuildingPropertyInsuranceCreateChainPart>
) : PropertyInsuranceService {



    /**
     * Поиск данных о [страховок недвижимости][PropertyInsurance] по id
     *
     * @param individualId id в формате UUID
     * @return List<PropertyInsurance>, заявления на страхования недвижимости физ. лица
    </PropertyInsurance> */
    override fun propertyById(individualId: UUID): List<PropertyInsuranceDto> {
        return propertyInsuranceRepository.findAllByIndividualId(individualId).stream()
            .map { propertyInsurance: PropertyInsurance ->
                propertyInsuranceMapper.mapToDto(
                    propertyInsurance
                )
            }
            .toList()
    }

    /**
     * Создает страхование квартиры, обрабатывая запрос и применяя цепочку обработки данных
     *
     *
     * Метод принимает запрос на оформление страхования квартиры и уникальный идентификатор. Он
     * преобразует запрос в DTO для процесса оформления страхования, устанавливает идентификатор, а
     * затем последовательно обрабатывает DTO с помощью цепочки компонентов
     *
     * @param request запрос на оформление страхования квартиры, содержащий информацию о квартире и
     * адресе
     */
    override fun createApartmentInsurance(
        request: ApartmentInsuranceRequestBody
    ): PropertyInsuranceCreationResponseDto {
        var apartmentInsuranceProcessDto: ApartmentInsuranceProcessDto =
            apartmentInsuranceMapper.toProcessDto(
                request
            )

        for (chainPart in propertyInsuranceCreateChainParts) {
            apartmentInsuranceProcessDto = chainPart.process(apartmentInsuranceProcessDto)
        }

        return PropertyInsuranceCreationResponseDto(
            apartmentInsuranceProcessDto.propertyInsurance!!.propertyInsuranceId
        )
    }

    override fun createBuildingInsurance(
        request: BuildingInsuranceRequestBody
    ): BuildingInsuranceProcessDto {
        var buildingInsuranceProcessDto: BuildingInsuranceProcessDto =
            buildingInsuranceMapper.mapToDto(
                request
            )

        for (chainPart in buildingPropertyInsuranceCreateChainParts) {
            buildingInsuranceProcessDto = chainPart.process(buildingInsuranceProcessDto)
        }

        return buildingInsuranceProcessDto
    }

    override fun createCommercialInsurance(
        request: CommercialInsuranceRequestBody
    ): CommercialInsuranceProcessDto {
        var commercialInsuranceProcessDto: CommercialInsuranceProcessDto =
            commercialInsuranceMapper.mapToDto(
                request
            )

        for (chainPart in commercialInsuranceCreateChainParts) {
            commercialInsuranceProcessDto = chainPart.process(commercialInsuranceProcessDto)
        }

        return commercialInsuranceProcessDto
    }

    override fun createIndividualHouseInsurance(
        request: IndividualHouseInsuranceRequestBody
    ) {
        propertyInsuranceRepository.executeIndividualHouseProcedure(
            individualHouseMapper.requestBodyToProcedureDto(request)
        )
    }

    override fun savePropertyInsuranceRenew(insuranceSaveDto: PropertyInsuranceSaveDto): UUID {
        return propertyInsuranceRepository.savePropertyInsurance(insuranceSaveDto)
    }

    override fun savePropertyInsuranceRenew(requestBody: CommercialInsuranceRenewRequestBody): UUID {
        val propertyInsurance: PropertyInsurance =
            propertyInsuranceMapper.mapCommercialInsuranceRenewRequestBodyToEntity(
                requestBody
            )
        /*
        PropertyType propertyType = propertyTypeService.findById(requestBody.getPropertyTypeId());

        if (!propertyType.getPropertyTypeDescription()
            .equals(PropertyTypeDescription.COMMERCIAL_PROPERTY)) {
            throw new ResponseStatusException(HttpStatus.BAD_REQUEST,
                "Invalid type provided to propertyType");
        }
*/
        propertyInsuranceRepository.findById(requestBody.parentInsuranceId!!)
            .orElseThrow { NotFoundException("parentInsurance not found.") }

        propertyRepository.findById(requestBody.property!!.propertyId!!)
            .orElseThrow {
                NotFoundException(
                    "CommercialProperty with id: " + requestBody.property!!.propertyId + " not found."
                )
            }

        propertyInsurance.address = addressService.findAddressById(requestBody.addressId!!)
        propertyInsurance.creationDate = LocalDateTime.now()

        val save: PropertyInsurance =
            propertyInsuranceRepository.save<PropertyInsurance>(propertyInsurance)

        return save.propertyInsuranceId!!
    }

    override fun savePropertyInsuranceRenew(requestBody: BuildingInsuranceRenewRequestBody): UUID {
        val propertyInsurance: PropertyInsurance =
            propertyInsuranceMapper.mapBuildingInsuranceRenewRequestBodyToEntity(
                requestBody
            )

        propertyRepository.findById(requestBody.property!!.propertyId!!)
            .orElseThrow {
                NotFoundException(
                    "BuildingProperty with id: " + requestBody.property!!
                        .propertyId + " not found."
                )
            }

        propertyInsurance.address = addressService.findAddressById(requestBody.addressId!!)
        propertyInsurance.creationDate = LocalDateTime.now()

        val save: PropertyInsurance =
            propertyInsuranceRepository.save<PropertyInsurance>(propertyInsurance)

        return save.propertyInsuranceId!!
    }

    @Transactional(readOnly = true)
    override fun getInsuranceByIndividualId(
        individualId: UUID
    ): List<PropertyInsuranceByIndividualIdResponseDto> {
        val propertyInsurances: List<PropertyInsurance> = propertyInsuranceRepository
            .findByIndividualId(individualId)
        if (CollectionUtils.isEmpty(propertyInsurances)) {
            throw NotFoundException(
                TextConstants.PROPERTY_INSURANCE_NOT_FOUND.description
            )
        }
        return propertyInsurances
            .stream()
            .map { insurance: PropertyInsurance ->
                propertyInsuranceMapper.toIndividualIdResponseToDto(
                    insurance
                )
            }
            .toList()
    }

    /**
     * Метод для получение списка заявок на страхование имущества ФЛ по id пользователя и типу
     * недвижимости.
     *
     * @param individualId id пользователя
     * @param propertyType тип недвижимости
     * @return [PropertyTypeInsuranceDto] список заявок
     */
    @Transactional(readOnly = true)
    override fun getInsurancesByTypeAndIndividualId(
        individualId: UUID, propertyType: PropertyType
    ): List<PropertyTypeInsuranceDto> {
        val propertyInsurances: List<PropertyInsurance> = propertyInsuranceRepository
            .findByIndividualIdAndPropertyIdPropertyType(individualId, propertyType)
        if (CollectionUtils.isEmpty(propertyInsurances)) {
            throw NotFoundException(
                TextConstants.INSURANCE_NOT_FOUND_BY_INDIVIDUAL_ID_AND_TYPE.description.format(
                    individualId, propertyType.description
                )
            )
        }
        return propertyInsuranceMapper.mapToListPropertyTypeInsuranceDto(
            propertyInsurances
        )
    }
}
