package ru.astondevs.mycare.mapper;

import org.mapstruct.Mapper;
import org.mapstruct.Mapping;
import org.mapstruct.MappingTarget;
import org.mapstruct.Named;
import ru.astondevs.mycare.dto.passport.request.PassportRequestDto;
import ru.astondevs.mycare.dto.passport.response.NoIdPassportResponseDto;
import ru.astondevs.mycare.dto.passport.response.PassportResponseDto;
import ru.astondevs.mycare.model.entity.Passport;
import ru.astondevs.mycare.model.projection.RepresentativeBioAndPassportProjection;

/**
 * Маппер для преобразования сущностей и DTO, связанных с паспортами.
 * <p>
 * Этот интерфейс использует MapStruct для автоматического маппинга полей между сущностями
 * {@link Passport}, DTO запросов/ответов и проекциями. Основное назначение — преобразование данных
 * для операций с паспортами в API.
 *
 * @author Александр Зуев
 * @since 1.0
 */
@Mapper(componentModel = "spring")
public interface PassportMapper {

    /**
     * Преобразует DTO запроса паспорта в сущность Passport.
     * <p>
     * Маппинг выполняется автоматически на основе имен полей.
     *
     * @param dto DTO запроса паспорта {@link PassportRequestDto}
     * @return сущность паспорта {@link Passport}
     */
    Passport fromRequestToEntity(PassportRequestDto dto);

    /**
     * Преобразует DTO ответа паспорта в сущность Passport.
     * <p>
     * Маппинг выполняется автоматически на основе имен полей.
     *
     * @param dto DTO ответа паспорта {@link PassportResponseDto}
     * @return сущность паспорта {@link Passport}
     */
    Passport fromResponseToEntity(PassportResponseDto dto);

    /**
     * Преобразует сущность Passport в DTO ответа.
     * <p>
     * Маппинг выполняется автоматически на основе имен полей.
     *
     * @param entity сущность паспорта {@link Passport}
     * @return DTO ответа паспорта {@link PassportResponseDto}
     */
    PassportResponseDto toDto(Passport entity);

    /**
     * Обновляет существующую сущность Passport данными из DTO запроса.
     * <p>
     * Игнорирует поле id при маппинге, чтобы избежать перезаписи идентификатора.
     *
     * @param dto      DTO запроса паспорта {@link PassportRequestDto}
     * @param passport целевая сущность паспорта для обновления {@link Passport}
     */
    @Mapping(target = "id", ignore = true)
    void updatePassportFromDto(PassportRequestDto dto, @MappingTarget Passport passport);

    /**
     * Преобразует проекцию RepresentativeBioAndPassportProjection в DTO NoIdPassportResponseDto.
     * <p>
     * Маппинг выполняется автоматически на основе имен полей. Именованный метод для специфического
     * использования.
     *
     * @param projection проекция биографии и паспорта представителя
     *                   {@link RepresentativeBioAndPassportProjection}
     * @return DTO ответа паспорта без ID {@link NoIdPassportResponseDto}
     */
    @Named("toNoIdPassport")
    NoIdPassportResponseDto toNoIdPassportResponseDto(
        RepresentativeBioAndPassportProjection projection);
}