package ru.astondevs.mycare.service;

import java.util.List;
import java.util.UUID;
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
import ru.astondevs.mycare.model.entity.PropertyInsurance;
import ru.astondevs.mycare.model.enums.PropertyType;
import ru.astondevs.mycare.service.impl.dto.BuildingInsuranceProcessDto;
import ru.astondevs.mycare.service.impl.dto.CommercialInsuranceProcessDto;

/**
 * Сервис для работы со {@linkplain PropertyInsurance страховками недвижимости}
 *
 * @author Filipp Stavcev
 */
public interface PropertyInsuranceService {

    /**
     * Получает список DTO страховок недвижимости по id физ.лица
     *
     * @param individualId id физ.лица
     * @return Список {@link PropertyInsuranceDto DTO страховок недвижимости}
     */
    List<PropertyInsuranceDto> propertyById(UUID individualId);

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
    PropertyInsuranceCreationResponseDto createApartmentInsurance(ApartmentInsuranceRequestBody request);

    /**
     * Создает страхование имущества предприятий (здание), обрабатывая запрос и применяя цепочку
     * обработки данных
     *
     * <p>Метод принимает запрос на оформление страхования имущества предприятий (здание) и
     * уникальный идентификатор. Он преобразует запрос в DTO для процесса оформления страхования,
     * устанавливает идентификатор, а затем последовательно обрабатывает DTO с помощью цепочки
     * компонентов</p>
     *
     * @param request запрос на оформление страхования имущества предприятий (здание), содержащий
     *                информацию имущества предприятий (здание) и адресе
     */
    BuildingInsuranceProcessDto createBuildingInsurance(BuildingInsuranceRequestBody request);

    /**
     * Создает страхование имущества предприятий (коммерческая недвижимость), обрабатывая запрос и
     * применяя цепочку обработки данных
     *
     * <p>Метод принимает запрос на оформление страхования имущества предприятий (коммерческая
     * недвижимость) и
     * уникальный идентификатор. Он преобразует запрос в DTO для процесса оформления страхования,
     * устанавливает идентификатор, а затем последовательно обрабатывает DTO с помощью цепочки
     * компонентов</p>
     *
     * @param request запрос на оформление страхования имущества предприятий (коммерческая
     *                недвижимость), содержащий информацию имущества предприятий (коммерческая
     *                недвижимость) и адресе
     */
    CommercialInsuranceProcessDto createCommercialInsurance(CommercialInsuranceRequestBody request);

    /**
     * Создает страхование дома, обрабатывая запрос и применяя цепочку обработки данных
     *
     * <p>Метод принимает запрос на оформление страхования дома и уникальный идентификатор. Он
     * преобразует запрос в DTO для процесса оформления страхования, устанавливает идентификатор, а
     * затем последовательно обрабатывает DTO с помощью цепочки компонентов</p>
     *
     * @param request запрос на оформление страхования дома, содержащий информацию о доме и адресе
     */
    void createIndividualHouseInsurance(IndividualHouseInsuranceRequestBody request);

    /**
     * Позволяет пользователям оформить заявление на продление страхового (Квартиры, дома)
     *
     * @param insuranceSaveDto содержит данные о заявление на страхование
     */
    UUID savePropertyInsuranceRenew(PropertyInsuranceSaveDto insuranceSaveDto);

    /**
     * Позволяет пользователям оформить заявление на продление страхового (Коммерческая недвижимость)
     *
     * @param requestBody содержит данные о заявление на страхование
     */
    UUID savePropertyInsuranceRenew(CommercialInsuranceRenewRequestBody requestBody);

    /**
     * Позволяет пользователям оформить заявление на продление страхового (Здания)
     *
     * @param requestBody содержит данные о заявление на страхование
     */
    UUID savePropertyInsuranceRenew(BuildingInsuranceRenewRequestBody requestBody);


    /***
     * Получение списка заявок на оформление полиса по id пользователя
     *
     * @param individualId id пользователя
     * @return список заявок
     */
    List<PropertyInsuranceByIndividualIdResponseDto> getInsuranceByIndividualId(UUID individualId);

    /**
     * Метод для получение списка заявок на страхование имущества ФЛ по id пользователя и типу недвижимости.
     *
     * @param individualId id пользователя
     * @param propertyType тип недвижимости
     * @return {@link PropertyTypeInsuranceDto} список заявок
     */
    List<PropertyTypeInsuranceDto> getInsurancesByTypeAndIndividualId(
        UUID individualId, PropertyType propertyType);
}
