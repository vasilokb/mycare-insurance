package ru.astondevs.mycare.mapper.personforcontact;

import org.mapstruct.Mapper;
import org.mapstruct.Mapping;
import ru.astondevs.mycare.dto.person.PersonForContactDto;
import ru.astondevs.mycare.dto.person.PersonForContactUpdateDto;
import ru.astondevs.mycare.model.entity.PersonForContact;

/**
 * Маппер для преобразования объектов {@link PersonForContactDto} и {@link PersonForContact}
 *
 * @author Egor Chagorov
 */
@Mapper(componentModel = "spring")
public interface PersonForContactMapper {

    /**
     * Преобразует {@link PersonForContact} в {@link PersonForContactDto}
     *
     * @param entity сущность PersonForContact
     * @return {@link PersonForContactDto}
     */
    @Mapping(source = "signingAllowed", target = "isSigningAllowed")
    @Mapping(source = "blocked", target = "isBlocked")
    PersonForContactDto mapToDto(PersonForContact entity);

    /**
     * Преобразует {@link PersonForContactDto} в {@link PersonForContact}
     *
     * @param dto сущность PersonForContactDto
     * @return {@link PersonForContact}
     */
    @Mapping(source = "isSigningAllowed", target = "signingAllowed")
    @Mapping(source = "isBlocked", target = "blocked")
    PersonForContact mapToEntity(PersonForContactUpdateDto dto);
}
