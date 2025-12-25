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
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.put;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.cookie;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.header;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.jsonPath;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.status;
import static ru.astondevs.mycare.util.ConstantsUtil.USER_NOT_FOUND;
import static ru.astondevs.mycare.utils.ConstUtil.CHANGE_PASSWORD_URL;
import static ru.astondevs.mycare.utils.ConstUtil.CODE;
import static ru.astondevs.mycare.utils.ConstUtil.LOGOUT_URL;
import static ru.astondevs.mycare.utils.ConstUtil.REFRESH_TOKEN_URL;
import static ru.astondevs.mycare.utils.ConstUtil.REGISTER_EMPLOYEE_URL;
import static ru.astondevs.mycare.utils.ConstUtil.REG_COMPANY_URL;
import static ru.astondevs.mycare.utils.ConstUtil.REG_INDIVIDUAL_URL;
import static ru.astondevs.mycare.utils.ConstUtil.USERNAME_TAKEN;
import static ru.astondevs.mycare.utils.ConstUtil.USER_SERVICE_URL;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Nested;
import org.junit.jupiter.api.Test;
import org.junit.runner.RunWith;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.autoconfigure.web.servlet.WebMvcTest;
import org.springframework.boot.test.mock.mockito.MockBean;
import org.springframework.http.MediaType;
import org.springframework.test.context.ActiveProfiles;
import org.springframework.test.context.junit4.SpringRunner;
import org.springframework.test.web.servlet.MockMvc;
import org.springframework.test.web.servlet.MvcResult;
import ru.astondevs.mycare.controller.SecurityController;
import ru.astondevs.mycare.dto.auth.request.AuthorizePhoneRequestDto;
import ru.astondevs.mycare.dto.auth.request.AuthorizeRequestDto;
import ru.astondevs.mycare.dto.auth.request.RegisterCompanyUserRequestDto;
import ru.astondevs.mycare.dto.auth.request.RegisterEmployeeRequestDto;
import ru.astondevs.mycare.dto.auth.request.RegisterIndividualUserRequestDto;
import ru.astondevs.mycare.dto.auth.response.AuthorizeResponseDto;
import ru.astondevs.mycare.dto.auth.response.MessageUserResponseDto;
import ru.astondevs.mycare.dto.security.request.ChangePasswordRequestDto;
import ru.astondevs.mycare.dto.security.response.ChangePasswordResponseDto;
import ru.astondevs.mycare.dto.security.response.RefreshTokenResponseDto;
import ru.astondevs.mycare.exception.KeycloakUserCreationException;
import ru.astondevs.mycare.exception.RefreshTokenExpiredException;
import ru.astondevs.mycare.exception.UserNotFoundException;
import ru.astondevs.mycare.service.SecurityService;
import ru.astondevs.mycare.starterexceptionhandler.handler.ExceptionHandlerDelegate;
import ru.astondevs.mycare.utils.ConstUtil;
import ru.astondevs.mycare.utils.dto.JsonMapper;
import ru.astondevs.mycare.utils.dto.request.AuthorizePhoneRequestDtoUtil;
import ru.astondevs.mycare.utils.dto.request.AuthorizeRequestDtoUtil;
import ru.astondevs.mycare.utils.dto.request.ChangePasswordRequestDtoUtil;
import ru.astondevs.mycare.utils.dto.request.RegisterCompanyUserRequestDtoUtil;
import ru.astondevs.mycare.utils.dto.request.RegisterEmployeeRequestDtoUtil;
import ru.astondevs.mycare.utils.dto.request.RegisterIndividualUserRequestDtoUtil;
import ru.astondevs.mycare.utils.dto.response.AuthorizeResponseDtoUtil;
import ru.astondevs.mycare.utils.dto.response.MessageUserResponseDtoUtil;
import ru.astondevs.mycare.utils.dto.response.RefreshTokenResponseDtoUtil;


@RunWith(SpringRunner.class)
@WebMvcTest(SecurityController.class)
@ActiveProfiles("test")
class SecurityControllerTest {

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
            RegisterIndividualUserRequestDto requestDto = RegisterIndividualUserRequestDtoUtil.getValidDto();
            MessageUserResponseDto responseDto = MessageUserResponseDtoUtil.getValidRegisterDto();

            when(securityService.registerIndividualUser(any()))
                .thenReturn(responseDto);

            mockMvc.perform(post(REG_INDIVIDUAL_URL)
                    .contentType(MediaType.APPLICATION_JSON)
                    .content(JsonMapper.toJsonString(requestDto))
                ).andExpect(status().isCreated())
                .andExpect(jsonPath("$.userId").value(
                    responseDto.getUserId().toString()))
                .andExpect(jsonPath("$.message").value(
                    responseDto.getMessage()));
        }

        @Test
        @DisplayName("Негативный тест регистрации физ лица, если такой пользователь уже зарегистрирован")
        void testRegisterIndividual_whenExistsUser_ReturnConflict() throws Exception {
            RegisterIndividualUserRequestDto requestDto = RegisterIndividualUserRequestDtoUtil.getValidDto();

            when(securityService.registerIndividualUser(any())).thenThrow(
                new KeycloakUserCreationException(USERNAME_TAKEN));

            mockMvc.perform(post(REG_INDIVIDUAL_URL)
                .contentType(MediaType.APPLICATION_JSON)
                .content(JsonMapper.toJsonString(requestDto))
            ).andExpect(status().is5xxServerError());
        }

        @Test
        @DisplayName("Тест регистрации юр лица")
        void testRegisterCompanyReturnSuccess() throws Exception {
            RegisterCompanyUserRequestDto requestDto = RegisterCompanyUserRequestDtoUtil.getValidDto();
            MessageUserResponseDto responseDto = MessageUserResponseDtoUtil.getValidRegisterDto();

            when(securityService.registerCompanyUser(any())).thenReturn(responseDto);

            mockMvc.perform(post(REG_COMPANY_URL)
                    .contentType(MediaType.APPLICATION_JSON)
                    .content(JsonMapper.toJsonString(requestDto))
                ).andExpect(status().isCreated())
                .andExpect(jsonPath("$.userId").value(
                    responseDto.getUserId().toString()))
                .andExpect(jsonPath("$.message").value(
                    responseDto.getMessage()));
        }

        @Test
        @DisplayName("Негативный тест регистрации юр лица, если такой пользователь уже зарегистрирован")
        void testRegisterCompany_whenUserExists_ReturnConflict() throws Exception {
            RegisterCompanyUserRequestDto requestDto = RegisterCompanyUserRequestDtoUtil.getValidDto();

            when(securityService.registerCompanyUser(any())).thenThrow(
                new KeycloakUserCreationException(
                    USERNAME_TAKEN));

            MvcResult result = mockMvc.perform(post(REG_COMPANY_URL)
                    .contentType(MediaType.APPLICATION_JSON)
                    .content(JsonMapper.toJsonString(requestDto))
                ).andExpect(status().is5xxServerError())
                .andReturn();
        }

        @Test
        @DisplayName("Попытка создать сотрудника с неподходящей ролью")
        void registerEmployeeUserTypeNotAllowed() throws Exception {
            RegisterEmployeeRequestDto dto = RegisterEmployeeRequestDtoUtil.getNotValidEmployeeRequest();

            mockMvc.perform(post(USER_SERVICE_URL + REGISTER_EMPLOYEE_URL)
                    .contentType(MediaType.APPLICATION_JSON)
                    .content(JsonMapper.toJsonString(dto)))
                .andExpect(status().isBadRequest());
        }
    }

    @Nested
    @DisplayName("Авторизация")
    class AuthenticationTests {

        @Test
        @DisplayName("Тест авторизации по почте")
        void testAuthorizeReturnSuccess() throws Exception {
            AuthorizeRequestDto requestDto = AuthorizeRequestDtoUtil.getValidDto();
            AuthorizeResponseDto responseDto = AuthorizeResponseDtoUtil.getIndividualAuthorizeResponseDto();

            when(securityService.authorizeUser(any())).thenReturn(responseDto);

            mockMvc.perform(post(ConstUtil.AUTH_URL)
                    .contentType(MediaType.APPLICATION_JSON)
                    .header("X-User-TimeZone", "0")
                    .content(JsonMapper.toJsonString(requestDto))
                ).andExpect(status().isOk())
                .andExpect(jsonPath("$.userRole").value(
                    responseDto.getUserRole()))
                .andExpect(jsonPath("$.jwtToken").value(
                    responseDto.getJwtToken()))
                .andExpect(cookie().exists("refreshToken"));
        }

        @Test
        @DisplayName("Тест авторизации по номеру телефона")
        void testAuthorizeByPhoneReturnSuccess() throws Exception {
            AuthorizePhoneRequestDto requestDto = AuthorizePhoneRequestDtoUtil.getValidDto();
            AuthorizeResponseDto responseDto = AuthorizeResponseDtoUtil.getIndividualAuthorizeResponseDto();

            when(securityService.authorizeUserByPhone(any())).thenReturn(responseDto);

            mockMvc.perform(post(ConstUtil.AUTH_PHONE_URL)
                    .contentType(MediaType.APPLICATION_JSON)
                    .header("X-User-TimeZone", "0")
                    .content(JsonMapper.toJsonString(requestDto))
                ).andExpect(status().isOk())
                .andExpect(jsonPath("$.userRole").value(
                    responseDto.getUserRole()))
                .andExpect(jsonPath("$.jwtToken").value(
                    responseDto.getJwtToken()));
        }

        @Test
        @DisplayName("Тест авторизации по гуглу")
        void testAuthorizeGoogleReturnSuccess() throws Exception {
            AuthorizeResponseDto responseDto = AuthorizeResponseDtoUtil.getIndividualAuthorizeResponseDto();

            when(securityService.tokenExchange(CODE)).thenReturn(responseDto);

            mockMvc.perform(get(ConstUtil.AUTH_GOOGLE_PATH)
                    .param("code", CODE)
                    .contentType(MediaType.APPLICATION_JSON)
                ).andExpect(status().isOk())
                .andExpect(jsonPath("$.userRole").value(
                    responseDto.getUserRole()))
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
            MessageUserResponseDto validDto = MessageUserResponseDtoUtil.getValidRestoreDto();

            when(securityService.restorePassword(ConstUtil.LOGIN)).thenReturn(validDto);

            mockMvc.perform(post(ConstUtil.RESTORE_PASSWORD_URL)
                    .param("email", ConstUtil.LOGIN)
                    .contentType(MediaType.APPLICATION_JSON)
                ).andExpect(status().isOk())
                .andExpect(jsonPath("$.message").value(
                    validDto.getMessage()))
                .andExpect(jsonPath("$.userId").value(
                    validDto.getUserId().toString()));

        }

        @Test
        @DisplayName("Попытка создать сотрудника с неподходящей ролью")
        void registerEmployeeUserTypeNotAllowed() throws Exception {
            RegisterEmployeeRequestDto dto = RegisterEmployeeRequestDtoUtil.getNotValidEmployeeRequest();

            mockMvc.perform(post("/api/v1/user-service/registration/employee")
                    .contentType(MediaType.APPLICATION_JSON)
                    .content(JsonMapper.toJsonString(dto)))
                .andExpect(status().isBadRequest());
        }


        @Test
        @DisplayName("Тест проверяет успешный запрос и возвращает 200й код и новый пароль")
        void shouldChangePasswordSuccessfully() throws Exception {
            ChangePasswordRequestDto requestDto = ChangePasswordRequestDtoUtil.getChangePasswordRequestDto();
            ChangePasswordResponseDto responseDto = new ChangePasswordResponseDto("newPass!1234");

            when(securityService.changePassword(any(ChangePasswordRequestDto.class)))
                .thenReturn(responseDto);

            mockMvc.perform(put(USER_SERVICE_URL + CHANGE_PASSWORD_URL)
                    .contentType(MediaType.APPLICATION_JSON)
                    .content(JsonMapper.toJsonString(requestDto)))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.newPassword").value(requestDto.newPassword()));
        }

        @Test
        @DisplayName("Тест проверяет 404 код и сообщение если пользователя не найдено")
        void shouldReturnNotFoundWhenUserDoesNotExist() throws Exception {
            ChangePasswordRequestDto requestDto = ChangePasswordRequestDtoUtil.getChangePasswordRequestDto();

            when(securityService.changePassword(any(ChangePasswordRequestDto.class)))
                .thenThrow(
                    new UserNotFoundException(USER_NOT_FOUND));

            mockMvc.perform(put(USER_SERVICE_URL + CHANGE_PASSWORD_URL)
                    .contentType(MediaType.APPLICATION_JSON)
                    .content(JsonMapper.toJsonString(requestDto)))
                .andExpect(status().isNotFound());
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

            mockMvc.perform(post(USER_SERVICE_URL + REFRESH_TOKEN_URL)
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
                .thenThrow(new RefreshTokenExpiredException(
                    "Refresh токен истёк или сессия недействительна"));

            mockMvc.perform(post(USER_SERVICE_URL + REFRESH_TOKEN_URL)
                    .cookie(new jakarta.servlet.http.Cookie("refreshToken", invalidToken))
                    .header("X-User-TimeZone", "0")
                    .contentType(MediaType.APPLICATION_JSON))
                .andExpect(status().isUnauthorized());

        }

        @Test
        @DisplayName("Успешный logout — валидный refresh токен")
        void logoutClearsCookieAndCallsService() throws Exception {
            String validToken = "valid-refresh-token";

            doNothing().when(securityService).logout(validToken);

            mockMvc.perform(post(USER_SERVICE_URL + LOGOUT_URL)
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

            mockMvc.perform(post(USER_SERVICE_URL + LOGOUT_URL))
                .andExpect(status().isNoContent())
                .andExpect(header().string("Set-Cookie", containsString("refreshToken=")))
                .andExpect(header().string("Set-Cookie", containsString("Max-Age=0")));

            verify(securityService, never()).logout(any());
        }
    }
}
