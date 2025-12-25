package ru.astondevs.mycare.controller.impl;

import static org.hamcrest.Matchers.hasSize;
import static org.mockito.ArgumentMatchers.any;
import static org.mockito.ArgumentMatchers.eq;
import static org.mockito.Mockito.doThrow;
import static org.mockito.Mockito.verify;
import static org.mockito.Mockito.when;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.delete;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.get;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.patch;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.put;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.jsonPath;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.status;

import com.fasterxml.jackson.databind.ObjectMapper;
import java.util.List;
import java.util.UUID;

import org.junit.jupiter.api.Disabled;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Nested;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.autoconfigure.web.servlet.WebMvcTest;
import org.springframework.boot.test.mock.mockito.MockBean;
import org.springframework.context.annotation.Import;
import org.springframework.http.MediaType;
import org.springframework.test.context.TestPropertySource;
import org.springframework.test.web.servlet.MockMvc;
import ru.astondevs.mycare.dto.address.request.UpdateAddressesForClientRequestDto;
import ru.astondevs.mycare.dto.address.response.UpdateAddressesForClientResponseDto;
import ru.astondevs.mycare.dto.client.request.ChangeProfileRequestDto;
import ru.astondevs.mycare.dto.client.response.BaseClientDto;
import ru.astondevs.mycare.dto.passport.request.PassportRequestDto;
import ru.astondevs.mycare.dto.passport.request.PassportUpdateRequestDto;
import ru.astondevs.mycare.dto.passport.response.PassportResponseDto;
import ru.astondevs.mycare.exception.ClientNotFoundException;
import ru.astondevs.mycare.model.enums.ClientType;
import ru.astondevs.mycare.service.ClientService;
import ru.astondevs.mycare.starterexceptionhandler.handler.ExceptionHandlerDelegate;
import ru.astondevs.mycare.util.ConstantsUtil;
import ru.astondevs.mycare.utils.ConstUtil;
import ru.astondevs.mycare.utils.JsonMapper;
import ru.astondevs.mycare.utils.PassportTestUtil;
import ru.astondevs.mycare.utils.dto.BaseClientDtoUtil;
import ru.astondevs.mycare.utils.dto.request.ChangeProfileRequestDtoUtil;
import ru.astondevs.mycare.utils.dto.request.PassportRequestDtoUtil;
import ru.astondevs.mycare.utils.dto.request.UpdateAddressesForClientRequestDtoUtil;
import ru.astondevs.mycare.controller.integration.config.TestKafkaConfig;
import ru.astondevs.mycare.controller.integration.config.TestJpaConfig;
import ru.astondevs.mycare.security.config.SecurityAutoConfiguration;
import ru.astondevs.mycare.utils.auth.WithMockHeaderUser;
import ru.astondevs.mycare.utils.dto.response.PassportResponseDtoUtil;
import ru.astondevs.mycare.utils.dto.response.UpdateAddressesForClientResponseDtoUtil;

@WebMvcTest(ClientControllerImpl.class)
@Import({SecurityAutoConfiguration.class, TestKafkaConfig.class, TestJpaConfig.class})
@TestPropertySource(properties = {
        "spring.autoconfigure.exclude=org.springframework.boot.autoconfigure.kafka.KafkaAutoConfiguration"
})
@WithMockHeaderUser
@Disabled
class ClientControllerImplTest {

    @MockBean
    private ClientService clientService;

    @MockBean
    private ExceptionHandlerDelegate exceptionHandlerDelegate;

    @Autowired
    private MockMvc mockMvc;

    @Autowired
    private ObjectMapper objectMapper;

    @Test
    void detachIndividualsByInsuranceSpecialistIc() {
    }

    @Nested
    @DisplayName("Работа с клиентами")
    class UserOperationsTests {

        @Test
        @DisplayName("Тест получения всех клиентов")
        void testGetAllUsersReturnSuccess() throws Exception {
            List<BaseClientDto> clients = List.of(BaseClientDtoUtil.getClientDto(),
                    BaseClientDtoUtil.getClientDto());

            when(clientService.getAllClients()).thenReturn(clients);

            mockMvc.perform(get(ConstUtil.GET_CLIENTS_PATH)
                    ).andExpect(status().isOk())
                    .andExpect(jsonPath("$", hasSize(2)))
                    .andExpect(jsonPath("$[0].id").exists())
                    .andExpect(jsonPath("$[1].id").exists());
        }

        @Test
        @DisplayName("Тест получения клиента по Id")
        void testGetIndividualUserReturnSuccess() throws Exception {
            UUID clientId = ConstUtil.TEST_CLIENT_ID;
            BaseClientDto client = BaseClientDtoUtil.getClientDto();

            when(clientService.getById(clientId)).thenReturn(client);

            mockMvc.perform(get(ConstUtil.GET_CLIENTS_PATH + "/" + clientId)
                    ).andExpect(status().isOk())
                    .andExpect(jsonPath("$.id").value(clientId.toString()))
                    .andExpect(jsonPath("$.clientType").value(ClientType.INDIVIDUAL.toString()));
        }

        @Test
        @DisplayName("Тест изменения профиля по Id")
        void testChangeProfileUserReturnSuccess() throws Exception {
            UUID clientId = ConstUtil.TEST_CLIENT_ID;
            ChangeProfileRequestDto request = ChangeProfileRequestDtoUtil.getValidDto();
            BaseClientDto expectedResponse = BaseClientDtoUtil.getClientDto();

            when(clientService.updateClientProfile(clientId, request))
                    .thenReturn(expectedResponse);

            mockMvc.perform(patch(ConstUtil.GET_CLIENTS_PATH + "/" + clientId)
                            .contentType(MediaType.APPLICATION_JSON)
                            .content(objectMapper.writeValueAsString(request)))
                    .andExpect(status().isOk())
                    .andExpect(jsonPath("$.id").value(expectedResponse.getId().toString()))
                    .andExpect(jsonPath("$.clientType").value(ClientType.INDIVIDUAL.toString()));
        }
    }

    @Nested
    @DisplayName("Удаление пользователей")
    class UserDeletionTests {

        @Test
        @DisplayName("Успешное удаление пользователя")
        void shouldDeleteUserSuccessfully() throws Exception {
            UUID clientId = UUID.randomUUID();

            mockMvc.perform(delete(ConstUtil.CLIENT_BY_ID_PATH, clientId))
                    .andExpect(status().isNoContent());

            verify(clientService).deleteClient(clientId);
        }

        @Test
        @DisplayName("Должен возвращать 404 при удалении несуществующего пользователя")
        void shouldReturnNotFoundWhenDeletingNonExistingUser() throws Exception {
            UUID clientId = UUID.randomUUID();

            doThrow(new ClientNotFoundException(ConstantsUtil.CLIENT_NOT_FOUND))
                    .when(clientService).deleteClient(clientId);

            mockMvc.perform(delete(ConstUtil.CLIENT_BY_ID_PATH, clientId))
                    .andExpect(status().isNotFound());
        }
    }

    @Nested
    @DisplayName("Работа с паспортными данными")
    class PassportOperationsTests {

        @Test
        @DisplayName("Успешное обновление паспортных данных")
        void updateIndividualsPassportSuccess() throws Exception {
            UUID clientId = UUID.randomUUID();
            PassportUpdateRequestDto requestDto = PassportTestUtil.createValidPassportUpdateRequest(
                    clientId);
            PassportResponseDto expectedPassport = PassportTestUtil.createExpectedPassport();

            when(clientService.updateClientPassport(any(PassportUpdateRequestDto.class),
                    eq(ConstUtil.PASSPORT_ID))).thenReturn(expectedPassport);

            mockMvc.perform(patch(ConstUtil.PASSPORT_UPDATE_PATH + "/" + ConstUtil.PASSPORT_ID)
                            .contentType(MediaType.APPLICATION_JSON)
                            .content(objectMapper.writeValueAsString(requestDto)))
                    .andExpect(status().isOk())
                    .andExpect(jsonPath("$.series").value(expectedPassport.series()))
                    .andExpect(jsonPath("$.number").value(expectedPassport.number()))
                    .andExpect(jsonPath("$.issueDate").exists())
                    .andExpect(jsonPath("$.department").value(expectedPassport.department()));
        }

        @Test
        @DisplayName("Ошибка 400 при невалидных данных паспорта")
        void updateIndividualsPassportInvalidDataReturnsBadRequest() throws Exception {
            UUID clientId = UUID.randomUUID();
            PassportUpdateRequestDto invalidRequest = new PassportUpdateRequestDto(clientId,
                    new PassportRequestDto(null, null, null, null, null));

            mockMvc.perform(patch(ConstUtil.PASSPORT_UPDATE_PATH + "/" + ConstUtil.PASSPORT_ID)
                            .contentType(MediaType.APPLICATION_JSON)
                            .content(objectMapper.writeValueAsString(invalidRequest)))
                    .andExpect(status().isBadRequest());
        }

        @Test
        @DisplayName("Тест добавления паспорта профиля по Id")
        void testAddPassportToUserReturnSuccess() throws Exception {
            UUID clientId = UUID.randomUUID();
            PassportRequestDto request = PassportRequestDtoUtil.getValidDto();
            PassportResponseDto expectedResponse = PassportResponseDtoUtil.getValidDto();

            when(clientService.addPassportToClient(clientId, request)).thenReturn(expectedResponse);

            mockMvc.perform(put(String.format(ConstUtil.ADD_PASSPORT_TO_USER_PATH, clientId))
                            .contentType(MediaType.APPLICATION_JSON)
                            .content(JsonMapper.toJsonString(request))
                    ).andExpect(status().isOk())
                    .andExpect(jsonPath("$.department").value(expectedResponse.department()))
                    .andExpect(jsonPath("$.series").value(expectedResponse.series()));
        }
    }

    @Nested
    @DisplayName("Работа с адресами")
    class AddressOperationsTests {

        @Test
        @DisplayName("Тест добавления адрессов профилю по Id")
        void testAddAddressesToIndividualReturnSuccess() throws Exception {
            UUID clientId = UUID.randomUUID();
            UpdateAddressesForClientRequestDto request = UpdateAddressesForClientRequestDtoUtil.getValidDto();
            UpdateAddressesForClientResponseDto expectedResponse
                    = UpdateAddressesForClientResponseDtoUtil.getValidDto();
            
            when(clientService.addAddressToIndividual(clientId, request)).thenReturn(
                    expectedResponse);

            mockMvc.perform(put(String.format(ConstUtil.ADD_ADDRESSES_TO_CLIENT_PATH, clientId))
                            .contentType(MediaType.APPLICATION_JSON)
                            .content(JsonMapper.toJsonString(request))
                    ).andExpect(status().isOk())
                    .andExpect(jsonPath("$.message").value(expectedResponse.message()))
                    .andExpect(
                            jsonPath("$.postAddressId").value(expectedResponse.postAddressId().toString()));
        }

        @Test
        @DisplayName("Должен возвращать 400 при невалидных данных адреса")
        void shouldReturnBadRequestForInvalidAddressData() throws Exception {
            UUID clientId = UUID.randomUUID();
            UpdateAddressesForClientRequestDto invalidRequest = new UpdateAddressesForClientRequestDto(
                    null, null);

            mockMvc.perform(put(ConstUtil.ADDRESSES_PATH, clientId)
                            .contentType(MediaType.APPLICATION_JSON)
                            .content(objectMapper.writeValueAsString(invalidRequest)))
                    .andExpect(status().isBadRequest());
        }
    }
}
