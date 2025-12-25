package ru.astondevs.mycare.service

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
import ru.astondevs.mycare.model.enums.PropertyType
import ru.astondevs.mycare.service.impl.dto.BuildingInsuranceProcessDto
import ru.astondevs.mycare.service.impl.dto.CommercialInsuranceProcessDto
import ru.astondevs.mycare.model.entity.PropertyInsurance
import java.util.UUID

/**
 * Сервис для работы со [страховками недвижимости][PropertyInsurance]
 *
 * @author Filipp Stavcev
 */
interface PropertyInsuranceService {
    /**
     * Получает список DTO страховок недвижимости по id физ.лица
     *
     * @param individualId id физ.лица
     * @return Список [DTO страховок недвижимости][PropertyInsuranceDto]
     */
    fun propertyById(individualId: UUID): List<PropertyInsuranceDto>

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
    fun createApartmentInsurance(request: ApartmentInsuranceRequestBody): PropertyInsuranceCreationResponseDto

    /**
     * Создает страхование имущества предприятий (здание), обрабатывая запрос и применяя цепочку
     * обработки данных
     *
     *
     * Метод принимает запрос на оформление страхования имущества предприятий (здание) и
     * уникальный идентификатор. Он преобразует запрос в DTO для процесса оформления страхования,
     * устанавливает идентификатор, а затем последовательно обрабатывает DTO с помощью цепочки
     * компонентов
     *
     * @param request запрос на оформление страхования имущества предприятий (здание), содержащий
     * информацию имущества предприятий (здание) и адресе
     */
    fun createBuildingInsurance(request: BuildingInsuranceRequestBody): BuildingInsuranceProcessDto

    /**
     * Создает страхование имущества предприятий (коммерческая недвижимость), обрабатывая запрос и
     * применяя цепочку обработки данных
     *
     *
     * Метод принимает запрос на оформление страхования имущества предприятий (коммерческая
     * недвижимость) и
     * уникальный идентификатор. Он преобразует запрос в DTO для процесса оформления страхования,
     * устанавливает идентификатор, а затем последовательно обрабатывает DTO с помощью цепочки
     * компонентов
     *
     * @param request запрос на оформление страхования имущества предприятий (коммерческая
     * недвижимость), содержащий информацию имущества предприятий (коммерческая
     * недвижимость) и адресе
     */
    fun createCommercialInsurance(request: CommercialInsuranceRequestBody): CommercialInsuranceProcessDto

    /**
     * Создает страхование дома, обрабатывая запрос и применяя цепочку обработки данных
     *
     *
     * Метод принимает запрос на оформление страхования дома и уникальный идентификатор. Он
     * преобразует запрос в DTO для процесса оформления страхования, устанавливает идентификатор, а
     * затем последовательно обрабатывает DTO с помощью цепочки компонентов
     *
     * @param request запрос на оформление страхования дома, содержащий информацию о доме и адресе
     */
    fun createIndividualHouseInsurance(request: IndividualHouseInsuranceRequestBody)

    /**
     * Позволяет пользователям оформить заявление на продление страхового (Квартиры, дома)
     *
     * @param insuranceSaveDto содержит данные о заявление на страхование
     */
    fun savePropertyInsuranceRenew(insuranceSaveDto: PropertyInsuranceSaveDto): UUID

    /**
     * Позволяет пользователям оформить заявление на продление страхового (Коммерческая недвижимость)
     *
     * @param requestBody содержит данные о заявление на страхование
     */
    fun savePropertyInsuranceRenew(requestBody: CommercialInsuranceRenewRequestBody): UUID

    /**
     * Позволяет пользователям оформить заявление на продление страхового (Здания)
     *
     * @param requestBody содержит данные о заявление на страхование
     */
    fun savePropertyInsuranceRenew(requestBody: BuildingInsuranceRenewRequestBody): UUID


    /***
     * Получение списка заявок на оформление полиса по id пользователя
     *
     * @param individualId id пользователя
     * @return список заявок
     */
    fun getInsuranceByIndividualId(individualId: UUID): List<PropertyInsuranceByIndividualIdResponseDto>

    /**
     * Метод для получение списка заявок на страхование имущества ФЛ по id пользователя и типу недвижимости.
     *
     * @param individualId id пользователя
     * @param propertyType тип недвижимости
     * @return [PropertyTypeInsuranceDto] список заявок
     */
    fun getInsurancesByTypeAndIndividualId(
        individualId: UUID, propertyType: PropertyType
    ): List<PropertyTypeInsuranceDto>
}
