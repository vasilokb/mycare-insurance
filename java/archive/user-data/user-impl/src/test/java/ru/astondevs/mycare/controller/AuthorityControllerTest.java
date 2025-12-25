package ru.astondevs.mycare.controller;

import static org.mockito.Mockito.any;
import static org.mockito.Mockito.eq;
import static org.mockito.Mockito.times;
import static org.mockito.Mockito.verify;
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
import ru.astondevs.mycare.dto.authority.AuthorityUpdateDto;
import ru.astondevs.mycare.service.AuthorityService;

/**
 * Модульные тесты для {@linkplain AuthorityController}
 *
 * @author Filipp Stavcev
 */
@WebMvcTest(AuthorityController.class)
public class AuthorityControllerTest {

    @Autowired
    private MockMvc mockMvc;

    @MockBean
    private AuthorityService authorityService;

    private UUID companyId;
    private String authorityUpdateDtoJson;

    @BeforeEach
    public void setup() {
        companyId = generateUUID();
        authorityUpdateDtoJson = generateAuthorityUpdateJson();
    }

    @Test
    public void testUpdateAuthority() throws Exception {
        performPut("/api/v1/user-service/authority/{companyId}", companyId, authorityUpdateDtoJson)
            .andExpect(status().isOk());

        verify(authorityService, times(1)).updateAuthority(eq(companyId),
            any(AuthorityUpdateDto.class));
    }

    @Contract(" -> new")
    private @NotNull UUID generateUUID() {
        return UUID.randomUUID();
    }

    @Contract(pure = true)
    private @NotNull String generateAuthorityUpdateJson() {
        return """
                {
                  "type": "PROXY",
                  "number": "string",
                  "startDate": "2024-07-09",
                  "expirationDate": "2024-07-09"
                }
            """;
    }

    @Contract("_, _ -> new")
    private @NotNull ResultActions performPut(String urlTemplate, Object... uriVars) throws Exception {
        return mockMvc.perform(put(urlTemplate, uriVars)
            .contentType(MediaType.APPLICATION_JSON)
            .content((String) uriVars[uriVars.length - 1]));
    }
}
