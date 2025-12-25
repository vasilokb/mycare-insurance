package ru.astondevs.mycare.mapper;

import org.mapstruct.Mapper;
import org.mapstruct.Mapping;
import ru.astondevs.mycare.dto.request.CreateContactDtoRequest;
import ru.astondevs.mycare.model.entity.Contact;

/**
 * Маппер для преобразования {@linkplain Contact}
 */
@Mapper(componentModel = "spring")
public interface ContactMapper {
    /**
     * Преобразует {@linkplain CreateContactDtoRequest} в {@linkplain Contact}
     */
    @Mapping(target = "contactId", ignore = true)
    Contact toContactFromCreateContactDto(CreateContactDtoRequest contactDtoRequest);
}
