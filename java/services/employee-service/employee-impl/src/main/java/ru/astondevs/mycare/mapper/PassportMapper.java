package ru.astondevs.mycare.mapper;

import org.mapstruct.Mapper;
import org.mapstruct.MappingTarget;
import ru.astondevs.mycare.dto.passport.request.PassportRequestDto;
import ru.astondevs.mycare.dto.passport.response.PassportResponseDto;
import ru.astondevs.mycare.model.entity.EmployeePassport;

/**
 * Маппер для сущности {@link EmployeePassport}. Преобразует DTO запроса в сущность и обратно, а
 * также поддерживает обновление существующей сущности.
 *
 * @author Pavel
 */
@Mapper(componentModel = "spring")
public interface PassportMapper {

    EmployeePassport toEntity(PassportRequestDto request);

    PassportResponseDto toResponseDto(EmployeePassport savedPassport);

    void updateEntityFromDto(PassportRequestDto request,
        @MappingTarget EmployeePassport existingPassport);
}
