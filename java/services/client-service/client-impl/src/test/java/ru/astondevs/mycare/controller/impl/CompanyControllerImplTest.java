package ru.astondevs.mycare.controller.impl;

import static org.mockito.ArgumentMatchers.any;
import static org.mockito.ArgumentMatchers.eq;
import static org.mockito.Mockito.when;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.get;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.patch;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.put;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.content;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.header;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.jsonPath;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.status;
import static ru.astondevs.mycare.utils.ConstUtil.ADDRESS_PATH;
import static ru.astondevs.mycare.utils.ConstUtil.BASE_URL;
import static ru.astondevs.mycare.utils.ConstUtil.CLIENT_SERVICE_URL;
import static ru.astondevs.mycare.utils.ConstUtil.COMPANY_PATH;
import static ru.astondevs.mycare.utils.ConstUtil.INVALID_UUID;
import static ru.astondevs.mycare.utils.ConstUtil.VIEW_DETAILED_INFORMATION;
import static ru.astondevs.mycare.utils.dto.request.UpdateAddressForCompanyDtoUtil.getInvalidUpdateAddressResponseDto;
import static ru.astondevs.mycare.utils.dto.request.UpdateAddressForCompanyDtoUtil.getUpdateAddressDto;
import static ru.astondevs.mycare.utils.dto.request.UpdateAddressForCompanyDtoUtil.getUpdateAddressResponseDto;
import static ru.astondevs.mycare.utils.dto.request.UpdateCompanyRequestDtoUtil.getUpdateCompanyRequestDto;
import static ru.astondevs.mycare.utils.dto.response.CompanyResponseInfoDtoUtil.getCompanyResponseInfoDto;

import com.fasterxml.jackson.databind.ObjectMapper;
import java.util.UUID;
import org.junit.jupiter.api.Disabled;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Nested;
import org.junit.jupiter.api.Test;
import org.mockito.Mockito;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.autoconfigure.web.servlet.WebMvcTest;
import org.springframework.boot.test.mock.mockito.MockBean;
import org.springframework.context.annotation.Import;
import org.springframework.http.HttpHeaders;
import org.springframework.http.HttpStatus;
import org.springframework.http.MediaType;
import org.springframework.test.context.TestPropertySource;
import org.springframework.test.web.servlet.MockMvc;
import org.springframework.web.server.ResponseStatusException;
import ru.astondevs.mycare.dto.address.request.UpdateAddressForCompanyRequestDto;
import ru.astondevs.mycare.dto.address.response.UpdateAddressForCompanyResponseDto;
import ru.astondevs.mycare.dto.company.UpdateCompanyRequestDto;
import ru.astondevs.mycare.dto.company.response.CompanyResponseInfoDto;
import ru.astondevs.mycare.exception.ClientNotFoundException;
import ru.astondevs.mycare.controller.integration.config.TestKafkaConfig;
import ru.astondevs.mycare.controller.integration.config.TestJpaConfig;
import ru.astondevs.mycare.security.config.SecurityAutoConfiguration;
import ru.astondevs.mycare.service.CompanyService;
import ru.astondevs.mycare.starterexceptionhandler.handler.ExceptionHandlerDelegate;
import ru.astondevs.mycare.utils.ConstUtil;
import ru.astondevs.mycare.utils.auth.WithMockHeaderUser;
import ru.astondevs.mycare.utils.dto.response.CompanyResponseInfoDtoUtil;


@WebMvcTest(CompanyControllerImpl.class)
@Import({SecurityAutoConfiguration.class, TestKafkaConfig.class, TestJpaConfig.class})
@TestPropertySource(properties = {
        "spring.autoconfigure.exclude=org.springframework.boot.autoconfigure.kafka.KafkaAutoConfiguration"
})
@WithMockHeaderUser
@Disabled
class CompanyControllerImplTest {

    @Autowired
    private MockMvc mockMvc;

    @MockBean
    private CompanyService companyService;

    @MockBean
    private ExceptionHandlerDelegate exceptionHandlerDelegate;

    @Autowired
    private ObjectMapper objectMapper;

    @Nested
    @DisplayName("Обновление адреса компании")
    class UpdateAddressTests {

        @Test
        @DisplayName("Должен успешно обновлять адрес компании")
        void shouldUpdateCompanyAddress() throws Exception {
            UUID userId = UUID.randomUUID();
            UpdateAddressForCompanyRequestDto requestDto = getUpdateAddressDto();
            UpdateAddressForCompanyResponseDto responseDto = getUpdateAddressResponseDto();

            Mockito.when(companyService.updateAddress(eq(userId),
                            any(UpdateAddressForCompanyRequestDto.class)))
                    .thenReturn(responseDto);

            mockMvc.perform(put(CLIENT_SERVICE_URL + ADDRESS_PATH, userId)
                            .contentType(MediaType.APPLICATION_JSON)
                            .content(objectMapper.writeValueAsString(requestDto)))
                    .andExpect(status().isOk())
                    .andExpect(content().json(objectMapper.writeValueAsString(responseDto)))
                    .andExpect(
                            header().string(HttpHeaders.CONTENT_TYPE, MediaType.APPLICATION_JSON_VALUE));
        }

        @Test
        @DisplayName("Должен возвращать 404 если компания не найдена")
        void shouldReturnNotFoundWhenCompanyDoesNotExist() throws Exception {
            UUID userId = UUID.randomUUID();
            UpdateAddressForCompanyRequestDto requestDto = getUpdateAddressDto();

            when(companyService.updateAddress(eq(userId),
                    any(UpdateAddressForCompanyRequestDto.class)))
                    .thenThrow(new ClientNotFoundException(ConstUtil.CLIENT_ID_NOT_FOUND));

            mockMvc.perform(put(CLIENT_SERVICE_URL + ADDRESS_PATH, userId)
                            .contentType(MediaType.APPLICATION_JSON)
                            .content(objectMapper.writeValueAsString(requestDto)))
                    .andExpect(status().isNotFound());
        }

        @Test
        @DisplayName("Должен возвращать 400 при невалидном UUID")
        void shouldReturnBadRequestForInvalidUuid() throws Exception {
            UpdateAddressForCompanyRequestDto requestDto = getUpdateAddressDto();

            mockMvc.perform(put(CLIENT_SERVICE_URL + ADDRESS_PATH, INVALID_UUID)
                            .contentType(MediaType.APPLICATION_JSON)
                            .content(objectMapper.writeValueAsString(requestDto)))
                    .andExpect(status().isBadRequest());
        }

        @Test
        @DisplayName("Должен возвращать 400 при невалидных данных запроса")
        void shouldReturnBadRequestForInvalidRequestData() throws Exception {
            UUID userId = UUID.randomUUID();
            UpdateAddressForCompanyRequestDto invalidRequest = getInvalidUpdateAddressResponseDto();

            mockMvc.perform(put(CLIENT_SERVICE_URL + ADDRESS_PATH, userId)
                            .contentType(MediaType.APPLICATION_JSON)
                            .content(objectMapper.writeValueAsString(invalidRequest)))
                    .andExpect(status().isBadRequest());
        }
    }

    @Nested
    @DisplayName("Обновление данных компании")
    class UpdateCompanyTests {

        @Test
        @DisplayName("Должен успешно обновлять данные компании")
        void shouldUpdateCompanyData() throws Exception {
            UUID userId = UUID.randomUUID();
            UpdateCompanyRequestDto requestDto = getUpdateCompanyRequestDto();

            mockMvc.perform(patch(CLIENT_SERVICE_URL + "/{userId}", userId)
                            .contentType(MediaType.APPLICATION_JSON)
                            .content(objectMapper.writeValueAsString(requestDto)))
                    .andExpect(status().isNoContent());

            Mockito.verify(companyService)
                    .updateCompany(eq(userId), any(UpdateCompanyRequestDto.class));
        }

        @Test
        @DisplayName("Должен возвращать 404 если компания не найдена")
        void shouldReturnNotFoundWhenCompanyDoesNotExist() throws Exception {
            UUID userId = UUID.randomUUID();
            UpdateCompanyRequestDto requestDto = getUpdateCompanyRequestDto();

            Mockito.doThrow(new ResponseStatusException(HttpStatus.NOT_FOUND))
                    .when(companyService).updateCompany(eq(userId), any(UpdateCompanyRequestDto.class));

            mockMvc.perform(patch(BASE_URL + "{userId}", userId)
                            .contentType(MediaType.APPLICATION_JSON)
                            .content(objectMapper.writeValueAsString(requestDto)))
                    .andExpect(status().isNotFound());
        }

        @Test
        @DisplayName("Должен возвращать 400 при невалидном UUID")
        void shouldReturnBadRequestForInvalidUuid() throws Exception {
            UpdateCompanyRequestDto requestDto = getUpdateCompanyRequestDto();

            mockMvc.perform(patch(CLIENT_SERVICE_URL + "/{userId}", INVALID_UUID)
                            .contentType(MediaType.APPLICATION_JSON)
                            .content(objectMapper.writeValueAsString(requestDto)))
                    .andExpect(status().isBadRequest());
        }
    }

    @Nested
    @DisplayName("Получение данных компании")
    class GetCompanyTests {

        @Test
        @DisplayName("Должен возвращать данные компании по ID")
        void shouldReturnCompanyById() throws Exception {
            CompanyResponseInfoDto responseDto = getCompanyResponseInfoDto();
            UUID companyId = responseDto.id();

            when(companyService.getCompanyById(companyId)).thenReturn(responseDto);

            mockMvc.perform(get(CLIENT_SERVICE_URL + COMPANY_PATH, companyId))
                    .andExpect(status().isOk())
                    .andExpect(jsonPath("$.id").value(companyId.toString()))
                    .andExpect(jsonPath("$.fullName").value(ConstUtil.COMPANY_NAME))
                    .andExpect(jsonPath("$.shortName").value(ConstUtil.COMPANY_SHORT_NAME));
        }

        @Test
        @DisplayName("Должен возвращать 404 если компания не найдена")
        void shouldReturnNotFoundWhenCompanyDoesNotExist() throws Exception {
            UUID companyId = UUID.randomUUID();

            when(companyService.getCompanyById(companyId))
                    .thenThrow(new ResponseStatusException(HttpStatus.NOT_FOUND));

            mockMvc.perform(get(BASE_URL + COMPANY_PATH, companyId))
                    .andExpect(status().isNotFound());
        }

        @Test
        @DisplayName("Должен возвращать 400 при невалидном UUID")
        void shouldReturnBadRequestForInvalidUuid() throws Exception {
            mockMvc.perform(get(CLIENT_SERVICE_URL + COMPANY_PATH, INVALID_UUID))
                    .andExpect(status().isBadRequest());
        }
    }

    @Nested
    @DisplayName("viewDetailedInformationAboutAttachedCompanyById." +
            "Получение детальной информации о прикрепленном ЮЛ по id.")
    class DetailedCompanyInfoTests {
        UUID companyId = UUID.randomUUID();
        UUID invalidCompanyId = UUID.randomUUID();

        @Test
        @DisplayName("Должен возвращать данные о компании и статус ОК")
        void shouldReturnDetailedCompanyInfo() throws Exception {

            when(companyService.getDetailedInformationAboutAttachedCompanyById(companyId))
                    .thenReturn(CompanyResponseInfoDtoUtil.getDetailedCompanyInfoResponseDto());

            mockMvc.perform(get(VIEW_DETAILED_INFORMATION, companyId))
                    .andExpect(status().isOk())
                    .andExpect(content().contentType(MediaType.APPLICATION_JSON))
                    .andExpect(jsonPath("fullName").value(ConstUtil.COMPANY_NAME))
                    .andExpect(jsonPath("shortName").value(ConstUtil.COMPANY_SHORT_NAME))
                    .andExpect(jsonPath("inn").value(ConstUtil.INN));
        }

        @Test
        @DisplayName("Должен возвращать 404 если компания не найдена по id")
        void shouldReturnNotFoundWhenDetailedCompanyDoesNotExist() throws Exception {

            when(companyService.getDetailedInformationAboutAttachedCompanyById(companyId))
                    .thenThrow(new ResponseStatusException(HttpStatus.NOT_FOUND));

            mockMvc.perform(get(VIEW_DETAILED_INFORMATION, companyId))
                    .andExpect(status().isNotFound());
        }

        @Test
        @DisplayName("Должен возвращать 400 при невалидном UUID")
        void shouldReturnBadRequestForInvalidUuid() throws Exception {

            when(companyService.getDetailedInformationAboutAttachedCompanyById(invalidCompanyId))
                    .thenThrow(new ResponseStatusException(HttpStatus.BAD_REQUEST));

            mockMvc.perform(get(VIEW_DETAILED_INFORMATION, invalidCompanyId))
                    .andExpect(status().isBadRequest());

        }
    }
}
