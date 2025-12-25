package ru.astondevs.mycare.mapper.company;

import org.mapstruct.Mapper;
import org.mapstruct.Mapping;
import ru.astondevs.mycare.dto.company.CompanyDto;
import ru.astondevs.mycare.dto.company.CompanyGetDto;
import ru.astondevs.mycare.model.entity.Company;

/**
 * Маппер для преобразования  {@linkplain Company}
 *
 * @author Egor Chagorov
 */
@Mapper(componentModel = "spring")
public interface CompanyMapper {

    /**
     * Преобразует {@link Company} в {@link CompanyDto}
     *
     * @param company сущность Company
     * @return CompanyDto
     */
    @Mapping(source = "feedbackAllowed", target = "isFeedbackAllowed")
    CompanyGetDto mapToDto(Company company);

    /**
     * Преобразует {@link CompanyDto} в {@link Company}
     *
     * @param companyDto DTO, содержащий данные компании
     * @return {@link Company}
     */
    @Mapping(target = "registrationDate", expression = "java(java.time.LocalDateTime.now())")
    Company mapToEntity(CompanyDto companyDto);
}
