//package ru.astondevs.mycare.controller.integration;
//
//import com.fasterxml.jackson.databind.ObjectMapper;
//import com.fasterxml.jackson.databind.SerializationFeature;
//import com.fasterxml.jackson.datatype.jsr310.JavaTimeModule;
//import org.junit.jupiter.api.DisplayName;
//import org.junit.jupiter.api.Test;
//import org.springframework.beans.factory.annotation.Autowired;
//import org.springframework.boot.autoconfigure.EnableAutoConfiguration;
//import org.springframework.boot.autoconfigure.kafka.KafkaAutoConfiguration;
//import org.springframework.boot.test.autoconfigure.web.reactive.AutoConfigureWebTestClient;
//import org.springframework.boot.test.autoconfigure.web.servlet.AutoConfigureMockMvc;
//import org.springframework.boot.test.context.SpringBootTest;
//import org.springframework.boot.test.mock.mockito.MockBean;
//import org.springframework.context.annotation.Import;
//import org.springframework.http.MediaType;
//import org.springframework.kafka.config.ConcurrentKafkaListenerContainerFactory;
//import org.springframework.kafka.core.ConsumerFactory;
//import org.springframework.kafka.core.KafkaTemplate;
//import org.springframework.test.context.ActiveProfiles;
//import org.springframework.test.web.servlet.MockMvc;
//import org.testcontainers.junit.jupiter.Testcontainers;
//
//import ru.astondevs.mycare.controller.integration.config.TestKafkaConfig;
//import ru.astondevs.mycare.dto.auth.request.RegisterIndividualUserRequestDto;
//import ru.astondevs.mycare.kafka.KafkaMessageConsumer;
//import ru.astondevs.mycare.service.KeycloakService;
//import ru.astondevs.mycare.service.SecurityService;
//import ru.astondevs.mycare.utils.ConstUtil;
//import ru.astondevs.mycare.utils.dto.request.RegisterIndividualUserRequestDtoUtil;
//
//import static org.mockito.ArgumentMatchers.any;
//import static org.mockito.ArgumentMatchers.anyString;
//import static org.mockito.Mockito.when;
//import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.*;
//import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.*;
//
//@Testcontainers
//@ActiveProfiles("test")
//@SpringBootTest()
//@Import(TestKafkaConfig.class)
//@EnableAutoConfiguration(exclude = KafkaAutoConfiguration.class)
//@AutoConfigureWebTestClient
//@AutoConfigureMockMvc
//class SecurityControllerIntegrationTest extends IntegrationTestBase {
//
//    @MockBean
//    private KeycloakService keycloakService;
//
//    @Autowired
//    private MockMvc mockMvc;
//
//    @MockBean
//    private SecurityService securityService;
//
//    @MockBean
//    private KafkaMessageConsumer kafkaMessageConsumer;
//
//    @MockBean
//    private ConsumerFactory<String, String> consumerFactory;
//
//    @MockBean
//    private ConcurrentKafkaListenerContainerFactory<String, String> containerFactory;
//
//    @MockBean
//    private KafkaTemplate<String, Object> kafkaTemplate;
//
//    @Test
//    @DisplayName("Регистрация индивидуального пользователя: успешное выполнение")
//    void registerIndividualUser_shouldReturnCreated() throws Exception {
//        when(keycloakService.isUserExists(anyString())).thenReturn(false);
//        when(keycloakService.createKeycloakUser(any())).thenReturn(
//            ConstUtil.TEST_USER_ID);
//
//        ObjectMapper objectMapper = new ObjectMapper();
//        objectMapper.registerModule(new JavaTimeModule());
//        objectMapper.disable(SerializationFeature.WRITE_DATES_AS_TIMESTAMPS);
//
//        RegisterIndividualUserRequestDto requestDto = RegisterIndividualUserRequestDtoUtil.getValidDto();
//        String requestBody = objectMapper.writeValueAsString(requestDto);
//
//        mockMvc.perform(post(ConstUtil.REG_USER_PATH)
//                .contentType(MediaType.APPLICATION_JSON)
//                .content(requestBody))
//            .andExpect(status().isCreated());
//    }
//
//    @Test
//    @DisplayName("Регистрация индивидуального пользователя: ошибка при невалидных данных")
//    void registerIndividualUser_withInvalidData_shouldReturnBadRequest() throws Exception {
//        RegisterIndividualUserRequestDto invalidRequest = RegisterIndividualUserRequestDtoUtil.getInvalidDto();
//
//        String requestBody = new ObjectMapper().writeValueAsString(invalidRequest);
//
//        mockMvc.perform(post(ConstUtil.REG_USER_PATH)
//                .contentType(MediaType.APPLICATION_JSON)
//                .content(requestBody))
//            .andExpect(status().isBadRequest());
//    }
//
//    @Test
//    @DisplayName("Восстановление пароля: успешное выполнение")
//    void restorePassword_shouldReturnOk() throws Exception {
//        mockMvc.perform(post(ConstUtil.AUTH_PATH)
//                .param("email", ConstUtil.TEST_EMAIL))
//            .andExpect(status().isOk());
//    }
//
//    @Test
//    @DisplayName("Блокировка пользователя по email: успешное выполнение")
//    void blockUserByEmail_shouldReturnNoContent() throws Exception {
//        mockMvc.perform(patch(ConstUtil.USER_BLOCK_PATH)
//                .param("email", ConstUtil.TEST_EMAIL))
//            .andExpect(status().isNoContent());
//    }
//}
