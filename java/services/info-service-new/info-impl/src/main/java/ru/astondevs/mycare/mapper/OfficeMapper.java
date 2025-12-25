package ru.astondevs.mycare.mapper;

import java.util.List;

import org.mapstruct.Mapper;
import org.mapstruct.Mapping;
import org.mapstruct.MappingTarget;
import ru.astondevs.mycare.dto.request.OfficeCreationRequestDto;
import ru.astondevs.mycare.dto.request.UpdateCityDto;
import ru.astondevs.mycare.dto.request.UpdateOfficeDto;
import ru.astondevs.mycare.dto.response.OfficeInfoResponseDto;
import ru.astondevs.mycare.dto.response.OfficeDto;
import ru.astondevs.mycare.dto.response.OfficePhotoResponseDto;
import ru.astondevs.mycare.model.entity.City;
import ru.astondevs.mycare.model.entity.Office;

/**
 * Маппер для сущности {@linkplain Office}
 *
 * @author Zolin Egor
 */
@Mapper(componentModel = "spring")
public interface OfficeMapper {

    /**
     * Преобразует объект {@link Office} в сущность {@link OfficeInfoResponseDto}.
     *
     * @param office сущность офиса
     * @return объект {@link OfficeInfoResponseDto}, DTO для вывода всей информации об офисе
     */
    OfficeInfoResponseDto toOfficeInfoDto(Office office);

    /**
     * Преобразует объект {@link OfficeCreationRequestDto} в сущность {@link Office}.
     *
     * @param officeCreationRequestDto DTO, содержащий данные об офисе
     * @return объект {@link Office}, созданный на основе данных из DTO
     */
    @Mapping(target = "updatedAt", ignore = true)
    @Mapping(target = "officeId", ignore = true)
    @Mapping(target = "createdAt", ignore = true)
    @Mapping(target = "city", ignore = true)
    @Mapping(source = "endTimeWeekend", target = "endTimeWeekend")
    Office mapToEntity(OfficeCreationRequestDto officeCreationRequestDto);

    List<OfficeDto> toDtoList(List<Office> offices);

    /**
     * Преобразует {@linkplain UpdateOfficeDto} в {@linkplain Office}
     */
    @Mapping(target = "officeId", ignore = true)
    @Mapping(target = "createdAt", ignore = true)
    @Mapping(target = "countryCode", ignore = true)
    @Mapping(target = "city", ignore = true)
    Office updateOfficeDtoToOffice(UpdateOfficeDto dto, @MappingTarget Office office);

    @Mapping(target = "cityId", ignore = true)
    City updateCityDtoToCity(UpdateCityDto dto);

    OfficePhotoResponseDto toOfficePhotoResponseDto(Office office);
}

