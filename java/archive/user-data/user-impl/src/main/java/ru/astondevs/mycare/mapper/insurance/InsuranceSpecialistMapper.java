package ru.astondevs.mycare.mapper.insurance;

import org.mapstruct.Mapper;
import org.mapstruct.Mapping;
import ru.astondevs.mycare.dto.template.InsuranceSpecialistDto;
import ru.astondevs.mycare.model.entity.InsuranceSpecialist;

/**
 * Маппер для преобразования {@linkplain InsuranceSpecialist} и {@linkplain InsuranceSpecialistDto}
 */
@Mapper(componentModel = "spring")
public interface InsuranceSpecialistMapper {

    /**
     * Преобразует {@link InsuranceSpecialist} в {@link InsuranceSpecialistDto}
     *
     * @param insuranceSpecialist Объект типа InsuranceSpecialist для преобразования
     * @return {@link InsuranceSpecialistDto}
     */
    @Mapping(source = "moderator", target = "isModerator")
    InsuranceSpecialistDto mapToDto(InsuranceSpecialist insuranceSpecialist);
}
