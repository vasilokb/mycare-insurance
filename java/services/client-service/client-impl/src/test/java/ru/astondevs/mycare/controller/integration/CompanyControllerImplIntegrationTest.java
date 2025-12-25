package ru.astondevs.mycare.controller.integration;

import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.get;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.patch;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.put;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.jsonPath;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.status;
import static ru.astondevs.mycare.utils.dto.request.UpdateAddressForCompanyDtoUtil.getInvalidUpdateAddressResponseDto;
import static ru.astondevs.mycare.utils.dto.request.UpdateAddressForCompanyDtoUtil.getUpdateAddressDto;
import static ru.astondevs.mycare.utils.dto.request.UpdateCompanyRequestDtoUtil.getUpdateCompanyRequestDto;

import com.fasterxml.jackson.databind.ObjectMapper;
import org.junit.jupiter.api.Disabled;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.autoconfigure.EnableAutoConfiguration;
import org.springframework.boot.autoconfigure.kafka.KafkaAutoConfiguration;
import org.springframework.boot.test.autoconfigure.web.reactive.AutoConfigureWebTestClient;
import org.springframework.boot.test.autoconfigure.web.servlet.AutoConfigureMockMvc;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.boot.test.mock.mockito.MockBean;
import org.springframework.context.annotation.Import;
import org.springframework.http.MediaType;
import org.springframework.kafka.config.ConcurrentKafkaListenerContainerFactory;
import org.springframework.kafka.core.ConsumerFactory;
import org.springframework.kafka.core.KafkaTemplate;
import org.springframework.test.context.ActiveProfiles;
import org.springframework.test.web.servlet.MockMvc;
import org.testcontainers.junit.jupiter.Testcontainers;
import ru.astondevs.mycare.controller.integration.config.TestKafkaConfig;
import ru.astondevs.mycare.dto.address.request.UpdateAddressForCompanyRequestDto;
import ru.astondevs.mycare.dto.company.UpdateCompanyRequestDto;
import ru.astondevs.mycare.kafka.KafkaMessageConsumer;
import ru.astondevs.mycare.security.config.SecurityAutoConfiguration;
import ru.astondevs.mycare.utils.ConstUtil;
import ru.astondevs.mycare.utils.auth.WithMockHeaderUser;

@Testcontainers
@ActiveProfiles("test")
@SpringBootTest()
@EnableAutoConfiguration(exclude = KafkaAutoConfiguration.class)
@AutoConfigureWebTestClient
@AutoConfigureMockMvc
@Import({SecurityAutoConfiguration.class, TestKafkaConfig.class})
@WithMockHeaderUser
@Disabled
class CompanyControllerImplIntegrationTest extends IntegrationTestBase {

    @Autowired
    private MockMvc mockMvc;

    @MockBean
    private KafkaMessageConsumer kafkaMessageConsumer;

    @MockBean
    private ConsumerFactory<String, String> consumerFactory;

    @MockBean
    private ConcurrentKafkaListenerContainerFactory<String, String> containerFactory;

    @MockBean
    private KafkaTemplate<String, Object> kafkaTemplate;

    @Test
    @DisplayName("Обновление адреса компании: успешное выполнение")
    void updateAddressForCompany_shouldReturnOk() throws Exception {
        UpdateAddressForCompanyRequestDto requestDto = getUpdateAddressDto();
        String requestBody = new ObjectMapper().writeValueAsString(requestDto);

        mockMvc.perform(put(ConstUtil.CLIENT_SERVICE_URL + "/{companyId}",
                ConstUtil.TEST_COMPANY_ID1 + "/address")
                .contentType(MediaType.APPLICATION_JSON)
                .content(requestBody))
            .andExpect(status().isOk())
            .andExpect(jsonPath("$.id").value(ConstUtil.TEST_ADDRESS_ID.toString()));
    }

    @Test
    @DisplayName("Обновление адреса компании: ошибка при невалидных данных")
    void updateAddressForCompany_withInvalidData_shouldReturnBadRequest() throws Exception {
        UpdateAddressForCompanyRequestDto invalidRequest = getInvalidUpdateAddressResponseDto();
        String requestBody = new ObjectMapper().writeValueAsString(invalidRequest);

        mockMvc.perform(
                patch(ConstUtil.CLIENT_SERVICE_URL + "/{companyId}", ConstUtil.TEST_CLIENT_ID)
                    .contentType(MediaType.APPLICATION_JSON)
                    .content(requestBody))
            .andExpect(status().isBadRequest());
    }

    @Test
    @DisplayName("Обновление данных компании: успешное выполнение")
    void updateCompany_shouldReturnNoContent() throws Exception {
        UpdateCompanyRequestDto requestDto = getUpdateCompanyRequestDto();
        String requestBody = new ObjectMapper().writeValueAsString(requestDto);

        mockMvc.perform(
                patch(ConstUtil.CLIENT_SERVICE_URL + "/{companyId}", ConstUtil.TEST_COMPANY_ID1)
                    .contentType(MediaType.APPLICATION_JSON)
                    .content(requestBody))
            .andExpect(status().isNoContent());
    }

    @Test
    @DisplayName("Получение информации о компании: успешное выполнение")
    void getCompanyById_shouldReturnCompanyInfo() throws Exception {
        mockMvc.perform(
                get(ConstUtil.CLIENT_SERVICE_URL + "/{companyId}", ConstUtil.TEST_COMPANY_ID1))
            .andExpect(status().isOk());
    }

    @Test
    @DisplayName("Получение информации о компании: ошибка при несуществующем ID")
    void getCompanyById_withNonExistingId_shouldReturnNotFound() throws Exception {
        mockMvc.perform(
                get(ConstUtil.CLIENT_SERVICE_URL + "/{companyId}", ConstUtil.NON_EXISTING_COMPANY_ID))
            .andExpect(status().isNotFound());
    }
}
