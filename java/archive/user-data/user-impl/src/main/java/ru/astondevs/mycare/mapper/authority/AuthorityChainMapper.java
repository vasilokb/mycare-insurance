package ru.astondevs.mycare.mapper.authority;

import java.time.LocalDate;
import org.mapstruct.Mapper;
import org.mapstruct.Mapping;
import ru.astondevs.mycare.dto.authority.AuthorityCreateDto;
import ru.astondevs.mycare.model.entity.Authority;
import ru.astondevs.mycare.model.entity.PersonForContact;
import ru.astondevs.mycare.service.chain.company.CompanyChainPart;

/**
 * Маппер для преобразования {@linkplain AuthorityCreateDto} и {@linkplain Authority}
 *
 * @author Egor Chagorov
 * @see CompanyChainPart
 */
@Mapper(componentModel = "spring")
public interface AuthorityChainMapper {

    /**
     * Преобразует {@link AuthorityCreateDto}в {@link Authority}
     *
     * @param authorityDto DTO, содержащий данные полномочий
     * @return {@link Authority}
     */
    @Mapping(target = "personForContact", ignore = true)
    @Mapping(target = "startDate", ignore = true)
    @Mapping(target = "expirationDate", ignore = true)
    Authority mapToChainEntity(AuthorityCreateDto authorityDto);

    /**
     * Устанавливает дополнительные поля в {@link Authority}
     *
     * @param authority Объект Authority для установки данных
     * @param personForContact {@link PersonForContact}
     * @param startDate Дата начала действия
     * @param expirationDate Дата окончания действия
     * @return Обновленный {@link Authority}
     */
    default Authority setAdditionalFields(Authority authority, PersonForContact personForContact, LocalDate startDate, LocalDate expirationDate) {
        authority.setPersonForContact(personForContact);
        authority.setStartDate(startDate);
        authority.setExpirationDate(expirationDate);
        return authority;
    }
}
