package ru.astondevs.mycare.service;


import static org.mockito.ArgumentMatchers.any;

import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.Mockito;
import org.mockito.junit.jupiter.MockitoExtension;
import ru.astondevs.mycare.config.KeycloakConfig;
import ru.astondevs.mycare.service.impl.KeycloakServiceIml;



@ExtendWith(MockitoExtension.class)
public class KeycloakServiceImplTest {

    @Mock
    private KeycloakConfig keycloakConfig;

    @InjectMocks
    private KeycloakServiceIml keycloakService;


    @Test
    @DisplayName("тест проверяет, что метод verifyPassword возвращает false, "
                 + "если переданы неверные учетные данные")
    public void shouldReturnFalseForInvalidCredentials() {
        Mockito.when(keycloakConfig.authorize(any(), any())).thenReturn(null);

        boolean result = keycloakService.verifyPassword("invalidUser",
            "invalidPassword");

        Assertions.assertFalse(result);
    }
}
