package ru.astondevs.mycare.controller;

import static org.mockito.Mockito.any;
import static org.mockito.Mockito.eq;
import static org.mockito.Mockito.times;
import static org.mockito.Mockito.verify;
import static org.mockito.Mockito.when;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.post;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.put;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.status;

import java.util.UUID;
import org.jetbrains.annotations.Contract;
import org.jetbrains.annotations.NotNull;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.autoconfigure.web.servlet.WebMvcTest;
import org.springframework.boot.test.mock.mockito.MockBean;
import org.springframework.http.MediaType;
import org.springframework.test.web.servlet.MockMvc;
import org.springframework.test.web.servlet.ResultActions;
import ru.astondevs.mycare.dto.address.AddressAddDto;
import ru.astondevs.mycare.dto.address.AddressUpdateDto;
import ru.astondevs.mycare.dto.client.ClientAddressCreateDto;
import ru.astondevs.mycare.dto.id.ClientAddressIdDto;
import ru.astondevs.mycare.service.impl.AddressService;
import ru.astondevs.mycare.dto.address.AddressToCreateDto;

/**
 * Модульные тесты для {@linkplain AddressController}
 *
 * @author Filipp Stavcev
 */
@WebMvcTest(AddressController.class)
public class AddressControllerTest {

    @Autowired
    private MockMvc mockMvc;

    @MockBean
    private AddressService addressService;

    private UUID individualId;
    private UUID addressId;
    private UUID companyId;
    private String addressToCreateDtoJson;
    private String addressUpdateDtoJson;
    private String addressAddDtoJson;
    private String clientAddressCreateDtoJson;

    @BeforeEach
    public void setUp() {
        individualId = UUID.randomUUID();
        addressId = UUID.randomUUID();
        companyId = UUID.randomUUID();
        addressToCreateDtoJson = generateAddressJson();
        addressUpdateDtoJson = generateAddressJson();
        addressAddDtoJson = generateAddressJson();
        clientAddressCreateDtoJson = generateClientAddressJson();
    }

    @Test
    public void testAddAddressForIndividual() throws Exception {
        performPost("/api/v1/user-service/individuals/{individualId}/addresses",
            individualId, addressToCreateDtoJson)
            .andExpect(status().isCreated());

        verify(addressService, times(1)).addAddressForIndividual(
            eq(individualId), any(AddressToCreateDto.class));
    }

    @Test
    public void testUpdateAddress() throws Exception {
        performPut("/api/v1/user-service/individuals/{individualId}/addresses/{addressId}",
            individualId, addressId, addressUpdateDtoJson)
            .andExpect(status().isNoContent());

        verify(addressService, times(1)).updateAddress(
            eq(individualId), eq(addressId), any(AddressUpdateDto.class));
    }

    @Test
    public void testAddAddressForCompany() throws Exception {
        performPost("/api/v1/user-service/address/{companyId}", companyId, addressAddDtoJson)
            .andExpect(status().isOk());

        verify(addressService, times(1)).create(eq(companyId),
            any(AddressAddDto.class));
    }

    @Test
    public void testAddAddressForClient() throws Exception {
        ClientAddressIdDto clientAddressIdDto = new ClientAddressIdDto(UUID.randomUUID());

        when(addressService.createAddressForClient(any(ClientAddressCreateDto.class)))
            .thenReturn(clientAddressIdDto);

        performPost("/api/v1/user-service/client/address", clientAddressCreateDtoJson)
            .andExpect(status().isCreated());

        verify(addressService, times(1)).createAddressForClient(
            any(ClientAddressCreateDto.class));
    }

    @Contract(pure = true)
    private static @NotNull String generateAddressJson() {
        return """
                {
                  "type": "LEGAL",
                  "country": "string",
                  "region": "string",
                  "district": "string",
                  "city": "string",
                  "street": "string",
                  "houseNumber": "string",
                  "buildNumber": "string",
                  "apartNumber": "string",
                  "office": "string"
                }
                """;
    }

    private static String generateClientAddressJson() {
        return """
                {
                  "clientId": "%s",
                  "type": "LEGAL",
                  "country": "string",
                  "region": "string",
                  "district": "string",
                  "city": "string",
                  "street": "string",
                  "houseNumber": "string",
                  "buildNumber": "string",
                  "apartNumber": "string"
                }
                """.formatted("3fa85f64-5717-4562-b3fc-2c963f66afa6");
    }

    @Contract("_, _ -> new")
    private @NotNull ResultActions performPost(String urlTemplate, Object... uriVars) throws Exception {
        return mockMvc.perform(post(urlTemplate, uriVars)
            .contentType(MediaType.APPLICATION_JSON)
            .content((String) uriVars[uriVars.length - 1]));
    }

    @Contract("_, _ -> new")
    private @NotNull ResultActions performPut(String urlTemplate, Object... uriVars) throws Exception {
        return mockMvc.perform(put(urlTemplate, uriVars)
            .contentType(MediaType.APPLICATION_JSON)
            .content((String) uriVars[uriVars.length - 1]));
    }
}
