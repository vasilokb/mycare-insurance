package ru.astondevs.mycare.mapper.phone;

import org.mapstruct.Mapper;
import ru.astondevs.mycare.dto.phone.PhoneToCreateDto;
import ru.astondevs.mycare.model.entity.Phone;

/**
 * Маппер для преобразования {@linkplain Phone} и {@linkplain PhoneToCreateDto}
 *
 * @author Filipp Stavcev
 */
@Mapper(componentModel = "spring")
public interface PhoneMapper {

    /**
     * Преобразует {@link Phone} в {@link PhoneToCreateDto}
     *
     * @param phone Объект Phone для преобразования
     * @return {@link PhoneToCreateDto}
     */
    PhoneToCreateDto mapToDto(Phone phone);

    /**
     * Преобразует {@link PhoneToCreateDto} в {@link Phone}
     *
     * @param phoneToCreateDto Объект PhoneDto для преобразования
     * @return {@link Phone}
     */
    Phone mapToEntity(PhoneToCreateDto phoneToCreateDto);
}
