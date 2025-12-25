package ru.astondevs.mycare.mapper;

import org.mapstruct.Mapper;
import ru.astondevs.mycare.dto.request.AutoProgramToCreateDto;
import ru.astondevs.mycare.model.entity.AutoProgram;

/**
 * Маппер для сущности  {@linkplain AutoProgram}
 *
 * @author Victor Vityushov
 */
@Mapper(componentModel = "spring")
public interface AutoProgramMapper {

    /**
     * Преобразует {@link AutoProgramToCreateDto} в {@link AutoProgram}
     *
     * @param autoProgramToCreateDto объект, который нужно преобразовать
     * @return {@link AutoProgram}
     */
    AutoProgram mapToEntity(AutoProgramToCreateDto autoProgramToCreateDto);
}
