package ru.astondevs.mycare.mapper.authority;

import org.mapstruct.Mapper;
import ru.astondevs.mycare.dto.authority.AuthorityDto;
import ru.astondevs.mycare.model.entity.Authority;

/**
 * Маппер для преобразования {@linkplain Authority} и {@linkplain AuthorityDto}
 *
 * @author Egor Chagorov
 */
@Mapper(componentModel = "spring")
public interface AuthorityMapper {

    /**
     * Преобразует {@link Authority} в {@link AuthorityDto}
     *
     * @param authority сущность Authority
     * @return {@link AuthorityDto}
     */
    AuthorityDto mapToDto(Authority authority);
}
