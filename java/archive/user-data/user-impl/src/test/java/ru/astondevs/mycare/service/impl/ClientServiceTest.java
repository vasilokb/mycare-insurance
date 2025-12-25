package ru.astondevs.mycare.service.impl;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.mockito.Mockito.any;
import static org.mockito.Mockito.never;
import static org.mockito.Mockito.times;
import static org.mockito.Mockito.verify;
import static org.mockito.Mockito.when;

import java.util.List;
import java.util.Optional;
import java.util.UUID;
import org.jetbrains.annotations.Contract;
import org.jetbrains.annotations.NotNull;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;
import ru.astondevs.mycare.dto.client.ClientDto;
import ru.astondevs.mycare.dto.client.ClientIdDto;
import ru.astondevs.mycare.exception.NotFoundException;
import ru.astondevs.mycare.mapper.client.ClientMapper;
import ru.astondevs.mycare.model.entity.Client;
import ru.astondevs.mycare.repository.ClientRepository;

/**
 * Модульные тесты для {@linkplain ClientService}
 *
 * @author Filipp Stavcev
 */
@ExtendWith(MockitoExtension.class)
class ClientServiceTest {

    private static final int FIRST_INDEX = 0;
    private static final int SECOND_INDEX = 1;

    @Mock
    private ClientRepository repository;

    @Mock
    private ClientMapper mapper;

    @InjectMocks
    private ClientService service;

    private UUID clientId;
    private Client client;
    private ClientDto clientDto;

    @BeforeEach
    void setUp() {
        clientId = UUID.randomUUID();
        client = createClient();
        clientDto = createClientDto();
    }

    /**
     * Тестирует метод {@link ClientService#getClientById(UUID)} в случае, если клиент найден
     */
    @Test
    void testGetClientByIdClientFound() {
        when(repository.findById(clientId)).thenReturn(Optional.of(client));
        when(mapper.mapToDto(client)).thenReturn(clientDto);

        ClientDto result = service.getClientById(clientId);

        assertEquals(clientDto, result);

        verify(repository).findById(clientId);
        verify(mapper).mapToDto(client);
    }

    /**
     * Тестирует метод {@link ClientService#getClientById(UUID)} в случае, если клиент не найден
     */
    @Test
    void testGetClientByIdClientNotFound() {
        when(repository.findById(clientId)).thenReturn(Optional.empty());

        assertThrows(NotFoundException.class, () -> service.getClientById(clientId));

        verify(repository).findById(clientId);
        verify(mapper, never()).mapToDto(any());
    }

    /**
     * Тестирует метод {@link ClientService#clientsByIdIn(List)}
     */
    @Test
    void testClientsByIdIn() {
        List<UUID> clientIds = List.of(UUID.randomUUID(), UUID.randomUUID());
        List<Client> clients = List.of(createClient(), createClient());
        List<ClientDto> clientDtos = List.of(createClientDto(), createClientDto());

        when(repository.findAllByClientIdIn(clientIds)).thenReturn(clients);
        when(mapper.mapToDto(any(Client.class))).thenReturn
            (clientDtos.get(FIRST_INDEX), clientDtos.get(SECOND_INDEX));

        List<ClientDto> result = service.clientsByIdIn(clientIds);

        assertEquals(clientDtos, result);

        verify(repository).findAllByClientIdIn(clientIds);
        verify(mapper, times(clients.size())).mapToDto(any(Client.class));
    }

    /**
     * Тестирует метод {@link ClientService#add(ClientDto)}.
     */
    @Test
    void testAdd() {
        when(mapper.mapToEntity(clientDto)).thenReturn(client);
        when(repository.save(client)).thenReturn(client);

        ClientIdDto result = service.add(clientDto);

        assertEquals(client.getClientId(), result.getClientId());

        verify(mapper).mapToEntity(clientDto);
        verify(repository).save(client);
    }

    private @NotNull Client createClient() {
        Client client = new Client();
        client.setClientId(UUID.randomUUID());

        return client;
    }

    @Contract(" -> new")
    private @NotNull ClientDto createClientDto() {
        return new ClientDto();
    }
}
