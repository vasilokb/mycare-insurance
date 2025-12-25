package ru.astondevs.mycare.mapper;

import org.mapstruct.Mapper;
import ru.astondevs.mycare.dto.request.AutoToCreateDto;
import ru.astondevs.mycare.model.entity.Auto;

/**
 * Маппер для сущности {@linkplain Auto}
 *
 * @author Victor Vityushov
 */
@Mapper(componentModel = "spring")
public interface AutoMapper {

    /**
     * Преобразует объект {@link AutoToCreateDto} в сущность {@link Auto}.
     *
     * @param autoToCreateDto DTO, содержащий данные об адресе
     * @return объект {@link Auto}, созданный на основе данных из DTO
     */
    Auto mapToEntity(AutoToCreateDto autoToCreateDto);
}
