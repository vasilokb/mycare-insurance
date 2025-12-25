package ru.astondevs.mycare.mapper;

import org.mapstruct.Mapper;
import org.mapstruct.Mapping;
import org.mapstruct.MappingTarget;
import ru.astondevs.mycare.dto.request.CreateVacancyDtoRequest;
import ru.astondevs.mycare.dto.request.UpdateVacancyRequestDto;
import ru.astondevs.mycare.dto.request.UpdateVacancyStatusRequestDto;
import ru.astondevs.mycare.dto.response.CreateVacancyDtoResponse;
import ru.astondevs.mycare.dto.response.DetailedVacancyResponseDto;
import ru.astondevs.mycare.dto.response.VacancyGetResponseDto;
import ru.astondevs.mycare.dto.response.VacancyListGetResponseDto;
import ru.astondevs.mycare.model.entity.Vacancy;
import ru.astondevs.mycare.model.entity.Contact;
import ru.astondevs.mycare.model.entity.Office;

/**
 * Маппер для преобразования {@linkplain Vacancy}
 *
 * @author Zolin Egor
 */
@Mapper(componentModel = "spring")
public interface VacancyMapper {

    /**
     * Преобразует {@linkplain Vacancy} в {@linkplain VacancyGetResponseDto} с вложенной сущностью
     * {@linkplain Contact}
     *
     * @param vacancy который и содержит все вложенные поля
     * @return Dto для ответа на запрос
     */
    @Mapping(source = "vacancy.descriptionShort", target = "descriptionShort")
    VacancyGetResponseDto toVacancyGetResponseDto(Vacancy vacancy);

    @Mapping(target = "vacancyId", ignore = true)
    @Mapping(target = "updateAt", ignore = true)
    @Mapping(target = "office", ignore = true)
    @Mapping(target = "isUpdated", ignore = true)
    @Mapping(target = "isActive", ignore = true)
    @Mapping(target = "createdAt", ignore = true)
    @Mapping(target = "contact", ignore = true)
    Vacancy toVacancyFromCreateVacancyDto(CreateVacancyDtoRequest createVacancyDtoRequest);


    CreateVacancyDtoResponse toCreateVacancyDtoFromVacancy(Vacancy vacancy);


    /**
     * Преобразует {@linkplain UpdateVacancyRequestDto} в {@linkplain Vacancy}
     */
    @Mapping(target = "vacancyId", ignore = true)
    @Mapping(target = "updateAt", ignore = true)
    @Mapping(target = "tasks", ignore = true)
    @Mapping(target = "status", ignore = true)
    @Mapping(target = "requirements", ignore = true)
    @Mapping(target = "publicationDate", ignore = true)
    @Mapping(target = "office", ignore = true)
    @Mapping(target = "offers", ignore = true)
    @Mapping(target = "isUpdated", ignore = true)
    @Mapping(target = "isActive", ignore = true)
    @Mapping(target = "createdAt", ignore = true)
    @Mapping(target = "contact", ignore = true)
    void updateVacancyDtoToVacancy(UpdateVacancyRequestDto dto, @MappingTarget Vacancy vacancy);

    /**
     * Преобразует {@linkplain Vacancy} в {@linkplain VacancyListGetResponseDto.VacancyListElementDto} с вложенными сущностями
     * {@linkplain Contact} и {@linkplain Office}
     *
     * @param vacancy который и содержит все вложенные поля
     * @return Dto для ответа на запрос
     */
    @Mapping(source = "vacancy.descriptionShort", target = "descriptionShort")
    @Mapping(source = "vacancy.updateAt", target = "updatedAt")
    @Mapping(source = "vacancy.office.officeName", target = "officeName")
    @Mapping(source = "vacancy.office.officeId", target = "officeId")
    @Mapping(source = "vacancy.contact", target = "contactName")
    @Mapping(source = "vacancy.contact.contactId", target = "contactId")
    VacancyListGetResponseDto.VacancyListElementDto toVacancyListElementDto(Vacancy vacancy);

    default String mapContactName(Contact contact) {
        return contact.getFirstName() + " " + contact.getLastName();
    }

    /**
     * Преобразует {@linkplain UpdateVacancyStatusRequestDto} в {@linkplain Vacancy}
     */
    @Mapping(target = "vacancyId", ignore = true)
    @Mapping(target = "updateAt", ignore = true)
    @Mapping(target = "title", ignore = true)
    @Mapping(target = "tasks", ignore = true)
    @Mapping(target = "skills", ignore = true)
    @Mapping(target = "scheduleType", ignore = true)
    @Mapping(target = "salary", ignore = true)
    @Mapping(target = "requirements", ignore = true)
    @Mapping(target = "publicationDate", ignore = true)
    @Mapping(target = "office", ignore = true)
    @Mapping(target = "offers", ignore = true)
    @Mapping(target = "isUpdated", ignore = true)
    @Mapping(target = "isActive", ignore = true)
    @Mapping(target = "experience", ignore = true)
    @Mapping(target = "employmentType", ignore = true)
    @Mapping(target = "education", ignore = true)
    @Mapping(target = "descriptionShort", ignore = true)
    @Mapping(target = "createdAt", ignore = true)
    @Mapping(target = "contact", ignore = true)
    void updateVacancyStatusDtoToVacancy(UpdateVacancyStatusRequestDto dto, @MappingTarget Vacancy vacancy);

    /**
     * Преобразует {@linkplain Vacancy} в {@linkplain DetailedVacancyResponseDto} с вложенной сущностью
     * {@linkplain Contact}
     *
     * @param vacancy содержит все необходимые поля для маппинга
     * @return Dto для ответа на запрос
     */
    @Mapping(source = "vacancy.contact", target = "contactName")
    @Mapping(source = "vacancy.office.officeName", target = "placeWork.officeName")
    @Mapping(source = "vacancy.office.city.name", target = "placeWork.city")
    @Mapping(source = "vacancy.office.street", target = "placeWork.street")
    @Mapping(source = "vacancy.office.houseNumber", target = "placeWork.houseNumber")
    @Mapping(source = "vacancy.office.buildNumber", target = "placeWork.buildNumber")
    @Mapping(source = "vacancy.employmentType.description", target = "employType")
    @Mapping(source = "vacancy.scheduleType.description", target = "scheduleWork")
    DetailedVacancyResponseDto toDetailedVacancyResponseDto(Vacancy vacancy);
}
