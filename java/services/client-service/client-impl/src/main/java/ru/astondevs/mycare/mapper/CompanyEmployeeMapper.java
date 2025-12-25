package ru.astondevs.mycare.mapper;

import org.mapstruct.Mapper;
import org.mapstruct.Mapping;
import ru.astondevs.mycare.dto.companyemployee.response.CorporateClientResponseDto;
import ru.astondevs.mycare.model.entity.CompanyEmployee;

/**
 * Маппер для преобразования сущностей CompanyEmployee в DTO.
 * <p>
 * Этот интерфейс использует MapStruct для автоматического маппинга полей между сущностью
 * {@link CompanyEmployee} и DTO {@link CorporateClientResponseDto}. Основное назначение —
 * преобразование данных для API-ответов.
 *
 * @author Александр Зуев
 * @since 1.0
 */
@Mapper(componentModel = "spring")
public interface CompanyEmployeeMapper {

    /**
     * Преобразует сущность CompanyEmployee в DTO CorporateClientResponseDto.
     * <p>
     * Маппинг включает:
     * <ul>
     *     <li>createdAt — из company.createdAt</li>
     *     <li>inn — из company.inn</li>
     *     <li>fullName — из company.fullName</li>
     * </ul>
     *
     * @param companyEmployee сущность сотрудника компании {@link CompanyEmployee}
     * @return DTO корпоративного клиента {@link CorporateClientResponseDto}
     */
    @Mapping(target = "createdAt", source = "company.createdAt")
    @Mapping(target = "inn", source = "company.inn")
    @Mapping(target = "fullName", source = "company.fullName")
    CorporateClientResponseDto toDto(CompanyEmployee companyEmployee);
}