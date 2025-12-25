package ru.astondevs.mycare.controller;

import static org.mockito.Mockito.any;
import static org.mockito.Mockito.when;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.get;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.post;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.content;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.jsonPath;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.status;

import java.util.List;
import java.util.UUID;
import org.jetbrains.annotations.Contract;
import org.jetbrains.annotations.NotNull;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.autoconfigure.web.servlet.WebMvcTest;
import org.springframework.boot.test.mock.mockito.MockBean;
import org.springframework.http.MediaType;
import org.springframework.test.web.servlet.MockMvc;
import org.springframework.test.web.servlet.ResultActions;
import ru.astondevs.mycare.dto.client.ClientDto;
import ru.astondevs.mycare.dto.client.ClientIdDto;
import ru.astondevs.mycare.service.impl.ClientService;

/**
 * Модульные тесты для {@linkplain ClientController}
 *
 * @author Filipp Stavcev
 */
@WebMvcTest(ClientController.class)
public class ClientControllerTest {

    @Autowired
    private MockMvc mockMvc;

    @MockBean
    private ClientService service;

    @Test
    public void testGetClientById() throws Exception {
        UUID clientId = UUID.randomUUID();
        ClientDto clientDto = new ClientDto();
        clientDto.setClientId(clientId);

        when(service.getClientById(clientId)).thenReturn(clientDto);

        performGetRequest("/api/v1/user-service/client", "clientId", clientId.toString())
            .andExpect(status().isOk())
            .andExpect(content().contentType(MediaType.APPLICATION_JSON))
            .andExpect(jsonPath("$.clientId").value(clientDto.getClientId().toString()));
    }

    @Test
    public void testClientsByIds() throws Exception {
        List<UUID> clientIds = List.of(UUID.fromString("3fa85f64-5717-4562-b3fc-2c963f66afa6"));
        ClientDto clientDto = new ClientDto();
        clientDto.setClientId(clientIds.get(0));
        List<ClientDto> clientDtos = List.of(clientDto);

        when(service.clientsByIdIn(clientIds)).thenReturn(clientDtos);

        performPostRequest("/api/v1/user-service/clients",
            "[\"3fa85f64-5717-4562-b3fc-2c963f66afa6\"]")
            .andExpect(status().isOk())
            .andExpect(content().contentType(MediaType.APPLICATION_JSON))
            .andExpect(jsonPath("$[0].clientId").value(clientDtos.get(0).getClientId().toString()));
    }

    @Test
    public void testAddClient() throws Exception {
        ClientDto clientDto = new ClientDto();
        clientDto.setEmail("valid.email@example.com");
        ClientIdDto clientIdDto = new ClientIdDto(
            UUID.fromString("3fa85f64-5717-4562-b3fc-2c963f66afa6"));

        when(service.add(any(ClientDto.class))).thenReturn(clientIdDto);

        performPostRequest("/api/v1/user-service/client", getClientJson())
            .andExpect(status().isCreated())
            .andExpect(content().contentType(MediaType.APPLICATION_JSON))
            .andExpect(jsonPath("$.clientId").value(clientIdDto.getClientId().toString()));
    }

    @Contract("_, _, _ -> new")
    private @NotNull ResultActions performGetRequest(String url, String paramName, String paramValue)
        throws Exception {
        return mockMvc.perform(get(url).param(paramName, paramValue));
    }

    @Contract("_, _ -> new")
    private @NotNull ResultActions performPostRequest(String url, String content) throws Exception {
        return mockMvc.perform(post(url)
            .contentType(MediaType.APPLICATION_JSON)
            .content(content));
    }

    @Contract(pure = true)
    private @NotNull String getClientJson() {
        return """
                {
                  "clientId": "3fa85f64-5717-4562-b3fc-2c963f66afa6",
                  "firstName": "string",
                  "lastName": "string",
                  "middleName": "string",
                  "series": "stri",
                  "number": "string",
                  "issuedBy": "string",
                  "issueDate": "2024-07-09",
                  "gender": "FEMALE",
                  "birthday": "2024-07-09",
                  "email": "valid.email@example.com",
                  "registrationDate": "2024-07-09T20:13:38.822Z"
                }
            """;
    }
}
