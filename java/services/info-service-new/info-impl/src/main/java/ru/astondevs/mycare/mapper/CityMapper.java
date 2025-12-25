package ru.astondevs.mycare.mapper;

import java.util.List;
import java.util.stream.Collectors;
import org.mapstruct.Mapper;
import org.mapstruct.Mapping;
import org.mapstruct.Named;
import ru.astondevs.mycare.dto.request.OfficeCreationRequestDto;
import ru.astondevs.mycare.dto.response.CityResponseDto;
import ru.astondevs.mycare.model.entity.City;

/**
 * Маппер для сущности {@linkplain City}
 *
 * @author Zolin Egor
 */
@Mapper(componentModel = "spring")
public interface CityMapper {

    /**
     * Преобразует объект {@link OfficeCreationRequestDto} в сущность {@link City}.
     *
     * @param officeCreationRequestDto DTO, содержащий данные о городе
     * @return объект {@link City}, созданный на основе данных из DTO
     */
    @Mapping(target = "cityId", ignore = true)
    @Mapping(source = "cityName", target = "name")
    City mapToEntity(OfficeCreationRequestDto officeCreationRequestDto);

    /**
     * Преобразует список сущностей городов в DTO ответа.
     *
     * @param cities список сущностей городов
     * @return DTO информацией о городах
     */
    List<CityResponseDto> toDtoList(List<City> cities);

    @Named("toDto")
    @Mapping(target = "name", source = "name")
    CityResponseDto toDto(City city);

    default List<CityResponseDto> toUniqueDtoList(List<City> cities) {
        return cities.stream()
            .map(this::toDto)
            .distinct()
            .collect(Collectors.toList());
    }
}
