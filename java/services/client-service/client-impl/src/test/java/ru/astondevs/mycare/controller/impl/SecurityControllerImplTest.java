package ru.astondevs.mycare.controller.impl;

import static org.hamcrest.Matchers.containsString;
import static org.mockito.ArgumentMatchers.any;
import static org.mockito.Mockito.doNothing;
import static org.mockito.Mockito.never;
import static org.mockito.Mockito.times;
import static org.mockito.Mockito.verify;
import static org.mockito.Mockito.when;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.get;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.post;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.cookie;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.header;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.jsonPath;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.status;
import static ru.astondevs.mycare.util.ConstantsUtil.USERNAME_TAKEN;

import jakarta.ws.rs.NotAuthorizedException;
import org.junit.jupiter.api.Disabled;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Nested;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.autoconfigure.web.servlet.WebMvcTest;
import org.springframework.boot.test.mock.mockito.MockBean;
import org.springframework.context.annotation.Import;
import org.springframework.http.HttpStatus;
import org.springframework.http.MediaType;
import org.springframework.test.context.TestPropertySource;
import org.springframework.test.web.servlet.MockMvc;
import ru.astondevs.mycare.dto.auth.request.AuthorizePhoneRequestDto;
import ru.astondevs.mycare.dto.auth.request.AuthorizeRequestDto;
import ru.astondevs.mycare.dto.auth.request.RegisterClientRequestDto;
import ru.astondevs.mycare.dto.auth.response.AuthorizeResponseDto;
import ru.astondevs.mycare.dto.auth.response.MessageClientResponseDto;
import ru.astondevs.mycare.dto.security.response.RefreshTokenResponseDto;
import ru.astondevs.mycare.controller.integration.config.TestKafkaConfig;
import ru.astondevs.mycare.controller.integration.config.TestJpaConfig;
import ru.astondevs.mycare.security.config.SecurityAutoConfiguration;
import ru.astondevs.mycare.utils.auth.WithMockHeaderUser;
import ru.astondevs.mycare.exception.auth.ClientAlreadyExistsException;
import ru.astondevs.mycare.service.SecurityService;
import ru.astondevs.mycare.starterexceptionhandler.handler.ExceptionHandlerDelegate;
import ru.astondevs.mycare.utils.ConstUtil;
import ru.astondevs.mycare.utils.JsonMapper;
import ru.astondevs.mycare.utils.dto.request.AuthorizePhoneRequestDtoUtil;
import ru.astondevs.mycare.utils.dto.request.AuthorizeRequestDtoUtil;
import ru.astondevs.mycare.utils.dto.request.RegisterClientRequestDtoUtil;
import ru.astondevs.mycare.utils.dto.response.AuthorizeResponseDtoUtil;
import ru.astondevs.mycare.utils.dto.response.MessageClientResponseDtoUtil;
import ru.astondevs.mycare.utils.dto.response.RefreshTokenResponseDtoUtil;

@WebMvcTest(SecurityControllerImpl.class)
@Import({SecurityAutoConfiguration.class, TestKafkaConfig.class, TestJpaConfig.class})
@TestPropertySource(properties = {
        "spring.autoconfigure.exclude=org.springframework.boot.autoconfigure.kafka.KafkaAutoConfiguration",
        "security.cookie.secure=true"
})
@WithMockHeaderUser
@Disabled
class SecurityControllerImplTest {

    @MockBean
    private SecurityService securityService;

    @MockBean
    private ExceptionHandlerDelegate exceptionHandlerDelegate;

    @Autowired
    private MockMvc mockMvc;

    @Nested
    @DisplayName("Регистрация пользователей")
    class RegistrationTests {

        @Test
        @DisplayName("Тест регистрации физ лица")
        void testRegisterIndividualUserReturnSuccess() throws Exception {
            RegisterClientRequestDto requestDto = RegisterClientRequestDtoUtil.getValidDto();
            MessageClientResponseDto responseDto = MessageClientResponseDtoUtil.getValidRegisterDto();

            when(securityService.registerIndividualUser(any()))
                    .thenReturn(responseDto);

            mockMvc.perform(post(ConstUtil.REG_CLIENT_URL)
                            .contentType(MediaType.APPLICATION_JSON)
                            .content(JsonMapper.toJsonString(requestDto))
                    ).andExpect(status().isCreated())
                    .andExpect(jsonPath("$.clientId").value(
                            responseDto.getClientId().toString()))
                    .andExpect(jsonPath("$.message").value(
                            responseDto.getMessage()));
        }

        @Test
        @DisplayName("Негативный тест регистрации физ лица, если такой пользователь уже зарегистрирован")
        void testRegisterIndividual_whenExistsUser_ReturnConflict() throws Exception {
            RegisterClientRequestDto requestDto = RegisterClientRequestDtoUtil.getValidDto();

            when(securityService.registerIndividualUser(any())).thenThrow(
                    new ClientAlreadyExistsException(USERNAME_TAKEN));

            mockMvc.perform(post(ConstUtil.REG_CLIENT_URL)
                    .contentType(MediaType.APPLICATION_JSON)
                    .content(JsonMapper.toJsonString(requestDto))
            ).andExpect(status().isConflict());
        }
    }

    @Nested
    @DisplayName("Авторизация")
    class AuthenticationTests {

        @Test
        @DisplayName("Тест авторизации по почте")
        void testAuthorizeReturnSuccess() throws Exception {
            AuthorizeRequestDto requestDto = AuthorizeRequestDtoUtil.getValidDto();
            AuthorizeResponseDto responseDto = AuthorizeResponseDtoUtil.getCientAuthorizeResponseDto();

            when(securityService.authorizeUser(any())).thenReturn(responseDto);

            mockMvc.perform(post(ConstUtil.AUTH_URL)
                            .contentType(MediaType.APPLICATION_JSON)
                            .header("X-User-TimeZone", "0")
                            .content(JsonMapper.toJsonString(requestDto))
                    ).andExpect(status().isOk())
                    .andExpect(jsonPath("$.clientRole").value(
                            responseDto.getClientRole()))
                    .andExpect(jsonPath("$.jwtToken").value(
                            responseDto.getJwtToken()))
                    .andExpect(cookie().exists("refreshToken"));
        }

        @Test
        @DisplayName("Тест авторизации по номеру телефона")
        void testAuthorizeByPhoneReturnSuccess() throws Exception {
            AuthorizePhoneRequestDto requestDto = AuthorizePhoneRequestDtoUtil.getValidDto();
            AuthorizeResponseDto responseDto = AuthorizeResponseDtoUtil.getCientAuthorizeResponseDto();

            when(securityService.authorizeUserByPhone(any())).thenReturn(responseDto);

            mockMvc.perform(post(ConstUtil.AUTH_PHONE_URL)
                            .contentType(MediaType.APPLICATION_JSON)
                            .header("X-User-TimeZone", "0")
                            .content(JsonMapper.toJsonString(requestDto))
                    ).andExpect(status().isOk())
                    .andExpect(jsonPath("$.clientRole").value(
                            responseDto.getClientRole()))
                    .andExpect(jsonPath("$.jwtToken").value(
                            responseDto.getJwtToken()));
        }

        @Test
        @DisplayName("Тест авторизации по гуглу")
        void testAuthorizeGoogleReturnSuccess() throws Exception {
            AuthorizeResponseDto responseDto = AuthorizeResponseDtoUtil.getCientAuthorizeResponseDto();

            when(securityService.tokenExchange(ConstUtil.CODE)).thenReturn(responseDto);

            mockMvc.perform(get(ConstUtil.AUTH_GOOGLE_PATH)
                            .param("code", ConstUtil.CODE)
                            .contentType(MediaType.APPLICATION_JSON)
                    ).andExpect(status().isOk())
                    .andExpect(jsonPath("$.clientRole").value(
                            responseDto.getClientRole()))
                    .andExpect(jsonPath("$.jwtToken").value(
                            responseDto.getJwtToken()));
        }
    }

    @Nested
    @DisplayName("Работа с паролями")
    class PasswordTests {

        @Test
        @DisplayName("Тест восстановления пароля")
        void testRestorePasswordReturnSuccess() throws Exception {
            MessageClientResponseDto validDto = MessageClientResponseDtoUtil.getValidRestoreDto();

            when(securityService.restorePassword(ConstUtil.EMAIL)).thenReturn(validDto);

            mockMvc.perform(post(ConstUtil.RESTORE_PASSWORD_URL)
                            .param("email", ConstUtil.EMAIL)
                            .contentType(MediaType.APPLICATION_JSON)
                    ).andExpect(status().isOk())
                    .andExpect(jsonPath("$.message").value(
                            validDto.getMessage()))
                    .andExpect(jsonPath("$.clientId").value(
                            validDto.getClientId().toString()));
        }
    }

    @Nested
    @DisplayName("Работа с токенами")
    class TokenTests {

        @Test
        @DisplayName("Тест успешного обновления токена через refresh")
        void refreshTokenReturnsNewAccessTokenAndCookie() throws Exception {
            String refreshToken = "valid-refresh-token";
            RefreshTokenResponseDto responseDto = RefreshTokenResponseDtoUtil.getValidDto();

            when(securityService.refreshToken(refreshToken)).thenReturn(responseDto);

            mockMvc.perform(post(ConstUtil.CLIENT_SERVICE_URL + ConstUtil.REFRESH_TOKEN_URL)
                            .cookie(new jakarta.servlet.http.Cookie("refreshToken", refreshToken))
                            .header("X-User-TimeZone", "0")
                            .contentType(MediaType.APPLICATION_JSON))
                    .andExpect(status().isOk())
                    .andExpect(jsonPath("$.accessToken").value(responseDto.getAccessToken()))
                    .andExpect(jsonPath("$.refreshToken").doesNotExist())
                    .andExpect(header().string("Set-Cookie",
                            org.hamcrest.Matchers.containsString("refreshToken=")))
                    .andExpect(
                            header().string("Set-Cookie",
                                    org.hamcrest.Matchers.containsString("Max-Age=300")));
        }

        @Test
        @DisplayName("Тест обновления токена с невалидным refresh токеном — UNAUTHORIZED и очистка куки")
        void returnsUnauthorizedAndClearsCookie() throws Exception {
            String invalidToken = "expired-or-invalid-token";

            when(securityService.refreshToken(invalidToken))
                    .thenThrow(new NotAuthorizedException(HttpStatus.UNAUTHORIZED,
                            "Refresh токен истёк или сессия недействительна"));

            mockMvc.perform(post(ConstUtil.CLIENT_SERVICE_URL + ConstUtil.REFRESH_TOKEN_URL)
                            .cookie(new jakarta.servlet.http.Cookie("refreshToken", invalidToken))
                            .header("X-User-TimeZone", "0")
                            .contentType(MediaType.APPLICATION_JSON))
                    .andExpect(status().isUnauthorized())
                    .andExpect(
                            header().string("Set-Cookie",
                                    org.hamcrest.Matchers.containsString("Max-Age=0")))
                    .andExpect(header().string("Set-Cookie",
                            org.hamcrest.Matchers.containsString("refreshToken=")));
        }

        @Test
        @DisplayName("Успешный logout — валидный refresh токен")
        void logoutClearsCookieAndCallsService() throws Exception {
            String validToken = "valid-refresh-token";

            doNothing().when(securityService).logout(validToken);

            mockMvc.perform(post(ConstUtil.CLIENT_SERVICE_URL + ConstUtil.LOGOUT_URL)
                            .cookie(new jakarta.servlet.http.Cookie("refreshToken", validToken))
                    )
                    .andExpect(status().isNoContent())
                    .andExpect(header().string("Set-Cookie", containsString("refreshToken=")))
                    .andExpect(header().string("Set-Cookie", containsString("Max-Age=0")));

            verify(securityService, times(1)).logout(validToken);
        }

        @Test
        @DisplayName("Logout без refresh токена — просто очищает куку")
        void logoutWithoutRefreshToken() throws Exception {

            mockMvc.perform(post(ConstUtil.CLIENT_SERVICE_URL + ConstUtil.LOGOUT_URL))
                    .andExpect(status().isNoContent())
                    .andExpect(header().string("Set-Cookie", containsString("refreshToken=")))
                    .andExpect(header().string("Set-Cookie", containsString("Max-Age=0")));

            verify(securityService, never()).logout(any());
        }
    }
}
