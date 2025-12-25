package ru.astondevs.mycare.controller.impl;

import static org.hamcrest.Matchers.hasSize;
import static org.mockito.ArgumentMatchers.any;
import static org.mockito.Mockito.doThrow;
import static org.mockito.Mockito.verify;
import static org.mockito.Mockito.when;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.delete;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.get;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.patch;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.put;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.jsonPath;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.status;

import com.fasterxml.jackson.databind.ObjectMapper;
import java.util.List;
import java.util.UUID;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Nested;
import org.junit.jupiter.api.Test;
import org.junit.runner.RunWith;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.autoconfigure.web.servlet.WebMvcTest;
import org.springframework.boot.test.mock.mockito.MockBean;
import org.springframework.http.HttpStatus;
import org.springframework.http.MediaType;
import org.springframework.test.context.ActiveProfiles;
import org.springframework.test.context.junit4.SpringRunner;
import org.springframework.test.web.servlet.MockMvc;
import ru.astondevs.mycare.controller.UserController;
import ru.astondevs.mycare.dto.address.request.UpdateAddressesForIndividualRequestDto;
import ru.astondevs.mycare.dto.address.request.UpdatePostAddressForIndividualRequestDto;
import ru.astondevs.mycare.dto.address.response.UpdateAddressesForIndividualResponseDto;
import ru.astondevs.mycare.dto.address.response.UpdatePostAddressForIndividualResponseDto;
import ru.astondevs.mycare.dto.passport.request.PassportRequestDto;
import ru.astondevs.mycare.dto.passport.request.PassportUpdateRequestDto;
import ru.astondevs.mycare.dto.passport.response.PassportResponseDto;
import ru.astondevs.mycare.dto.user.request.ChangeProfileRequestDto;
import ru.astondevs.mycare.dto.user.response.BaseUserDto;
import ru.astondevs.mycare.dto.user.response.CompanyDto;
import ru.astondevs.mycare.exception.UserNotFoundException;
import ru.astondevs.mycare.model.enums.UserType;
import ru.astondevs.mycare.service.UserService;
import ru.astondevs.mycare.starterexceptionhandler.exception.ApplicationException;
import ru.astondevs.mycare.starterexceptionhandler.handler.ExceptionHandlerDelegate;
import ru.astondevs.mycare.util.ConstantsUtil;
import ru.astondevs.mycare.utils.ConstUtil;
import ru.astondevs.mycare.utils.dto.BaseUserDtoUtil;
import ru.astondevs.mycare.utils.dto.JsonMapper;
import ru.astondevs.mycare.utils.dto.PassportTestUtil;
import ru.astondevs.mycare.utils.dto.request.ChangeProfileRequestDtoUtil;
import ru.astondevs.mycare.utils.dto.request.PassportRequestDtoUtil;
import ru.astondevs.mycare.utils.dto.request.UpdateAddressForIndividualRequestDtoUtil;
import ru.astondevs.mycare.utils.dto.request.UpdateAddressesForIndividualRequestDtoUtil;
import ru.astondevs.mycare.utils.dto.response.PassportResponseDtoUtil;
import ru.astondevs.mycare.utils.dto.response.UpdateAddressesForIndividualResponseDtoUtil;
import ru.astondevs.mycare.utils.dto.response.UpdatePostAddressForIndividualResponseDtoUtil;

@RunWith(SpringRunner.class)
@WebMvcTest(UserController.class)
@ActiveProfiles("test")
class UserControllerTest {

    @MockBean
    private UserService userService;

    @Autowired
    private MockMvc mockMvc;

    @Autowired
    private ObjectMapper objectMapper;

    @MockBean
    private ExceptionHandlerDelegate exceptionHandlerDelegate;

    @Nested
    @DisplayName("Работа с пользователями")
    class UserOperationsTests {

        @Test
        @DisplayName("Тест получения всех пользователей")
        void testGetAllUsersReturnSuccess() throws Exception {
            List<BaseUserDto> users = List.of(BaseUserDtoUtil.getValidIndividualDto(),
                BaseUserDtoUtil.getValidIndividualDto());

            when(userService.getAllUsers())
                .thenReturn(users);

            mockMvc.perform(get(ConstUtil.GET_USERS_PATH)
                ).andExpect(status().isOk())
                .andExpect(jsonPath("$", hasSize(2)))
                .andExpect(jsonPath("$[0].id").exists())
                .andExpect(jsonPath("$[1].id").exists());
        }

        @Test
        @DisplayName("Тест получения физ лица по Id")
        void testGetIndividualUserReturnSuccess() throws Exception {
            UUID userId = ConstUtil.USER_ID;
            BaseUserDto user = BaseUserDtoUtil.getValidIndividualDto();

            when(userService.getById(userId))
                .thenReturn(user);

            mockMvc.perform(get(ConstUtil.GET_USERS_PATH + "/" + userId)
                ).andExpect(status().isOk())
                .andExpect(jsonPath("$.id").value(userId.toString()))
                .andExpect(jsonPath("$.userType").value(UserType.INDIVIDUAL.toString()));
        }

        @Test
        @DisplayName("Тест получения юр лица по Id")
        void testGetCompanyUserReturnSuccess() throws Exception {
            UUID userId = ConstUtil.USER_ID;
            CompanyDto user = BaseUserDtoUtil.getValidCompanyDto();

            when(userService.getById(userId))
                .thenReturn(user);

            mockMvc.perform(get(ConstUtil.GET_USERS_PATH + "/" + userId)
                ).andExpect(status().isOk())
                .andExpect(jsonPath("$.id").value(userId.toString()))
                .andExpect(jsonPath("$.userType").value(UserType.COMPANY.toString()));
        }

        @Test
        @DisplayName("Тест изменения профиля по Id")
        void testChangeProfileUserReturnSuccess() throws Exception {
            UUID userId = ConstUtil.USER_ID;
            ChangeProfileRequestDto request = ChangeProfileRequestDtoUtil.getValidDto();
            BaseUserDto expectedResponse = BaseUserDtoUtil.getValidIndividualDto();

            when(userService.updateUserProfile(userId, request))
                .thenReturn(expectedResponse);

            mockMvc.perform(patch(ConstUtil.GET_USERS_PATH + "/" + userId)
                    .contentType(MediaType.APPLICATION_JSON)
                    .content(objectMapper.writeValueAsString(request)))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.id").value(expectedResponse.getId().toString()))
                .andExpect(jsonPath("$.userType").value(UserType.INDIVIDUAL.toString()));
        }

        @Test
        @DisplayName("Должен возвращать 404 при отсутствии пользователя")
        void updateIndividualsPassport_UserNotFound_ReturnsNotFound() throws Exception {
            UUID userId = UUID.randomUUID();
            PassportUpdateRequestDto requestDto = PassportTestUtil.createValidPassportUpdateRequest(
                userId);

            when(userService.updateIndividualsPassport(any(PassportUpdateRequestDto.class)))
                .thenThrow(
                    new UserNotFoundException(ConstantsUtil.NOT_FOUND_USER));

            mockMvc.perform(patch(ConstUtil.PASSPORT_UPDATE_PATH)
                    .contentType(MediaType.APPLICATION_JSON)
                    .content(objectMapper.writeValueAsString(requestDto)))
                .andExpect(status().isNotFound());
        }
    }

    @Nested
    @DisplayName("Удаление пользователей")
    class UserDeletionTests {

        @Test
        @DisplayName("Успешное удаление пользователя")
        void shouldDeleteUserSuccessfully() throws Exception {
            UUID userId = ConstUtil.USER_ID;

            mockMvc.perform(delete(ConstUtil.USER_BY_ID_PATH, userId))
                .andExpect(status().isNoContent());

            verify(userService).deleteUser(userId);
        }

        @Test
        @DisplayName("Должен возвращать 404 при удалении несуществующего пользователя")
        void shouldReturnNotFoundWhenDeletingNonExistingUser() throws Exception {
            UUID userId = ConstUtil.USER_ID;

            doThrow(
                new UserNotFoundException(ConstantsUtil.NOT_FOUND_USER))
                .when(userService).deleteUser(userId);

            mockMvc.perform(delete(ConstUtil.USER_BY_ID_PATH, userId))
                .andExpect(status().isNotFound());
        }
    }

    @Nested
    @DisplayName("Работа с паспортными данными")
    class PassportOperationsTests {

        @Test
        @DisplayName("Успешное обновление паспортных данных")
        void updateIndividualsPassportSuccess() throws Exception {
            UUID userId = ConstUtil.USER_ID;
            PassportUpdateRequestDto requestDto = PassportTestUtil.createValidPassportUpdateRequest(
                userId);
            PassportResponseDto expectedPassport = PassportTestUtil.createExpectedPassport();

            when(userService.updateIndividualsPassport(any(PassportUpdateRequestDto.class)))
                .thenReturn(expectedPassport);

            mockMvc.perform(patch(ConstUtil.PASSPORT_UPDATE_PATH)
                    .contentType(MediaType.APPLICATION_JSON)
                    .content(objectMapper.writeValueAsString(requestDto)))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.series").value(expectedPassport.series()))
                .andExpect(jsonPath("$.number").value(expectedPassport.number()))
                .andExpect(jsonPath("$.validityDate").exists())
                .andExpect(jsonPath("$.issueDate").exists())
                .andExpect(jsonPath("$.department").value(expectedPassport.department()));
        }

        @Test
        @DisplayName("Ошибка 400 при невалидных данных паспорта")
        void updateIndividualsPassportInvalidDataReturnsBadRequest() throws Exception {
            UUID userId = ConstUtil.USER_ID;
            PassportUpdateRequestDto invalidRequest = new PassportUpdateRequestDto(userId,
                new PassportRequestDto(null, null, null, null, null));

            mockMvc.perform(patch(ConstUtil.PASSPORT_UPDATE_PATH)
                    .contentType(MediaType.APPLICATION_JSON)
                    .content(objectMapper.writeValueAsString(invalidRequest)))
                .andExpect(status().isBadRequest());
        }

        @Test
        @DisplayName("Тест добавления паспорта профиля по Id")
        void testAddPassportToUserReturnSuccess() throws Exception {
            UUID userId = ConstUtil.USER_ID;
            PassportRequestDto request = PassportRequestDtoUtil.getValidDto();
            PassportResponseDto expectedResponse = PassportResponseDtoUtil.getValidDto();

            when(userService.addPassportToUser(userId, request))
                .thenReturn(expectedResponse);

            mockMvc.perform(put(String.format(ConstUtil.ADD_PASSPORT_TO_USER_PATH, userId))
                    .contentType(MediaType.APPLICATION_JSON)
                    .content(JsonMapper.toJsonString(request))
                ).andExpect(status().isOk())
                .andExpect(jsonPath("$.department").value(expectedResponse.department()))
                .andExpect(jsonPath("$.series").value(expectedResponse.series()));
        }
    }

    @Nested
    @DisplayName("Работа с адресами")
    class AddressOperationsTests {

        @Test
        @DisplayName("Тест добавления адрессов профилю по Id")
        void testAddAddressesToIndividualReturnSuccess() throws Exception {
            UUID userId = ConstUtil.USER_ID;
            UpdateAddressesForIndividualRequestDto request = UpdateAddressesForIndividualRequestDtoUtil.getValidDto();
            UpdateAddressesForIndividualResponseDto expectedResponse = UpdateAddressesForIndividualResponseDtoUtil.getValidDto();

            when(userService.addAddressToIndividual(userId, request))
                .thenReturn(expectedResponse);

            mockMvc.perform(put(String.format(ConstUtil.ADD_ADDRESSES_TO_INDIVIDUAL_PATH, userId))
                    .contentType(MediaType.APPLICATION_JSON)
                    .content(JsonMapper.toJsonString(request))
                ).andExpect(status().isOk())
                .andExpect(jsonPath("$.message").value(expectedResponse.message()))
                .andExpect(
                    jsonPath("$.postAddressId").value(expectedResponse.postAddressId().toString()));
        }

        @Test
        @DisplayName("Должен возвращать 400 при невалидных данных адреса")
        void shouldReturnBadRequestForInvalidAddressData() throws Exception {
            UUID userId = ConstUtil.USER_ID;
            UpdateAddressesForIndividualRequestDto invalidRequest = new UpdateAddressesForIndividualRequestDto(
                null, null);

            mockMvc.perform(put(ConstUtil.ADDRESSES_PATH, userId)
                    .contentType(MediaType.APPLICATION_JSON)
                    .content(objectMapper.writeValueAsString(invalidRequest)))
                .andExpect(status().isBadRequest());
        }

        @Test
        @DisplayName("Тест изменения адреса проживания профиля по Id")
        void testUpdatePostAddressToIndividualReturnSuccess() throws Exception {
            UpdatePostAddressForIndividualRequestDto request = UpdateAddressForIndividualRequestDtoUtil.getValidPostDto();
            UpdatePostAddressForIndividualResponseDto expectedResponse = UpdatePostAddressForIndividualResponseDtoUtil.getValidDto();

            when(userService.updatePostAddressForIndividual(ConstUtil.USER_ID, ConstUtil.ADDRESS_ID, request))
                .thenReturn(expectedResponse);

            mockMvc.perform(put(ConstUtil.UPDATE_POST_ADDRESS_TO_INDIVIDUAL_PATH, ConstUtil.USER_ID, ConstUtil.ADDRESS_ID)
                    .accept(MediaType.APPLICATION_JSON)
                    .contentType(MediaType.APPLICATION_JSON)
                    .content(JsonMapper.toJsonString(request))
                ).andExpect(status().isOk())
                .andExpect(jsonPath("message").value(expectedResponse.message()))
                .andExpect(jsonPath("addressId").value(expectedResponse.addressId().toString()));
        }
    }
}
