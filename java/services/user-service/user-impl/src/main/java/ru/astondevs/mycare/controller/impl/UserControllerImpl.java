package ru.astondevs.mycare.controller.impl;

import static net.logstash.logback.argument.StructuredArguments.keyValue;
import static ru.astondevs.mycare.util.ConstantsUtil.ADDRESS_ID;
import static ru.astondevs.mycare.util.ConstantsUtil.USER_ID;

import java.util.List;
import java.util.UUID;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.web.bind.annotation.RestController;
import ru.astondevs.mycare.controller.UserController;
import ru.astondevs.mycare.dto.address.request.UpdateAddressesForIndividualRequestDto;
import ru.astondevs.mycare.dto.address.request.UpdatePostAddressForIndividualRequestDto;
import ru.astondevs.mycare.dto.address.request.UpdateRegistrationAddressForIndividualRequestDto;
import ru.astondevs.mycare.dto.address.response.UpdateAddressesForIndividualResponseDto;
import ru.astondevs.mycare.dto.address.response.UpdatePostAddressForIndividualResponseDto;
import ru.astondevs.mycare.dto.address.response.UpdateRegistrationAddressForIndividualResponseDto;
import ru.astondevs.mycare.dto.passport.request.PassportRequestDto;
import ru.astondevs.mycare.dto.passport.request.PassportUpdateRequestDto;
import ru.astondevs.mycare.dto.passport.response.PassportResponseDto;
import ru.astondevs.mycare.dto.user.request.ChangeProfileRequestDto;
import ru.astondevs.mycare.dto.user.response.BaseUserDto;
import ru.astondevs.mycare.service.UserService;

@RestController
@RequiredArgsConstructor
@Slf4j
public class UserControllerImpl implements UserController {

    private final UserService userServiceImpl;

    @Override
    public List<BaseUserDto> getAllUsers() {
        log.info("Запрос на получение всех пользователей");

        return userServiceImpl.getAllUsers();
    }

    @Override
    public BaseUserDto getUserById(UUID userId) {
        log.info("Запрос на получение пользователя по userId",
            keyValue(USER_ID, userId.toString()));

        return userServiceImpl.getById(userId);
    }

    @Override
    public void deleteUserById(UUID userId) {
        log.info("Удаление пользователя по userId",
            keyValue(USER_ID, userId));

        userServiceImpl.deleteUser(userId);
    }

    @Override
    public BaseUserDto updateUserProfile(UUID userId, ChangeProfileRequestDto request) {
        log.info("Изменение профиля пользователя",
            keyValue(USER_ID, userId.toString()),
            keyValue("changeProfileRequestDto", request));
        return userServiceImpl.updateUserProfile(userId, request);
    }

    @Override
    public PassportResponseDto addPassportToUser(UUID userId, PassportRequestDto request) {
        log.info("Добавление паспорта к пользователю",
            keyValue(USER_ID, userId.toString()),
            keyValue("passportRequestDto", request));

        return userServiceImpl.addPassportToUser(userId, request);
    }

    @Override
    public UpdateAddressesForIndividualResponseDto addAddressesToIndividualUser(UUID userId,
        UpdateAddressesForIndividualRequestDto request) {
        log.info("Изменение адреса пользователя",
            keyValue(USER_ID, userId.toString()),
            keyValue("updateAddressesForIndividualRequestDto", request));

        return userServiceImpl.addAddressToIndividual(userId, request);
    }

    @Override
    public UpdatePostAddressForIndividualResponseDto updatePostAddressToIndividualUser(UUID userId,
        UUID addressId, UpdatePostAddressForIndividualRequestDto request) {
        log.info("Изменение почтового адреса пользователя",
            keyValue(USER_ID, userId.toString()),
            keyValue(ADDRESS_ID, addressId.toString()),
            keyValue("updatePostAddressForIndividualRequestDto", request));

        return userServiceImpl.updatePostAddressForIndividual(userId, addressId, request);
    }

    @Override
    public UpdateRegistrationAddressForIndividualResponseDto updateRegistrationAddressToIndividualUser(
        UUID userId, UUID addressId, UpdateRegistrationAddressForIndividualRequestDto request) {
        log.info("Изменение адреса регистрации пользователя",
            keyValue(USER_ID, userId.toString()),
            keyValue(ADDRESS_ID, addressId.toString()),
            keyValue("updateRegistrationAddressForIndividualRequestDto", request));

        return userServiceImpl.updateRegistrationAddressForIndividual(userId, addressId, request);
    }

    @Override
    public PassportResponseDto updateIndividualsPassport(PassportUpdateRequestDto requestDto) {
        log.info("Изменение паспорта пользователя",
            keyValue("requestDto", requestDto));

        return userServiceImpl.updateIndividualsPassport(requestDto);
    }
}
