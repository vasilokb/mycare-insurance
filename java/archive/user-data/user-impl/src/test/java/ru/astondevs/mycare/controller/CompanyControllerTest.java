package ru.astondevs.mycare.controller;

import static org.mockito.Mockito.when;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.get;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.post;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.content;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.jsonPath;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.status;

import java.time.LocalDateTime;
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
import ru.astondevs.mycare.dto.company.CompanyDto;
import ru.astondevs.mycare.dto.company.CompanyGetDto;
import ru.astondevs.mycare.dto.company.CompanyUpdateDto;
import ru.astondevs.mycare.service.impl.CompanyService;

/**
 * Модульные тесты для {@linkplain CompanyController}
 *
 * @author Filipp Stavcev
 */
@WebMvcTest(CompanyController.class)
public class CompanyControllerTest {

    @Autowired
    private MockMvc mockMvc;

    @MockBean
    private CompanyService companyService;

    @Test
    public void testGetCompanyByCompanyId() throws Exception {
        UUID companyId = UUID.randomUUID();
        CompanyGetDto companyGetDto = new CompanyGetDto();
        companyGetDto.setCompanyId(companyId);

        when(companyService.getCompanyByCompanyId(companyId)).thenReturn(companyGetDto);

        performGetRequest("/api/v1/user-service/companies/" + companyId)
            .andExpect(status().isOk())
            .andExpect(content().contentType(MediaType.APPLICATION_JSON))
            .andExpect(jsonPath("$.companyId").value(companyGetDto.getCompanyId().toString()));
    }

    @Test
    public void testAddCompany() throws Exception {
        CompanyDto companyDto = new CompanyDto();
        companyDto.setEmail("valid.email@example.com");

        performPostRequest("/api/v1/user-service/companies/company", getCompanyJson())
            .andExpect(status().isCreated());
    }

    @Test
    public void testAdd() throws Exception {
        UUID companyId = UUID.randomUUID();
        CompanyUpdateDto companyUpdateDto = new CompanyUpdateDto(
            "fullName",
            "shortName",
            "123456789012",
            "123456789012345",
            "123456789",
            "bank",
            "12345678901234567890",
            LocalDateTime.now(),
            true
        );

        performPostRequest("/api/v1/user-service/company/" + companyId,
            getCompanyUpdateJson(companyUpdateDto)).andExpect(status().isOk());
    }

    @Contract("_ -> new")
    private @NotNull ResultActions performGetRequest(String url) throws Exception {
        return mockMvc.perform(get(url));
    }

    @Contract("_, _ -> new")
    private @NotNull ResultActions performPostRequest(String url, String content) throws Exception {
        return mockMvc.perform(post(url)
            .contentType(MediaType.APPLICATION_JSON)
            .content(content));
    }

    @Contract(pure = true)
    private @NotNull String getCompanyJson() {
        return """
                {
                  "companyId": "3fa85f64-5717-4562-b3fc-2c963f66afa6",
                  "fullName": "string",
                  "shortName": "string",
                  "inn": "stringstring",
                  "ogrn": "string",
                  "kpp": "string",
                  "bank": "string",
                  "paymentAccount": "string",
                  "email": "valid.email@example.com",
                  "registrationDate": "2024-07-09T20:21:34.522Z",
                  "personForContact": {
                    "firstName": "string",
                    "lastName": "string",
                    "middleName": "string",
                    "position": "string",
                    "series": "stringstri",
                    "number": "stringstri",
                    "issuedBy": "string",
                    "issueDate": "2024-07-09",
                    "validUntil": "2024-07-09",
                    "birthday": "2024-07-09",
                    "registrationDate": "2024-07-09T20:21:34.522Z",
                    "blocked": true,
                    "signingAllowed": true
                  },
                  "authority": {
                    "type": "PROXY",
                    "startDate": "2024-07-09",
                    "expirationDate": "2024-07-09",
                    "number": "string"
                  },
                  "address": {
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
                  },
                  "phone": {
                    "type": "MOBILE",
                    "phone": "string"
                  },
                  "isFeedbackAllowed": true
                }
            """;
    }

    private String getCompanyUpdateJson(@NotNull CompanyUpdateDto companyUpdateDto) {
        return String.format("""
                {
                  "fullName": "%s",
                  "shortName": "%s",
                  "inn": "%s",
                  "ogrn": "%s",
                  "kpp": "%s",
                  "bank": "%s",
                  "paymentAccount": "%s",
                  "registrationDate": "%s",
                  "isFeedbackAllowed": %b
                }
            """,
            companyUpdateDto.fullName(),
            companyUpdateDto.shortName(),
            companyUpdateDto.inn(),
            companyUpdateDto.ogrn(),
            companyUpdateDto.kpp(),
            companyUpdateDto.bank(),
            companyUpdateDto.paymentAccount(),
            companyUpdateDto.registrationDate().toString(),
            companyUpdateDto.isFeedbackAllowed()
        );
    }
}
