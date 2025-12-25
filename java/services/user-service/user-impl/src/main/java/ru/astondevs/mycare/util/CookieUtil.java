package ru.astondevs.mycare.util;

import jakarta.servlet.http.HttpServletResponse;
import lombok.experimental.UtilityClass;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.http.HttpHeaders;
import org.springframework.http.ResponseCookie;

@UtilityClass
public class CookieUtil {
    @Value("${security.cookie.secure}")
    private boolean secureCookie;

    public static void clearRefreshTokenCookie(HttpServletResponse response, boolean secure) {
        ResponseCookie cleared = ResponseCookie.from("refreshToken", "")
            .httpOnly(true)
            .secure(secureCookie)
            .path("/")
            .maxAge(0)
            .sameSite("None")
            .build();

        response.addHeader(HttpHeaders.SET_COOKIE, cleared.toString());
    }
}
