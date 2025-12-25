package ru.astondevs.mycare.controller.integration;

import static org.mockito.ArgumentMatchers.anyString;
import static org.mockito.Mockito.doNothing;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.delete;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.get;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.patch;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.put;
import static org.springframework.test.web.servlet.result.MockMvcResultHandlers.print;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.jsonPath;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.status;

import com.fasterxml.jackson.databind.ObjectMapper;
import jakarta.transaction.Transactional;
import java.util.UUID;

import org.junit.jupiter.api.*;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.autoconfigure.web.reactive.AutoConfigureWebTestClient;
import org.springframework.boot.test.autoconfigure.web.servlet.AutoConfigureMockMvc;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.boot.test.mock.mockito.MockBean;
import org.springframework.context.annotation.Import;
import org.springframework.http.MediaType;
import org.springframework.test.context.ActiveProfiles;
import org.springframework.test.web.servlet.MockMvc;
import org.testcontainers.junit.jupiter.Testcontainers;
import ru.astondevs.mycare.dto.client.request.ChangeProfileRequestDto;
import ru.astondevs.mycare.dto.passport.request.PassportRequestDto;
import ru.astondevs.mycare.dto.passport.request.PassportUpdateRequestDto;
import ru.astondevs.mycare.model.entity.Client;
import ru.astondevs.mycare.model.entity.Passport;
import ru.astondevs.mycare.repository.ClientRepository;
import ru.astondevs.mycare.security.config.SecurityAutoConfiguration;
import ru.astondevs.mycare.service.KeycloakService;
import ru.astondevs.mycare.util.ApiPath;
import ru.astondevs.mycare.utils.ConstUtil;
import ru.astondevs.mycare.utils.auth.WithMockHeaderUser;
import ru.astondevs.mycare.utils.dto.request.ChangeProfileRequestDtoUtil;
import ru.astondevs.mycare.utils.dto.request.PassportRequestDtoUtil;
import ru.astondevs.mycare.utils.dto.request.PassportUpdateRequestDtoUtil;


@Testcontainers
@ActiveProfiles("test")
@SpringBootTest()
@AutoConfigureWebTestClient
@AutoConfigureMockMvc
@Import(SecurityAutoConfiguration.class)
@WithMockHeaderUser
@Disabled
class ClientControllerImplIntegrationTest extends IntegrationTestBase {

    @Autowired
    private MockMvc mockMvc;

    @MockBean
    private KeycloakService keycloakService;

    @Autowired
    private ClientRepository clientRepository;

    @Autowired
    private ObjectMapper objectMapper;


    @Test
    @DisplayName("Получение всех пользователей: успешное выполнение")
    void getAllUsers_shouldReturnListOfUsers() throws Exception {
        mockMvc.perform(get(ConstUtil.GET_CLIENTS_PATH))
            .andExpect(status().isOk())
            .andExpect(jsonPath("$").isArray())
            .andExpect(jsonPath("$[0].id").exists());
    }

    @Test
    @DisplayName("Получение пользователя по ID: успешное выполнение")
    void getUserById_shouldReturnUserInfo() throws Exception {
        mockMvc.perform(get(ConstUtil.CLIENT_BY_ID_PATH, ConstUtil.TEST_CLIENT_ID2))
            .andExpect(status().isOk())
            .andExpect(jsonPath("$.id").value(ConstUtil.TEST_CLIENT_ID2.toString()))
            .andExpect(jsonPath("$.firstName").exists());
    }

    @Test
    @DisplayName("Получение пользователя по ID: ошибка при несуществующем ID")
    void getUserById_withNonExistingId_shouldReturnNotFound() throws Exception {
        mockMvc.perform(get(ConstUtil.CLIENT_BY_ID_PATH, ConstUtil.NON_EXISTING_CLIENT_ID))
            .andDo(print())
            .andExpect(status().isNotFound());
    }

    @Test
    @DisplayName("Удаление пользователя по ID: успешное выполнение")
    @Transactional
    void deleteUserById_shouldReturnNoContent() throws Exception {
        doNothing().when(keycloakService).deleteKeycloakUser(anyString());

        mockMvc.perform(delete(ConstUtil.CLIENT_BY_ID_PATH, ConstUtil.TEST_CLIENT_ID2))
            .andExpect(status().isNoContent());
    }

    @Test
    @DisplayName("Обновление профиля пользователя: успешное выполнение")
    void updateUserProfile_shouldReturnUpdatedUser() throws Exception {
        ChangeProfileRequestDto requestDto = ChangeProfileRequestDtoUtil.getValidDto();
        String requestBody = objectMapper.writeValueAsString(requestDto);

        mockMvc.perform(patch(ConstUtil.CLIENT_BY_ID_PATH, ConstUtil.TEST_CLIENT_ID2)
                .contentType(MediaType.APPLICATION_JSON)
                .content(requestBody))
            .andExpect(status().isOk())
            .andExpect(jsonPath("$.firstName").value(ConstUtil.FIRST_NAME))
            .andExpect(jsonPath("$.lastName").value(ConstUtil.LAST_NAME));
    }

    @Test
    @DisplayName("Обновление профиля пользователя: ошибка при невалидных данных")
    void updateUserProfile_withInvalidData_shouldReturnBadRequest() throws Exception {
        ChangeProfileRequestDto invalidRequest = ChangeProfileRequestDtoUtil.getInvalidDto();
        String requestBody = objectMapper.writeValueAsString(invalidRequest);

        mockMvc.perform(patch(ConstUtil.CLIENT_BY_ID_PATH, ConstUtil.TEST_CLIENT_ID2)
                .contentType(MediaType.APPLICATION_JSON)
                .content(requestBody))
            .andExpect(status().isBadRequest());
    }

    @Test
    @DisplayName("Добавление паспорта пользователю: успешное выполнение")
    @Transactional
    void addPassportToUser_shouldReturnPassportInfo() throws Exception {
        Client client = clientRepository.findById(ConstUtil.TEST_CLIENT_ID2).orElseThrow();
        Passport initialPassport = client.getPassports().get(0);

        PassportRequestDto requestDto = PassportRequestDtoUtil.getValidDto();
        String requestBody = objectMapper.writeValueAsString(requestDto);

        mockMvc.perform(put(String.format(ConstUtil.ADD_PASSPORT_TO_USER_PATH, ConstUtil.TEST_CLIENT_ID2))
                .contentType(MediaType.APPLICATION_JSON)
                .content(requestBody))
            .andExpect(status().isOk())
            .andExpect(jsonPath("$.series").value(requestDto.series()))
            .andExpect(jsonPath("$.number").value(requestDto.number()));

        Client updatedUser = clientRepository.findById(ConstUtil.TEST_CLIENT_ID2).orElseThrow();
        Passport updatedPassport = updatedUser.getPassports().get(0);

        Assertions.assertNotNull(
            updatedPassport, ConstUtil.PASSPORT_SHOULD_EXIST
        );

        Assertions.assertEquals(updatedPassport.getSeries(), ConstUtil.SERIES_PASSPORT,
            ConstUtil.PASSPORT_SERIES_SHOULD_MATCH);
        Assertions.assertEquals(updatedPassport.getNumber(), ConstUtil.NUMBER_PASSPORT,
            ConstUtil.PASSPORT_NUMBER_SHOULD_MATCH);

        if (initialPassport != null) {
            Assertions.assertEquals(updatedPassport.getId(),
                ConstUtil.PASSPORT_ID,
                String.valueOf(initialPassport.getId()));
        }
    }

    @Test
    @DisplayName("Обновление паспортных данных: успешное выполнение")
    void updateIndividualsPassport_shouldReturnUpdatedPassport() throws Exception {
        PassportUpdateRequestDto requestDto = PassportUpdateRequestDtoUtil.getValidDto();
        String requestBody = objectMapper.writeValueAsString(requestDto);

        mockMvc.perform(patch(ConstUtil.PASSPORT_UPDATE_PATH + "/" + ConstUtil.PASSPORT_ID)
                .contentType(MediaType.APPLICATION_JSON)
                .content(requestBody))
            .andExpect(status().isOk())
            .andExpect(jsonPath("$.series").value(ConstUtil.SERIES_PASSPORT))
            .andExpect(jsonPath("$.number").value(ConstUtil.NUMBER_PASSPORT));
    }
	
	@Nested
	@DisplayName("Просмотр подробной информации по прикрепленному физ. лицу")
	class DetailClientByIdTests {
		
		@Test
		@DisplayName("Успешное получение детальной информации (200 OK)")
		@WithMockHeaderUser(roles = "ROLE_INSURANCE_SPECIALIST_IC")
		void getDetailClientById_ShouldReturnOk() throws Exception {
			UUID clientId = ConstUtil.TEST_CLIENT_ID2;
			
			mockMvc.perform(get(ApiPath.CLIENT_SERVICE_BASE + ApiPath.ATTACHED_CLIENTS, clientId)
					.contentType(MediaType.APPLICATION_JSON))
				.andExpect(status().isOk())
				.andExpect(jsonPath("$.clientDto.id").value(clientId.toString()))
				.andExpect(jsonPath("$.clientDto.firstName").value("Иван"))
				.andExpect(jsonPath("$.clientDto.lastName").value("Иванов"));
		}
		
		@Test
		@DisplayName("Клиент не найден (404 Not Found)")
		@WithMockHeaderUser(roles = "ROLE_INSURANCE_SPECIALIST_IC")
		void getDetailClientById_NotFound() throws Exception {
			UUID nonExistentId = UUID.randomUUID();
			
			mockMvc.perform(get(ApiPath.CLIENT_SERVICE_BASE + ApiPath.ATTACHED_CLIENTS, nonExistentId)
					.contentType(MediaType.APPLICATION_JSON))
				.andExpect(status().isNotFound());
		}
	}
}
