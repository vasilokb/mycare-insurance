package ru.astondevs.mycare.service.impl;

import java.text.MessageFormat;
import java.time.LocalDateTime;
import java.util.List;
import java.util.Objects;
import java.util.Optional;
import java.util.UUID;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.context.ApplicationEventPublisher;
import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import ru.astondevs.mycare.dto.BlockContext;
import ru.astondevs.mycare.dto.address.request.UpdateAddressesForIndividualRequestDto;
import ru.astondevs.mycare.dto.address.request.UpdatePostAddressForIndividualRequestDto;
import ru.astondevs.mycare.dto.address.request.UpdateRegistrationAddressForIndividualRequestDto;
import ru.astondevs.mycare.dto.address.response.AddressResponseDto;
import ru.astondevs.mycare.dto.address.response.UpdateAddressesForIndividualResponseDto;
import ru.astondevs.mycare.dto.address.response.UpdatePostAddressForIndividualResponseDto;
import ru.astondevs.mycare.dto.address.response.UpdateRegistrationAddressForIndividualResponseDto;
import ru.astondevs.mycare.dto.auth.request.RegisterCompanyUserRequestDto;
import ru.astondevs.mycare.dto.auth.request.RegisterEmployeeRequestDto;
import ru.astondevs.mycare.dto.auth.request.RegisterIndividualUserRequestDto;
import ru.astondevs.mycare.dto.auth.response.UserInfoResponseDto;
import ru.astondevs.mycare.dto.passport.request.PassportRequestDto;
import ru.astondevs.mycare.dto.passport.request.PassportUpdateRequestDto;
import ru.astondevs.mycare.dto.passport.response.PassportResponseDto;
import ru.astondevs.mycare.dto.user.request.ChangeProfileRequestDto;
import ru.astondevs.mycare.dto.user.response.BaseUserDto;
import ru.astondevs.mycare.exception.UserNotFoundException;
import ru.astondevs.mycare.mapper.AddressMapper;
import ru.astondevs.mycare.mapper.PassportMapper;
import ru.astondevs.mycare.mapper.UserMapper;
import ru.astondevs.mycare.model.entity.Company;
import ru.astondevs.mycare.model.entity.Employee;
import ru.astondevs.mycare.model.entity.Individual;
import ru.astondevs.mycare.model.entity.Passport;
import ru.astondevs.mycare.model.entity.User;
import ru.astondevs.mycare.model.enums.BlockStatus;
import ru.astondevs.mycare.model.enums.BlockingPeriod;
import ru.astondevs.mycare.model.enums.UserType;
import ru.astondevs.mycare.repository.CompanyRepository;
import ru.astondevs.mycare.repository.IndividualRepository;
import ru.astondevs.mycare.repository.PassportRepository;
import ru.astondevs.mycare.repository.UserRepository;
import ru.astondevs.mycare.service.AddressService;
import ru.astondevs.mycare.service.KeycloakService;
import ru.astondevs.mycare.service.PassportService;
import ru.astondevs.mycare.service.UserService;
import ru.astondevs.mycare.service.blockStrategy.BlockStrategyFactory;
import ru.astondevs.mycare.starterexceptionhandler.exception.ApplicationException;
import ru.astondevs.mycare.starterexceptionhandler.exception.NotFoundException;
import ru.astondevs.mycare.util.ConstantsUtil;
import ru.astondevs.mycare.util.UUIDUtils;

/**
 * Реализация интерфейса {@linkplain UserService}. Предоставляет методы для работы с базовой
 * сущностью {@link User}
 *
 * @author Mikhail Snikhovskii
 */

@Slf4j
@Service
@RequiredArgsConstructor
public class UserServiceImpl implements UserService {

    private final UserRepository userRepository;
    private final IndividualRepository individualRepository;
    private final CompanyRepository companyRepository;
    private final UserMapper userMapper;
    private final ApplicationEventPublisher eventPublisher;
    private final PassportService passportService;
    private final PassportMapper passportMapper;
    private final AddressService addressService;
    private final AddressMapper addressMapper;
    private final KeycloakService keycloakService;
    private final PassportRepository passportRepository;
    private final BlockStrategyFactory strategyFactory;

    @Override
    public List<BaseUserDto> getAllUsers() {
        return userRepository.findAll().stream().map(this::convertToDto).toList();
    }

    @Override
    public BaseUserDto getById(UUID id) {
        User user =
            userRepository
                .findById(id)
                .orElseThrow(
                    () -> new UserNotFoundException(ConstantsUtil.NOT_FOUND_USER));

        return convertToDto(user);
    }

    /**
     * Преобразует сущность пользователя к ДТО соответствующего типа
     *
     * @param user объект пользователя базового типа {@link User}
     * @return ДТО пользователя, соответствующее его {@link UserType}
     */
    private BaseUserDto convertToDto(User user) {
        return switch (user.getUserType()) {
            case INDIVIDUAL -> userMapper.individualToDto((Individual) user);
            case COMPANY -> userMapper.companyToDto((Company) user);
            case EMPLOYEE, MODERATOR -> userMapper.employeeToDto((Employee) user);
        };
    }

    @Override
    public BaseUserDto getByPhone(String phone) {
        User user = userRepository
            .findByPhone(phone)
            .orElseThrow(() ->
                new UserNotFoundException(ConstantsUtil.NOT_FOUND_USER_BY_PHONE));
        return convertToDto(user);
    }

    @Override
    public UUID createIndividualUser(RegisterIndividualUserRequestDto requestDto, UUID keycloakId) {
        Individual user = userMapper.dtoToIndividualEntity(requestDto);
        user.setKeycloakId(keycloakId);

        individualRepository.save(user);

        return user.getId();
    }

    @Override
    public UUID createCompanyUser(RegisterCompanyUserRequestDto requestDto, UUID keycloakId) {
        Company company = userMapper.dtoToCompanyEntity(requestDto);
        company.setKeycloakId(keycloakId);

        companyRepository.save(company);

        return company.getId();
    }

    @Override
    public UUID createEmployeeUser(RegisterEmployeeRequestDto requestDto, UUID keycloakId) {
        Employee employee = userMapper.dtoToEmployeeEntity(requestDto);
        employee.setKeycloakId(keycloakId);

        userRepository.save(employee);

        return employee.getId();
    }

    @Override
    public BaseUserDto createUserIfNotExists(UserInfoResponseDto userInfoResponseDto) {
        UUID keycloakId = UUIDUtils.tryParse(userInfoResponseDto.getId());
        if (Objects.isNull(keycloakId)) {
            throw new ApplicationException(HttpStatus.BAD_REQUEST, ConstantsUtil.BAD_UUID_KEYCLOAK);
        }

        Optional<User> user = userRepository.findByKeycloakId(keycloakId);

        if (user.isPresent()) {
            return convertToDto(user.get());
        }
        Individual individual = userMapper.dtoToIndividualEntity(userInfoResponseDto);
        individual.setKeycloakId(UUID.fromString(userInfoResponseDto.getId()));

        individualRepository.save(individual);

        return convertToDto(individual);
    }

    @Override
    public boolean isUserWithPhoneExists(String phone) {
        return userRepository.existsByPhone(phone);
    }

    @Override
    public BaseUserDto getByKeycloakId(String id) {
        return convertToDto(
            userRepository
                .findByKeycloakId(UUID.fromString(id))
                .orElseThrow(
                    () ->
                        new UserNotFoundException(ConstantsUtil.NOT_FOUND_USER_BY_KEYCLOAK_ID)));
    }

    @Override
    @Transactional
    public void blockUser(String keycloakId, boolean sendMessage) {
        User user = userRepository.findByKeycloakId(UUID.fromString(keycloakId))
            .orElseThrow(() -> new ApplicationException(HttpStatus.NOT_FOUND,
                "Не найден пользователь с таким KeycloakId"));
        user.setBlockTime(LocalDateTime.now());
        userRepository.save(user);

        if (sendMessage) {
            eventPublisher.publishEvent(userMapper.userToBlockMessageDto(user));
        }
    }

    @Override
    public void deleteUser(UUID id) {
        User user = userRepository.findById(id).orElseThrow(
            () -> new NotFoundException(ConstantsUtil.USER_NOT_FOUND));
        keycloakService.deleteKeycloakUser(user.getKeycloakId().toString());
        userRepository.deleteById(id);
    }

    @Override
    public BaseUserDto updateUserProfile(UUID userId,
        ChangeProfileRequestDto request) {
        User user = userRepository.findById(userId).orElseThrow(
            () -> new UserNotFoundException(ConstantsUtil.NOT_FOUND_USER));

        userMapper.partiallyUpdateEntityFromDto(request, user);
        User updatedUser = userRepository.save(user);

        return convertToDto(updatedUser);
    }

    @Transactional
    @Override
    public PassportResponseDto addPassportToUser(UUID userId, PassportRequestDto requestDto) {
        User user = userRepository.findById(userId).orElseThrow(
                () -> new UserNotFoundException(ConstantsUtil.NOT_FOUND_USER));

        if (user.getPassport() != null) {
            passportMapper.updateFromDto(requestDto, user.getPassport());
            return passportMapper.toDto(passportRepository.save(user.getPassport()));
        } else {

            Passport newPassport = passportMapper.toEntity(requestDto);
            newPassport.setUser(user);
            return passportMapper.toDto(passportRepository.save(newPassport));
        }
    }

    @Transactional
    @Override
    public UpdateAddressesForIndividualResponseDto addAddressToIndividual(UUID userId,
        UpdateAddressesForIndividualRequestDto request) {
        Individual user = individualRepository.findById(userId)
            .orElseThrow(
                () -> new UserNotFoundException(ConstantsUtil.NOT_FOUND_USER));
        Optional.ofNullable(user.getAddressRegistration())
            .ifPresent(address -> addressService.deleteAddress(address.getId()));
        Optional.ofNullable(user.getAddressPost())
            .ifPresent(address -> addressService.deleteAddress(address.getId()));
        AddressResponseDto addressReg = addressService.addAddress(request.addressRegistration());
        AddressResponseDto addressPost = addressService.addAddress(request.addressPost());

        user.setAddressPost(addressMapper.toEntity(addressPost));
        user.setAddressRegistration(addressMapper.toEntity(addressReg));

        userRepository.save(user);

        return new UpdateAddressesForIndividualResponseDto(addressReg.id(),
            addressPost.id(),
            ConstantsUtil.DATA_CHANGED_SUCCESSFULLY);
    }

    @Transactional
    @Override
    public UpdateRegistrationAddressForIndividualResponseDto updateRegistrationAddressForIndividual(
        UUID userId,
        UUID addressId, UpdateRegistrationAddressForIndividualRequestDto request) {
        Individual user = individualRepository.findById(userId)
            .orElseThrow(
                () -> new ApplicationException(HttpStatus.NOT_FOUND, ConstantsUtil.NOT_FOUND_USER));

        AddressResponseDto addressRegistration = addressService.updateAddress(
            request.addressPost());

        user.setAddressRegistration(addressMapper.toEntity(addressRegistration));

        if (request.updateLivingAddress()) {
            AddressResponseDto addressPost = addressService.updateAddress(request.addressPost());
            user.setAddressPost(addressMapper.toEntity(addressPost));
        }
        userRepository.save(user);

        return new UpdateRegistrationAddressForIndividualResponseDto(addressRegistration.id(),
            user.getId(),
            ConstantsUtil.DATA_CHANGED_SUCCESSFULLY);
    }

    @Transactional
    @Override
    public UpdatePostAddressForIndividualResponseDto updatePostAddressForIndividual(UUID userId,
        UUID addressId, UpdatePostAddressForIndividualRequestDto request) {
        Individual user = individualRepository.findById(userId)
            .orElseThrow(
                () -> new UserNotFoundException(ConstantsUtil.NOT_FOUND_USER));

        AddressResponseDto addressPost = addressService.updateAddress(request.addressPost());

        user.setAddressPost(addressMapper.toEntity(addressPost));
        userRepository.save(user);

        return new UpdatePostAddressForIndividualResponseDto(addressPost.id(),
            user.getId(),
            ConstantsUtil.DATA_CHANGED_SUCCESSFULLY);
    }

    @Transactional
    @Override
    public void handleBlockStatusChangeByUserId(UUID id, BlockStatus status, BlockingPeriod period,
        User user) {
        BlockContext context = new BlockContext(id, period, user);
        strategyFactory.getStrategy(status).apply(context);
    }

    @Override
    public PassportResponseDto updateIndividualsPassport(PassportUpdateRequestDto requestDto) {
        User user = userRepository.findById(requestDto.individualId()).orElseThrow(
            () -> new UserNotFoundException(ConstantsUtil.NOT_FOUND_USER));

        Passport passport = user.getPassport();
        passportMapper.updatePassportFromDto(requestDto.passports(), passport);
        passportRepository.save(passport);
        return passportMapper.toDto(passport);
    }
}
