package ru.astondevs.mycare.mapper;

import org.mapstruct.Mapper;
import org.mapstruct.Mapping;
import ru.astondevs.mycare.dto.company.response.SimpleCorporateClientResponseDto;
import ru.astondevs.mycare.dto.representative.response.RepresentativeUnattachedCompaniesResponseDto;
import ru.astondevs.mycare.model.entity.Representative;
import ru.astondevs.mycare.model.projection.CompanyRepresentativeProjection;

/**
 * Маппер для преобразования сущностей и проекций, связанных с представителями.
 * <p>
 * Этот интерфейс использует MapStruct для автоматического маппинга полей между сущностями
 * {@link Representative}, проекциями {@link CompanyRepresentativeProjection} и соответствующими
 * DTO. Основное назначение — преобразование данных для API-ответов о представителях и компаниях.
 *
 * @author Александр Зуев
 * @since 1.0
 */
@Mapper(componentModel = "spring")
public interface RepresentativeMapper {

    /**
     * Преобразует сущность Representative в DTO SimpleCorporateClientResponseDto.
     * <p>
     * Маппинг включает:
     * <ul>
     *     <li>createdAt — из company.createdAt</li>
     *     <li>inn — из company.inn</li>
     *     <li>fullName — из company.fullName</li>
     *     <li>representativeName — строится через {@link #buildRepresentativeName(Representative)}</li>
     *     <li>phone — из client.phone</li>
     *     <li>status — из client.status</li>
     * </ul>
     *
     * @param representative сущность представителя {@link Representative}
     * @return DTO простого корпоративного клиента {@link SimpleCorporateClientResponseDto}
     */
    @Mapping(target = "createdAt", source = "company.createdAt")
    @Mapping(target = "inn", source = "company.inn")
    @Mapping(target = "fullName", source = "company.fullName")
    @Mapping(target = "representativeName", expression = "java(buildRepresentativeName(representative))")
    @Mapping(target = "phone", source = "client.phone")
    @Mapping(target = "status", source = "client.status")
    SimpleCorporateClientResponseDto toDto(Representative representative);

    /**
     * Строит полное имя представителя из данных клиента.
     * <p>
     * Формирует строку в формате "Фамилия Имя Отчество" (отчество опционально).
     *
     * @param r сущность представителя {@link Representative}
     * @return полное имя представителя как строка
     */
    default String buildRepresentativeName(Representative r) {
        return r.getClient().getLastName() + " " +
               r.getClient().getFirstName() + " " +
               (r.getClient().getMiddleName() != null ? r.getClient().getMiddleName() : "");
    }

    /**
     * Преобразует проекцию CompanyRepresentativeProjection в DTO
     * RepresentativeUnattachedCompaniesResponseDto.
     * <p>
     * Маппинг выполняется автоматически на основе имен полей.
     *
     * @param projection проекция компании и представителя {@link CompanyRepresentativeProjection}
     * @return DTO неприкрепленных компаний представителя
     * {@link RepresentativeUnattachedCompaniesResponseDto}
     */
    RepresentativeUnattachedCompaniesResponseDto projectionToDto(
        CompanyRepresentativeProjection projection);
}