package ru.astondevs.mycare.service.impl;

import java.time.LocalDateTime;
import java.util.List;
import java.util.UUID;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.util.CollectionUtils;
import ru.astondevs.mycare.dto.PropertyInsuranceDto;
import ru.astondevs.mycare.dto.PropertyInsuranceSaveDto;
import ru.astondevs.mycare.dto.request.apartment.ApartmentInsuranceRequestBody;
import ru.astondevs.mycare.dto.request.building.BuildingInsuranceRenewRequestBody;
import ru.astondevs.mycare.dto.request.building.BuildingInsuranceRequestBody;
import ru.astondevs.mycare.dto.request.commercial.CommercialInsuranceRenewRequestBody;
import ru.astondevs.mycare.dto.request.commercial.CommercialInsuranceRequestBody;
import ru.astondevs.mycare.dto.request.house.IndividualHouseInsuranceRequestBody;
import ru.astondevs.mycare.dto.response.PropertyInsuranceByIndividualIdResponseDto;
import ru.astondevs.mycare.dto.response.PropertyInsuranceCreationResponseDto;
import ru.astondevs.mycare.dto.response.PropertyTypeInsuranceDto;
import ru.astondevs.mycare.exception.notfound.BuildingPropertyNotFoundException;
import ru.astondevs.mycare.exception.notfound.CommercialPropertyNotFoundException;
import ru.astondevs.mycare.exception.notfound.InsuranceNotFoundException;
import ru.astondevs.mycare.exception.notfound.ParentInsuranceNotFoundException;
import ru.astondevs.mycare.exception.notfound.PropertyInsuranceNotFoundException;
import ru.astondevs.mycare.mapper.ApartmentInsuranceMapper;
import ru.astondevs.mycare.mapper.BuildingInsuranceMapper;
import ru.astondevs.mycare.mapper.CommercialInsuranceMapper;
import ru.astondevs.mycare.mapper.IndividualHouseMapper;
import ru.astondevs.mycare.mapper.PropertyInsuranceMapper;
import ru.astondevs.mycare.model.entity.PropertyInsurance;
import ru.astondevs.mycare.model.enums.PropertyType;
import ru.astondevs.mycare.repository.PropertyInsuranceRepository;
import ru.astondevs.mycare.repository.PropertyRepository;
import ru.astondevs.mycare.service.AddressService;
import ru.astondevs.mycare.service.PropertyInsuranceService;
import ru.astondevs.mycare.service.impl.chain.build.BuildingPropertyInsuranceCreateChainPart;
import ru.astondevs.mycare.service.impl.chain.insurance.PropertyInsuranceCreateChainPart;
import ru.astondevs.mycare.service.impl.chain.сommercial.CommercialInsuranceCreateChainPart;
import ru.astondevs.mycare.service.impl.dto.ApartmentInsuranceProcessDto;
import ru.astondevs.mycare.service.impl.dto.BuildingInsuranceProcessDto;
import ru.astondevs.mycare.service.impl.dto.CommercialInsuranceProcessDto;
import ru.astondevs.mycare.util.ConstantsUtil;

/**
 * Реализация сервиса для работы с {@linkplain PropertyInsurance}
 *
 * @author Pavel Zhykhar
 */
@Service
@RequiredArgsConstructor
public class PropertyInsuranceServiceImpl implements
    PropertyInsuranceService {

    private final AddressService addressService;

    private final PropertyInsuranceRepository propertyInsuranceRepository;
    private final PropertyRepository propertyRepository;

    private final List<PropertyInsuranceCreateChainPart> propertyInsuranceCreateChainParts;
    private final List<CommercialInsuranceCreateChainPart> commercialInsuranceCreateChainParts;
    private final List<BuildingPropertyInsuranceCreateChainPart> buildingPropertyInsuranceCreateChainParts;

    private final PropertyInsuranceMapper propertyInsuranceMapper;
    private final IndividualHouseMapper individualHouseMapper;
    private final BuildingInsuranceMapper buildingInsuranceMapper;
    private final ApartmentInsuranceMapper apartmentInsuranceMapper;
    private final CommercialInsuranceMapper commercialInsuranceMapper;

    /**
     * Поиск данных о {@link PropertyInsurance страховок недвижимости} по id
     *
     * @param individualId id в формате UUID
     * @return List<PropertyInsurance>, заявления на страхования недвижимости физ. лица
     */
    public List<PropertyInsuranceDto> propertyById(UUID individualId) {
        return propertyInsuranceRepository.findAllByIndividualId(individualId).stream()
            .map(propertyInsuranceMapper::mapToDto)
            .toList();
    }

    /**
     * Создает страхование квартиры, обрабатывая запрос и применяя цепочку обработки данных
     *
     * <p>Метод принимает запрос на оформление страхования квартиры и уникальный идентификатор. Он
     * преобразует запрос в DTO для процесса оформления страхования, устанавливает идентификатор, а
     * затем последовательно обрабатывает DTO с помощью цепочки компонентов</p>
     *
     * @param request запрос на оформление страхования квартиры, содержащий информацию о квартире и
     *                адресе
     */
    public PropertyInsuranceCreationResponseDto createApartmentInsurance(
        ApartmentInsuranceRequestBody request) {
        ApartmentInsuranceProcessDto apartmentInsuranceProcessDto = apartmentInsuranceMapper.toProcessDto(
            request);

        for (var chainPart : propertyInsuranceCreateChainParts) {
            apartmentInsuranceProcessDto = chainPart.process(apartmentInsuranceProcessDto);
        }

        return new PropertyInsuranceCreationResponseDto(
            apartmentInsuranceProcessDto.getPropertyInsurance().getPropertyInsuranceId());
    }

    @Override
    public BuildingInsuranceProcessDto createBuildingInsurance(
        BuildingInsuranceRequestBody request) {
        BuildingInsuranceProcessDto buildingInsuranceProcessDto = buildingInsuranceMapper.mapToDto(
            request);

        for (var chainPart : buildingPropertyInsuranceCreateChainParts) {
            buildingInsuranceProcessDto = chainPart.process(buildingInsuranceProcessDto);
        }

        return buildingInsuranceProcessDto;
    }

    @Override
    public CommercialInsuranceProcessDto createCommercialInsurance(
        CommercialInsuranceRequestBody request) {
        CommercialInsuranceProcessDto commercialInsuranceProcessDto = commercialInsuranceMapper.mapToDto(
            request);

        for (var chainPart : commercialInsuranceCreateChainParts) {
            commercialInsuranceProcessDto = chainPart.process(commercialInsuranceProcessDto);
        }

        return commercialInsuranceProcessDto;
    }

    @Override
    public void createIndividualHouseInsurance(
        IndividualHouseInsuranceRequestBody request) {
        propertyInsuranceRepository.executeIndividualHouseProcedure(
            individualHouseMapper.requestBodyToProcedureDto(request));
    }

    @Override
    public UUID savePropertyInsuranceRenew(PropertyInsuranceSaveDto insuranceSaveDto) {
        return propertyInsuranceRepository.savePropertyInsurance(insuranceSaveDto);
    }

    @Override
    public UUID savePropertyInsuranceRenew(CommercialInsuranceRenewRequestBody requestBody) {
        PropertyInsurance propertyInsurance = propertyInsuranceMapper.mapCommercialInsuranceRenewRequestBodyToEntity(
            requestBody);
/*
        PropertyType propertyType = propertyTypeService.findById(requestBody.getPropertyTypeId());

        if (!propertyType.getPropertyTypeDescription()
            .equals(PropertyTypeDescription.COMMERCIAL_PROPERTY)) {
            throw new ResponseStatusException(HttpStatus.BAD_REQUEST,
                "Invalid type provided to propertyType");
        }
*/
        propertyInsuranceRepository.findById(requestBody.getParentInsuranceId())
            .orElseThrow(() -> new ParentInsuranceNotFoundException(
                ConstantsUtil.PARENT_INSURANCE_NOT_FOUND));

        propertyRepository.findById(requestBody.getPropertyId().getPropertyId())
            .orElseThrow(() -> new CommercialPropertyNotFoundException(
                ConstantsUtil.COMMERCIAL_PROPERTY_NOT_FOUND_WITH_ID.formatted(
                    requestBody.getPropertyId().getPropertyId())));

        propertyInsurance.setAddress(addressService.findAddressById(requestBody.getAddressId()));
        propertyInsurance.setCreationDate(LocalDateTime.now());

        PropertyInsurance save = propertyInsuranceRepository.save(propertyInsurance);

        return save.getPropertyInsuranceId();
    }

    @Override
    public UUID savePropertyInsuranceRenew(BuildingInsuranceRenewRequestBody requestBody) {
        PropertyInsurance propertyInsurance = propertyInsuranceMapper.mapBuildingInsuranceRenewRequestBodyToEntity(
            requestBody);
/*
        PropertyType propertyType = propertyTypeService.findById(requestBody.getPropertyTypeId());

        if (!propertyType.getPropertyTypeDescription()
            .equals(PropertyTypeDescription.BUILDING_PROPERTY)) {
            throw new ResponseStatusException(HttpStatus.BAD_REQUEST,
                "Invalid type provided to propertyType");
  }
*/
        propertyRepository.findById(requestBody.getPropertyId().getPropertyId())
            .orElseThrow(() -> new BuildingPropertyNotFoundException(
                ConstantsUtil.BUILDING_PROPERTY_NOT_FOUND_WITH_ID.formatted(
                    requestBody.getPropertyId().getPropertyId())));

        propertyInsurance.setAddress(addressService.findAddressById(requestBody.getAddressId()));
        propertyInsurance.setCreationDate(LocalDateTime.now());

        PropertyInsurance save = propertyInsuranceRepository.save(propertyInsurance);

        return save.getPropertyInsuranceId();
    }

    @Override
    @Transactional(readOnly = true)
    public List<PropertyInsuranceByIndividualIdResponseDto> getInsuranceByIndividualId(
        UUID individualId) {
        List<PropertyInsurance> propertyInsurances = propertyInsuranceRepository
            .findByIndividualId(individualId);
        if (CollectionUtils.isEmpty(propertyInsurances)) {
            throw new PropertyInsuranceNotFoundException(
                ConstantsUtil.PROPERTY_INSURANCE_NOT_FOUND);
        }
        return propertyInsurances
            .stream()
            .map(propertyInsuranceMapper::toIndividualIdResponseToDto)
            .toList();
    }

    /**
     * Метод для получение списка заявок на страхование имущества ФЛ по id пользователя и типу
     * недвижимости.
     *
     * @param individualId id пользователя
     * @param propertyType тип недвижимости
     * @return {@link PropertyTypeInsuranceDto} список заявок
     */
    @Override
    @Transactional(readOnly = true)
    public List<PropertyTypeInsuranceDto> getInsurancesByTypeAndIndividualId(
        UUID individualId, PropertyType propertyType) {
        List<PropertyInsurance> propertyInsurances = propertyInsuranceRepository
            .findByIndividualIdAndPropertyIdPropertyType(individualId, propertyType);
        if (CollectionUtils.isEmpty(propertyInsurances)) {
            throw new InsuranceNotFoundException(
                ConstantsUtil.INSURANCE_NOT_FOUND_BY_INDIVIDUAL_WHIT_ID_AND_TYPE.formatted(individualId,
                    propertyType.getDescription()));
        }
        return propertyInsuranceMapper.mapToListPropertyTypeInsuranceDto(
            propertyInsurances);
    }
}
