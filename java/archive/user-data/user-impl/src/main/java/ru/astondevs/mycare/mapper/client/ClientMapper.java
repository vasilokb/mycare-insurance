package ru.astondevs.mycare.mapper.client;

import org.mapstruct.Mapper;
import ru.astondevs.mycare.dto.client.ClientDto;
import ru.astondevs.mycare.model.entity.Client;

/**
 * Маппер для преобразования {@linkplain Client} и {@linkplain ClientDto}
 *
 * @author FIlipp Stavcev
 */
@Mapper(componentModel = "spring")
public interface ClientMapper {

    /**
     * Преобразует {@link Client} в {@link ClientDto}
     *
     * @param client Объект типа Client для преобразования
     * @return {@link ClientDto}
     */
    ClientDto mapToDto(Client client);

    /**
     * Преобразует {@link ClientDto} в {@link Client}
     *
     * @param clientDto Объект типа ClientDto для преобразования
     * @return {@link Client}
     */
    Client mapToEntity(ClientDto clientDto);
}
