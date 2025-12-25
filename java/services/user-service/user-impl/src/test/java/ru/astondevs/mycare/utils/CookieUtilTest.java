package ru.astondevs.mycare.utils;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertTrue;

import jakarta.servlet.http.HttpServletResponse;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import org.mockito.ArgumentCaptor;
import org.mockito.Mockito;
import org.springframework.http.HttpHeaders;
import ru.astondevs.mycare.util.CookieUtil;

class CookieUtilTest {

    @Test
    @DisplayName("Проверяем корректность работы 'обнуления' куки")
    void AddsExpiredCookie() {
        HttpServletResponse response = Mockito.mock(HttpServletResponse.class);
        boolean secure = false;
        CookieUtil.clearRefreshTokenCookie(response, secure);

        ArgumentCaptor<String> headerCaptor = ArgumentCaptor.forClass(String.class);
        ArgumentCaptor<String> valueCaptor = ArgumentCaptor.forClass(String.class);

        Mockito.verify(response).addHeader(headerCaptor.capture(), valueCaptor.capture());

        assertEquals(HttpHeaders.SET_COOKIE, headerCaptor.getValue());
        assertTrue(valueCaptor.getValue().contains("refreshToken="));
        assertTrue(valueCaptor.getValue().contains("Max-Age=0"));
    }
}
