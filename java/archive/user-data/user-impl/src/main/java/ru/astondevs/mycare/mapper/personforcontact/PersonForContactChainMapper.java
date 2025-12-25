package ru.astondevs.mycare.mapper.personforcontact;

import jakarta.validation.Valid;
import jakarta.validation.constraints.NotNull;
import org.mapstruct.Mapper;
import org.mapstruct.Mapping;
import ru.astondevs.mycare.dto.person.PersonForContactCreateDto;
import ru.astondevs.mycare.model.entity.Company;
import ru.astondevs.mycare.model.entity.PersonForContact;
import ru.astondevs.mycare.service.chain.company.CompanyChainPart;

/**
 * Маппер для преобразования объектов {@link PersonForContactCreateDto} и {@link PersonForContact}
 *
 * @author Egor Chagorov
 * @see CompanyChainPart
 */
@Mapper(componentModel = "spring")
public interface PersonForContactChainMapper {

    /**
     * Преобразует {@link PersonForContactCreateDto} в {@link PersonForContact}
     *
     * @param dto DTO, содержащий данные контактного лица
     * @return {@link PersonForContact}
     */
    @Mapping(target = "company", ignore = true)
    @Mapping(target = "registrationDate", expression = "java(java.time.LocalDateTime.now())")
    PersonForContact mapToChainEntity(@Valid @NotNull PersonForContact dto);

    /**
     * Устанавливает дополнительные поля в {@link PersonForContact}
     *
     * @param personForContact Объект PersonForContact для установки данных
     * @param company Объект Company, представляющий компанию
     * @return Обновленный {@link PersonForContact}
     */
    default PersonForContact setAdditionalFields(PersonForContact personForContact, Company company) {
        personForContact.setCompany(company);
        return personForContact;
    }
}
