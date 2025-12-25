package ru.astondevs.mycare.controller.containers;

import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.get;

import java.util.UUID;
import lombok.RequiredArgsConstructor;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.autoconfigure.web.servlet.AutoConfigureMockMvc;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.http.MediaType;
import org.springframework.test.web.servlet.result.MockMvcResultMatchers;
import org.testcontainers.junit.jupiter.Testcontainers;
import ru.astondevs.mycare.controller.AddressController;

/**
 * Тест-контейнер для {@link AddressController}
 *
 * @author Filipp Stavcev
 */
@Testcontainers
@SpringBootTest
@AutoConfigureMockMvc
@RequiredArgsConstructor(onConstructor_ = @Autowired)
class AddressControllerContainerTest  extends AbstractContainerTest {

    @Test
    void testGetAddress() throws Exception {
        UUID individualId = UUID.randomUUID();

        mockMvc.perform(get("/api/v1/user-service/individual/address/{individualId}", individualId)
                .contentType(MediaType.APPLICATION_JSON))
            .andExpect(MockMvcResultMatchers.status().isOk());
    }
}
