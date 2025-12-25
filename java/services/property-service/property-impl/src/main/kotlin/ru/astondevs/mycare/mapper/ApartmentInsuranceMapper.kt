package ru.astondevs.mycare.mapper

import org.mapstruct.Mapper
import org.mapstruct.Mapping
import ru.astondevs.mycare.dto.request.apartment.ApartmentInsuranceRequestBody
import ru.astondevs.mycare.service.impl.dto.ApartmentInsuranceProcessDto

/**
 * Маппер для преобразования между [ApartmentInsuranceRequestBody] и [ApartmentInsuranceProcessDto].
 *
 */
@Mapper(componentModel = "spring")
interface ApartmentInsuranceMapper {
    /**
     * Преобразует объект [ApartmentInsuranceRequestBody] в [ApartmentInsuranceProcessDto].
     *
     *
     * Этот метод используется для преобразования данных из запроса на оформление страхования квартиры в DTO,
     * которое будет использоваться в дальнейшем процессе обработки.
     *
     * @param request запрос на оформление страхования квартиры
     * @return DTO для процесса оформления страхования квартиры
     */
    @Mapping(target = "propertyInsurance", ignore = true)
    fun toProcessDto(request: ApartmentInsuranceRequestBody): ApartmentInsuranceProcessDto
}
