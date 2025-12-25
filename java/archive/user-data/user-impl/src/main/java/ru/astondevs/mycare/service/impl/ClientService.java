package ru.astondevs.mycare.service.impl;

import static ru.astondevs.mycare.util.TextConstants.CLIENT_NOT_FOUND;

import java.util.List;
import java.util.UUID;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import ru.astondevs.mycare.dto.client.ClientDto;
import ru.astondevs.mycare.dto.client.ClientIdDto;
import ru.astondevs.mycare.exception.NotFoundException;
import ru.astondevs.mycare.mapper.client.ClientMapper;
import ru.astondevs.mycare.model.entity.Client;
import ru.astondevs.mycare.repository.ClientRepository;

/**
 * Реализация сервиса для работы с {@linkplain Client}
 *
 * @author Filipp Stavcev
 */
@Service
@RequiredArgsConstructor
public class ClientService {

    private final ClientRepository repository;
    private final ClientMapper mapper;

    /**
     * Получает {@link Client клиента} по id
     *
     * @param clientId id клиента для поиска
     * @return ClientDto, соответствующий id клиента
     * @throws NotFoundException если клиент с данным id не найден
     */
    public ClientDto getClientById(UUID clientId) {
        return repository.findById(clientId)
            .map(mapper::mapToDto)
            .orElseThrow(() -> new NotFoundException(CLIENT_NOT_FOUND.get()));
    }

    /**
     * Получает {@link Client клиента} по списку id
     *
     * @param clientId список id клиентов для поиска
     * @return List<ClientDto>, соответствующих id клиентов
     */
    public List<ClientDto> clientsByIdIn(List<UUID> clientId) {
        return repository.findAllByClientIdIn(clientId).stream()
            .map(mapper::mapToDto)
            .toList();
    }

    /**
     * Добавление клиента
     *
     * @param dto Дто клиента
     * @return Дто с Id созданного клиента
     */
    public ClientIdDto add(ClientDto dto) {
        Client client = repository.save(mapper.mapToEntity(dto));

        return new ClientIdDto(client.getClientId());
    }
}
