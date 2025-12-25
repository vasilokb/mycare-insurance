//package ru.astondevs.mycare.controller.integration;
//
//import com.fasterxml.jackson.databind.ObjectMapper;
//import jakarta.transaction.Transactional;
//import org.junit.jupiter.api.Assertions;
//import org.junit.jupiter.api.DisplayName;
//import org.junit.jupiter.api.Test;
//import org.springframework.beans.factory.annotation.Autowired;
//import org.springframework.boot.test.autoconfigure.web.reactive.AutoConfigureWebTestClient;
//import org.springframework.boot.test.autoconfigure.web.servlet.AutoConfigureMockMvc;
//import org.springframework.boot.test.context.SpringBootTest;
//import org.springframework.boot.test.mock.mockito.MockBean;
//import org.springframework.http.MediaType;
//import org.springframework.test.context.ActiveProfiles;
//import org.springframework.test.web.servlet.MockMvc;
//import org.testcontainers.junit.jupiter.Testcontainers;
//
//import static org.mockito.ArgumentMatchers.anyString;
//import static org.mockito.Mockito.doNothing;
//import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.delete;
//import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.get;
//import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.patch;
//import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.put;
//import static org.springframework.test.web.servlet.result.MockMvcResultHandlers.print;
//import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.jsonPath;
//import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.status;
//
//import ru.astondevs.mycare.dto.user.request.ChangeProfileRequestDto;
//import ru.astondevs.mycare.dto.passport.request.PassportRequestDto;
//import ru.astondevs.mycare.dto.passport.request.PassportUpdateRequestDto;
//import ru.astondevs.mycare.model.entity.Passport;
//import ru.astondevs.mycare.model.entity.User;
//import ru.astondevs.mycare.repository.UserRepository;
//import ru.astondevs.mycare.service.KeycloakService;
//import ru.astondevs.mycare.utils.ConstUtil;
//import ru.astondevs.mycare.utils.dto.request.ChangeProfileRequestDtoUtil;
//import ru.astondevs.mycare.utils.dto.request.PassportRequestDtoUtil;
//import ru.astondevs.mycare.utils.dto.request.PassportUpdateRequestDtoUtil;
//
//@Testcontainers
//@ActiveProfiles("test")
//@SpringBootTest()
//@AutoConfigureWebTestClient
//@AutoConfigureMockMvc
//class UserControllerIntegrationTest extends IntegrationTestBase {
//
//    @Autowired
//    private MockMvc mockMvc;
//
//    @Autowired
//    private UserRepository userRepository;
//
//    @MockBean
//    private KeycloakService keycloakService;
//
//    @Autowired
//    private ObjectMapper objectMapper;
//
//    @Test
//    @DisplayName("Получение всех пользователей: успешное выполнение")
//    void getAllUsers_shouldReturnListOfUsers() throws Exception {
//        mockMvc.perform(get(ConstUtil.BASE_URL_USERS))
//            .andExpect(status().isOk())
//            .andExpect(jsonPath("$").isArray())
//            .andExpect(jsonPath("$[0].id").exists());
//    }
//
//    @Test
//    @DisplayName("Получение пользователя по ID: успешное выполнение")
//    void getUserById_shouldReturnUserInfo() throws Exception {
//        mockMvc.perform(get(ConstUtil.URL_USER_BY_ID, ConstUtil.TEST_USER_ID2))
//            .andExpect(status().isOk())
//            .andExpect(jsonPath("$.id").value(ConstUtil.TEST_USER_ID2.toString()))
//            .andExpect(jsonPath("$.firstName").exists());
//    }
//
//    @Test
//    @DisplayName("Получение пользователя по ID: ошибка при несуществующем ID")
//    void getUserById_withNonExistingId_shouldReturnNotFound() throws Exception {
//        mockMvc.perform(get(ConstUtil.URL_USER_BY_ID, ConstUtil.NON_EXISTING_USER_ID))
//            .andDo(print())
//            .andExpect(status().isNotFound());
//    }
//
//    @Test
//    @DisplayName("Удаление пользователя по ID: успешное выполнение")
//    @Transactional
//    void deleteUserById_shouldReturnNoContent() throws Exception {
//        doNothing().when(keycloakService).deleteKeycloakUser(anyString());
//
//        mockMvc.perform(delete(ConstUtil.URL_USER_BY_ID, ConstUtil.TEST_USER_ID2))
//            .andExpect(status().isNoContent());
//    }
//
//    @Test
//    @DisplayName("Обновление профиля пользователя: успешное выполнение")
//    void updateUserProfile_shouldReturnUpdatedUser() throws Exception {
//        ChangeProfileRequestDto requestDto = ChangeProfileRequestDtoUtil.getValidDto();
//        String requestBody = objectMapper.writeValueAsString(requestDto);
//
//        mockMvc.perform(patch(ConstUtil.URL_USER_BY_ID, ConstUtil.TEST_USER_ID2)
//                .contentType(MediaType.APPLICATION_JSON)
//                .content(requestBody))
//            .andExpect(status().isOk())
//            .andExpect(jsonPath("$.firstName").value(ConstUtil.FIRST_NAME))
//            .andExpect(jsonPath("$.lastName").value(ConstUtil.LAST_NAME));
//    }
//
//    @Test
//    @DisplayName("Обновление профиля пользователя: ошибка при невалидных данных")
//    void updateUserProfile_withInvalidData_shouldReturnBadRequest() throws Exception {
//        ChangeProfileRequestDto invalidRequest = ChangeProfileRequestDtoUtil.getInvalidDto();
//        String requestBody = objectMapper.writeValueAsString(invalidRequest);
//
//        mockMvc.perform(patch(ConstUtil.URL_USER_BY_ID, ConstUtil.TEST_USER_ID2)
//                .contentType(MediaType.APPLICATION_JSON)
//                .content(requestBody))
//            .andExpect(status().isBadRequest());
//    }
//
//    @Test
//    @DisplayName("Добавление паспорта пользователю: успешное выполнение")
//    @Transactional
//    void addPassportToUser_shouldReturnPassportInfo() throws Exception {
//        User user = userRepository.findById(ConstUtil.TEST_USER_ID2).orElseThrow();
//        Passport initialPassport = user.getPassport();
//
//        PassportRequestDto requestDto = PassportRequestDtoUtil.getValidDto();
//        String requestBody = objectMapper.writeValueAsString(requestDto);
//
//        mockMvc.perform(put(ConstUtil.URL_ADD_PASSPORT, ConstUtil.TEST_USER_ID2)
//                .contentType(MediaType.APPLICATION_JSON)
//                .content(requestBody))
//            .andExpect(status().isOk())
//            .andExpect(jsonPath("$.series").value(requestDto.series()))
//            .andExpect(jsonPath("$.number").value(requestDto.number()));
//
//        User updatedUser = userRepository.findById(ConstUtil.TEST_USER_ID2).orElseThrow();
//        Passport updatedPassport = updatedUser.getPassport();
//
//        Assertions.assertNotNull(
//            updatedPassport, ConstUtil.PASSPORT_SHOULD_EXIST
//        );
//
//        Assertions.assertEquals(updatedPassport.getSeries(), ConstUtil.PASSPORT_SERIES,
//            ConstUtil.PASSPORT_SERIES_SHOULD_MATCH);
//        Assertions.assertEquals(updatedPassport.getNumber(), ConstUtil.PASSPORT_NUMBER,
//            ConstUtil.PASSPORT_NUMBER_SHOULD_MATCH);
//
//        if (initialPassport != null) {
//            Assertions.assertEquals(updatedPassport.getId(),
//                ConstUtil.PASSPORT_ID1,
//                String.valueOf(initialPassport.getId()));
//        }
//    }
//
//    @Test
//    @DisplayName("Обновление паспортных данных: успешное выполнение")
//    void updateIndividualsPassport_shouldReturnUpdatedPassport() throws Exception {
//        PassportUpdateRequestDto requestDto = PassportUpdateRequestDtoUtil.getValidDto();
//        String requestBody = objectMapper.writeValueAsString(requestDto);
//
//        mockMvc.perform(patch(ConstUtil.URL_UPDATE_PASSPORT)
//                .contentType(MediaType.APPLICATION_JSON)
//                .content(requestBody))
//            .andExpect(status().isOk())
//            .andExpect(jsonPath("$.series").value(ConstUtil.PASSPORT_SERIES))
//            .andExpect(jsonPath("$.number").value(ConstUtil.PASSPORT_NUMBER));
//    }
//}
