package ru.astondevs.mycare.mapper;

import org.mapstruct.Mapper;
import ru.astondevs.mycare.dto.request.apartment.ApartmentInsuranceRequestBody;
import ru.astondevs.mycare.service.impl.dto.ApartmentInsuranceProcessDto;

/**
 * Маппер для преобразования между {@link ApartmentInsuranceRequestBody} и {@link ApartmentInsuranceProcessDto}.
 *
 */
@Mapper(componentModel = "spring")
public interface ApartmentInsuranceMapper {

    /**
     * Преобразует объект {@link ApartmentInsuranceRequestBody} в {@link ApartmentInsuranceProcessDto}.
     *
     * <p>Этот метод используется для преобразования данных из запроса на оформление страхования квартиры в DTO,
     * которое будет использоваться в дальнейшем процессе обработки.</p>
     *
     * @param request запрос на оформление страхования квартиры
     * @return DTO для процесса оформления страхования квартиры
     */
    ApartmentInsuranceProcessDto toProcessDto(ApartmentInsuranceRequestBody request);
}
