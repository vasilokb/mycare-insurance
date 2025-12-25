package ru.astondevs.mycare.service.impl;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertNotNull;
import static org.junit.jupiter.api.Assertions.assertNull;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;
import static org.mockito.ArgumentMatchers.any;
import static org.mockito.Mockito.doAnswer;
import static org.mockito.Mockito.mock;
import static org.mockito.Mockito.never;
import static org.mockito.Mockito.times;
import static org.mockito.Mockito.verify;
import static org.mockito.Mockito.verifyNoInteractions;
import static org.mockito.Mockito.verifyNoMoreInteractions;
import static org.mockito.Mockito.when;

import java.time.LocalDateTime;
import java.util.List;
import java.util.Optional;
import java.util.UUID;
import java.util.stream.Stream;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Nested;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.Arguments;
import org.junit.jupiter.params.provider.MethodSource;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;
import org.springframework.context.ApplicationEventPublisher;
import org.springframework.data.redis.core.RedisTemplate;
import org.springframework.http.HttpStatus;
import ru.astondevs.mycare.dto.BlockContext;
import ru.astondevs.mycare.dto.UserBlockMessage;
import ru.astondevs.mycare.dto.address.request.UpdateAddressesForIndividualRequestDto;
import ru.astondevs.mycare.dto.address.request.UpdatePostAddressForIndividualRequestDto;
import ru.astondevs.mycare.dto.address.response.AddressResponseDto;
import ru.astondevs.mycare.dto.address.response.UpdateAddressesForIndividualResponseDto;
import ru.astondevs.mycare.dto.address.response.UpdatePostAddressForIndividualResponseDto;
import ru.astondevs.mycare.dto.auth.request.RegisterCompanyUserRequestDto;
import ru.astondevs.mycare.dto.auth.request.RegisterEmployeeRequestDto;
import ru.astondevs.mycare.dto.auth.request.RegisterIndividualUserRequestDto;
import ru.astondevs.mycare.dto.auth.response.UserInfoResponseDto;
import ru.astondevs.mycare.dto.passport.request.PassportRequestDto;
import ru.astondevs.mycare.dto.passport.request.PassportUpdateRequestDto;
import ru.astondevs.mycare.dto.passport.response.PassportResponseDto;
import ru.astondevs.mycare.dto.user.request.ChangeProfileRequestDto;
import ru.astondevs.mycare.dto.user.response.BaseUserDto;
import ru.astondevs.mycare.dto.user.response.CompanyDto;
import ru.astondevs.mycare.dto.user.response.IndividualDto;
import ru.astondevs.mycare.exception.InvalidLockStatusException;
import ru.astondevs.mycare.exception.UserNotFoundException;
import ru.astondevs.mycare.mapper.AddressMapper;
import ru.astondevs.mycare.mapper.PassportMapper;
import ru.astondevs.mycare.mapper.UserMapper;
import ru.astondevs.mycare.model.entity.Address;
import ru.astondevs.mycare.model.entity.Company;
import ru.astondevs.mycare.model.entity.Employee;
import ru.astondevs.mycare.model.entity.Individual;
import ru.astondevs.mycare.model.entity.Passport;
import ru.astondevs.mycare.model.entity.User;
import ru.astondevs.mycare.model.enums.BlockStatus;
import ru.astondevs.mycare.repository.CompanyRepository;
import ru.astondevs.mycare.repository.IndividualRepository;
import ru.astondevs.mycare.repository.PassportRepository;
import ru.astondevs.mycare.repository.UserRepository;
import ru.astondevs.mycare.service.AddressService;
import ru.astondevs.mycare.service.KeycloakService;
import ru.astondevs.mycare.service.PassportService;
import ru.astondevs.mycare.service.blockStrategy.BlockStrategyFactory;
import ru.astondevs.mycare.service.blockStrategy.BlockStrategyImplAutoUnblock;
import ru.astondevs.mycare.service.blockStrategy.BlockStrategyImplBlock;
import ru.astondevs.mycare.service.blockStrategy.BlockStrategyImplUnblock;
import ru.astondevs.mycare.starterexceptionhandler.exception.NotFoundException;
import ru.astondevs.mycare.util.ConstantsUtil;
import ru.astondevs.mycare.utils.ConstUtil;
import ru.astondevs.mycare.utils.dto.BaseUserDtoUtil;
import ru.astondevs.mycare.utils.dto.BlockContextUtil;
import ru.astondevs.mycare.utils.dto.PassportTestUtil;
import ru.astondevs.mycare.utils.dto.models.PassportUtil;
import ru.astondevs.mycare.utils.dto.models.UserUtil;
import ru.astondevs.mycare.utils.dto.request.ChangeProfileRequestDtoUtil;
import ru.astondevs.mycare.utils.dto.request.PassportRequestDtoUtil;
import ru.astondevs.mycare.utils.dto.request.RegisterCompanyUserRequestDtoUtil;
import ru.astondevs.mycare.utils.dto.request.RegisterEmployeeRequestDtoUtil;
import ru.astondevs.mycare.utils.dto.request.RegisterIndividualUserRequestDtoUtil;
import ru.astondevs.mycare.utils.dto.request.UpdateAddressForIndividualRequestDtoUtil;
import ru.astondevs.mycare.utils.dto.request.UpdateAddressesForIndividualRequestDtoUtil;
import ru.astondevs.mycare.utils.dto.response.AddressResponseDtoUtil;
import ru.astondevs.mycare.utils.dto.response.PassportResponseDtoUtil;
import ru.astondevs.mycare.utils.dto.response.UserInfoResponseDtoUtil;

@ExtendWith(MockitoExtension.class)
@DisplayName("Тестирование UserServiceImpl")
class UserServiceImplTest {

    @InjectMocks
    private UserServiceImpl userService;

    @Mock
    private UserMapper userMapper;

    @Mock
    private UserRepository userRepository;

    @Mock
    private PassportMapper passportMapper;

    @Mock
    private PassportService passportService;

    @Mock
    private PassportRepository passportRepository;

    @Mock
    private IndividualRepository individualRepository;

    @Mock
    private CompanyRepository companyRepository;

    @Mock
    private AddressService addressService;

    @Mock
    private AddressMapper addressMapper;

    @Mock
    private ApplicationEventPublisher eventPublisher;

    @Mock
    private KeycloakService keycloakService;

    @Nested
    @DisplayName("Тесты для получения пользователей")
    class GetUsersTests {

        @Test
        @DisplayName("Тест получения всех пользователей")
        void testGetAllReturnSuccess() {
            List<User> expectedUsers = List.of(UserUtil.getIndividualUser(),
                UserUtil.getCompanyUser());
            IndividualDto individualDto = BaseUserDtoUtil.getValidIndividualDto();
            CompanyDto companyDto = BaseUserDtoUtil.getValidCompanyDto();

            when(userRepository.findAll()).thenReturn(expectedUsers);
            when(userMapper.individualToDto((Individual) expectedUsers.get(0))).thenReturn(
                individualDto);
            when(userMapper.companyToDto((Company) expectedUsers.get(1))).thenReturn(companyDto);

            List<BaseUserDto> userDtos = userService.getAllUsers();

            assertEquals(expectedUsers.size(), userDtos.size());
            assertEquals(expectedUsers.get(0).getId(), userDtos.get(0).getId());
            assertEquals(expectedUsers.get(0).getUserType(), userDtos.get(0).getUserType());
            assertEquals(expectedUsers.get(1).getId(), userDtos.get(1).getId());
            assertEquals(expectedUsers.get(1).getUserType(), userDtos.get(1).getUserType());
            verify(userRepository).findAll();
        }

        @Test
        @DisplayName("Тест получения пользователя по Id")
        void testGetUserByIdReturnSuccess() {
            User individual = UserUtil.getIndividualUser();
            IndividualDto expectedDto = BaseUserDtoUtil.getValidIndividualDto();

            when(userRepository.findById(individual.getId())).thenReturn(Optional.of(individual));
            when(userMapper.individualToDto((Individual) individual)).thenReturn(expectedDto);

            BaseUserDto userDto = userService.getById(individual.getId());

            assertEquals(individual.getId(), userDto.getId());
            assertEquals(individual.getEmail(), userDto.getEmail());
            verify(userRepository).findById(individual.getId());
        }

        @Test
        @DisplayName("Тест получения пользователя по телефону")
        void testGetUserByPhoneReturnSuccess() {
            User individual = UserUtil.getIndividualUser();
            IndividualDto expectedDto = BaseUserDtoUtil.getValidIndividualDto();

            when(userRepository.findByPhone(ConstUtil.PHONE)).thenReturn(Optional.of(individual));
            when(userMapper.individualToDto((Individual) UserUtil.getIndividualUser())).thenReturn(
                expectedDto);

            BaseUserDto response = userService.getByPhone(ConstUtil.PHONE);

            assertEquals(individual.getPhone(), response.getPhone());
            assertEquals(individual.getId(), response.getId());
            verify(userRepository).findByPhone(ConstUtil.PHONE);
        }

        @Test
        @DisplayName("Тест поиска пользователя по KeycloakId")
        void testGetByKeycloakIdReturnSuccess() {
            User individual = UserUtil.getIndividualUser();

            when(userRepository.findByKeycloakId(ConstUtil.KEYCLOAK_ID)).thenReturn(
                Optional.of(individual));
            when(userMapper.individualToDto((Individual) UserUtil.getIndividualUser())).thenReturn(
                BaseUserDtoUtil.getValidIndividualDto());

            BaseUserDto response = userService.getByKeycloakId(ConstUtil.KEYCLOAK_ID.toString());

            assertEquals(individual.getPhone(), response.getPhone());
            assertEquals(individual.getId(), response.getId());
            verify(userRepository).findByKeycloakId(ConstUtil.KEYCLOAK_ID);
        }
    }

    @Nested
    @DisplayName("Тесты для негативных сценариев получения пользователей")
    class GetUsersNegativeTests {

        @Test
        @DisplayName("Негативный тест получения пользователя по Id - должен выбросить исключение с корректным сообщением")
        void testGetUserById_whenNotFound_ReturnNotFound() {
            UUID nonExistentId = UUID.randomUUID();
            when(userRepository.findById(nonExistentId)).thenReturn(Optional.empty());

            UserNotFoundException exception = assertThrows(UserNotFoundException.class,
                () -> userService.getById(nonExistentId));

            assertEquals(ConstUtil.NOT_FOUND_USER, exception.getMessage());
            assertEquals(HttpStatus.NOT_FOUND, exception.getStatus());
            verify(userRepository).findById(nonExistentId);
            verifyNoMoreInteractions(userRepository);
            verifyNoInteractions(userMapper);
        }


        @Test
        @DisplayName("Негативный тест получения пользователя по телефону, пользователь не найден")
        void testGetUserByPhone_whenNotFound_ReturnNotFound() {
            when(userRepository.findByPhone(ConstUtil.PHONE)).thenReturn(Optional.empty());

            UserNotFoundException exception = assertThrows(UserNotFoundException.class,
                () -> userService.getByPhone(ConstUtil.PHONE));

            assertEquals(ConstUtil.NOT_FOUND_USER_BY_PHONE, exception.getMessage());
            assertEquals(HttpStatus.NOT_FOUND, exception.getStatus());
            verify(userRepository).findByPhone(ConstUtil.PHONE);
        }

        @Test
        @DisplayName("Тест поиска пользователя по KeycloakId")
        void testGetByKeycloakId_whenNotFound_ReturnNotFound() {
            when(userRepository.findByKeycloakId(ConstUtil.KEYCLOAK_ID)).thenReturn(
                Optional.empty());

            UserNotFoundException exception = assertThrows(UserNotFoundException.class, () ->
                userService.getByKeycloakId(ConstUtil.KEYCLOAK_ID.toString()));

            assertEquals(ConstUtil.NOT_FOUND_USER_BY_KEYCLOAK_ID, exception.getMessage());
            assertEquals(HttpStatus.NOT_FOUND, exception.getStatus());
            verify(userRepository).findByKeycloakId(ConstUtil.KEYCLOAK_ID);
        }
    }

    @Nested
    @DisplayName("Тесты для создания пользователей")
    class CreateUsersTests {

        @Test
        @DisplayName("Тест создания физ. лица")
        void testCreateIndividualUserReturnSuccess() {
            RegisterIndividualUserRequestDto individualDto = RegisterIndividualUserRequestDtoUtil.getValidDto();
            Individual user = (Individual) UserUtil.getIndividualUser();

            when(userMapper.dtoToIndividualEntity(individualDto)).thenReturn(
                user);
            when(individualRepository.save(user)).thenReturn(user);

            UUID userId = userService.createIndividualUser(individualDto, ConstUtil.USER_ID);

            assertEquals(user.getId(), userId);
            verify(individualRepository).save(user);
        }

        @Test
        @DisplayName("Тест создания юр. лица")
        void testCreateCompanyUserReturnSuccess() {
            RegisterCompanyUserRequestDto individualDto = RegisterCompanyUserRequestDtoUtil.getValidDto();
            Company user = (Company) UserUtil.getCompanyUser();

            when(userMapper.dtoToCompanyEntity(individualDto)).thenReturn(
                user);
            when(companyRepository.save(user)).thenReturn(user);

            UUID userId = userService.createCompanyUser(individualDto, ConstUtil.USER_ID);

            assertEquals(user.getId(), userId);
            verify(companyRepository).save(user);
        }

        @Test
        @DisplayName("Тест проверяет правильное создание сотрудника")
        void createEmployeeUserSuccess() {
            RegisterEmployeeRequestDto requestDto = RegisterEmployeeRequestDtoUtil.getValidEmployeeRequest();

            Employee employee = new Employee();
            employee.setId(ConstUtil.USER_ID);

            when(userMapper.dtoToEmployeeEntity(requestDto)).thenReturn(employee);
            when(userRepository.save(employee)).thenReturn(employee);

            UUID result = userService.createEmployeeUser(requestDto, ConstUtil.KEYCLOAK_ID);

            assertEquals(ConstUtil.USER_ID, result);
            verify(userRepository).save(any(Employee.class));
        }

        @Test
        @DisplayName("Тест создания юр. лица, создание, если его нет в базе данных")
        void testCreateUserIfNotExistsReturnSuccess() {
            UserInfoResponseDto userInfoResponseDto = UserInfoResponseDtoUtil.getValid();
            Individual user = (Individual) UserUtil.getIndividualUser();
            IndividualDto expectedUserDto = BaseUserDtoUtil.getValidIndividualDto();

            when(userMapper.dtoToIndividualEntity(userInfoResponseDto)).thenReturn(
                user);
            when(userMapper.individualToDto(user)).thenReturn(
                expectedUserDto);
            when(userRepository.findByKeycloakId(
                UUID.fromString(userInfoResponseDto.getId()))).thenReturn(
                Optional.empty());

            BaseUserDto userDto = userService.createUserIfNotExists(userInfoResponseDto);

            assertEquals(user.getId(), userDto.getId());
            assertEquals(expectedUserDto.getKeycloakId(), userDto.getKeycloakId());
            verify(individualRepository).save(user);
        }

        @Test
        @DisplayName("Тест создания юр. лица, возврат существующего, если он есть")
        void testCreateUserIfNotExists_IfExistNotCreateReturnSuccess() {
            UserInfoResponseDto userInfoResponseDto = UserInfoResponseDtoUtil.getValid();
            Individual user = (Individual) UserUtil.getIndividualUser();
            IndividualDto expectedUserDto = BaseUserDtoUtil.getValidIndividualDto();

            when(userMapper.individualToDto(user)).thenReturn(
                expectedUserDto);
            when(userRepository.findByKeycloakId(
                UUID.fromString(userInfoResponseDto.getId()))).thenReturn(
                Optional.of(user));

            BaseUserDto userDto = userService.createUserIfNotExists(userInfoResponseDto);

            assertEquals(user.getId(), userDto.getId());
            assertEquals(expectedUserDto.getKeycloakId(), userDto.getKeycloakId());
            verify(individualRepository, never()).save(user);
        }
    }

    @Nested
    @DisplayName("Тесты для проверки существования пользователей")
    class UserExistsTests {

        @Test
        @DisplayName("Тест проверки наличия пользователя по телефону, True, если он есть")
        void testIsUserWithPhoneExists_whenExists_ReturnTrue() {
            when(userRepository.existsByPhone(ConstUtil.PHONE)).thenReturn(true);

            assertTrue(userService.isUserWithPhoneExists(ConstUtil.PHONE));
        }

        @Test
        @DisplayName("Тест проверки наличия пользователя по телефону, False, если его нет")
        void testIsUserWithPhoneExists_whenNotExists_ReturnFalse() {
            when(userRepository.existsByPhone(ConstUtil.PHONE)).thenReturn(false);

            assertFalse(userService.isUserWithPhoneExists(ConstUtil.PHONE));
        }
    }

    @Nested
    @DisplayName("Тесты для блокировки пользователей")
    class BlockUserTests {

        @Test
        @DisplayName("Тест блокировки пользователя: успешная блокировка без отправки сообщения")
        void blockUser_shouldBlockUserWithoutMessage() {
            User user = UserUtil.getIndividualUser();
            when(userRepository.findByKeycloakId(any()))
                .thenReturn(Optional.of(user));

            userService.blockUser(ConstUtil.KEYCLOAK_ID.toString(), false);

            assertNotNull(user.getBlockTime());
            verify(userRepository, times(1)).save(user);
            verifyNoInteractions(eventPublisher);
        }

        @Test
        @DisplayName("Тест блокировки пользователя: успешная блокировка с отправкой сообщения")
        void blockUser_shouldBlockUserWithMessage() {
            User user = UserUtil.getIndividualUser();
            UserBlockMessage blockMessage = mock(UserBlockMessage.class);

            when(userRepository.findByKeycloakId(any()))
                .thenReturn(Optional.of(user));
            when(userMapper.userToBlockMessageDto(user)).thenReturn(blockMessage);

            userService.blockUser(ConstUtil.KEYCLOAK_ID.toString(), true);

            assertNotNull(user.getBlockTime());
            verify(userRepository, times(1)).save(user);
            verify(eventPublisher, times(1)).publishEvent(blockMessage);
        }
    }


    @Nested
    @DisplayName("Тесты для обновления данных пользователей")
    class UpdateUserTests {

        @Test
        @DisplayName("Тест изменения профиля пользователя: успешное изменение")
        void updateUserProfile_shouldChangeUserAndReturnUpdatedUser() {
            User user = UserUtil.getIndividualUser();
            ChangeProfileRequestDto requestDto = ChangeProfileRequestDtoUtil.getValidDto();

            when(userRepository.findById(user.getId()))
                .thenReturn(Optional.of(user));
            when(userRepository.save(any(User.class))).thenReturn(user);
            when(userMapper.individualToDto(any(Individual.class))).thenReturn(
                BaseUserDtoUtil.getValidIndividualDto());

            BaseUserDto response = userService.updateUserProfile(user.getId(), requestDto);

            assertNotNull(response);
            assertEquals(user.getId(), response.getId());
            assertEquals(requestDto.firstName(), response.getFirstName());
            verify(userMapper, times(1)).partiallyUpdateEntityFromDto(requestDto, user);
            verify(userRepository, times(1)).save(user);
        }

        @Test
        @DisplayName("Тест изменения профиля пользователя: ошибка, если пользователь не найден")
        void updateUserProfile_whenUserNotExist_shouldThrowException() {
            User user = UserUtil.getIndividualUser();
            ChangeProfileRequestDto requestDto = ChangeProfileRequestDtoUtil.getValidDto();

            when(userRepository.findById(user.getId()))
                .thenReturn(Optional.empty());
            UserNotFoundException response = assertThrows(UserNotFoundException.class,
                () -> userService.updateUserProfile(user.getId(), requestDto));

            assertNotNull(ConstUtil.NOT_FOUND_USER, response.getMessage());
            assertEquals(HttpStatus.NOT_FOUND, response.getStatus());
            verify(userMapper, never()).partiallyUpdateEntityFromDto(requestDto, user);
            verify(userRepository, never()).save(user);
        }

        @Test
        @DisplayName("Тест добавления паспорта пользователю: успешное добавление паспорта")
        void addPassportToUser_shouldAddPassportForUserAndReturnPassport() {
            User user = UserUtil.getIndividualUser();
            user.setPassport(null);
            PassportRequestDto requestDto = PassportRequestDtoUtil.getValidDto();
            Passport newPassport = PassportUtil.getValidPassport();
            PassportResponseDto expectedResponse = PassportResponseDtoUtil.getValidDto();

            when(userRepository.findById(user.getId()))
                .thenReturn(Optional.of(user));
            when(passportMapper.toEntity(requestDto)).thenReturn(newPassport);
            when(passportRepository.save(newPassport)).thenReturn(newPassport);
            when(passportMapper.toDto(newPassport)).thenReturn(expectedResponse);

            PassportResponseDto response = userService.addPassportToUser(user.getId(), requestDto);

            assertNotNull(response);
            assertEquals(expectedResponse, response);

            assertEquals(user, newPassport.getUser());

            verify(userRepository, times(1)).findById(user.getId());
            verify(passportMapper, times(1)).toEntity(requestDto);
            verify(passportRepository, times(1)).save(newPassport);
            verify(passportMapper, times(1)).toDto(newPassport);
            verify(passportService, never()).addPassport(
                any()); // passportService не должен вызываться
            verify(passportService, never()).deletePassport(any());
        }

        @Test
        @DisplayName("Тест добавления паспорта пользователю: обновление существующего паспорта")
        void addPassportToUser_whenPassportExist_shouldUpdateExistingPassportAndReturnIt() {
            User user = UserUtil.getIndividualUser();
            Passport existingPassport = new Passport();
            user.setPassport(existingPassport);

            PassportRequestDto requestDto = PassportRequestDtoUtil.getValidDto();
            PassportResponseDto expectedResponse = PassportResponseDtoUtil.getValidDto();

            when(userRepository.findById(user.getId()))
                .thenReturn(Optional.of(user));
            when(passportRepository.save(existingPassport)).thenReturn(existingPassport);
            when(passportMapper.toDto(existingPassport)).thenReturn(expectedResponse);

            PassportResponseDto response = userService.addPassportToUser(user.getId(), requestDto);

            assertNotNull(response);
            assertEquals(expectedResponse, response);
            assertEquals(requestDto.department(), response.department());

            verify(passportMapper, times(1)).updateFromDto(requestDto, existingPassport);
            verify(passportRepository, times(1)).save(existingPassport);
            verify(passportMapper, times(1)).toDto(existingPassport);

            verify(passportService, never()).deletePassport(any());
            verify(passportService, never()).addPassport(any());
            verify(passportMapper, never()).toEntity((PassportRequestDto) any());
        }

        @Test
        @DisplayName("Тест изменения профиля пользователя: ошибка, если пользователь не найден")
        void addPassportToUser_whenUserNotExist_shouldThrowException() {
            User user = UserUtil.getIndividualUser();
            PassportRequestDto requestDto = PassportRequestDtoUtil.getValidDto();

            when(userRepository.findById(user.getId()))
                .thenReturn(Optional.empty());

            UserNotFoundException response = assertThrows(UserNotFoundException.class,
                () -> userService.addPassportToUser(user.getId(), requestDto));

            assertNotNull(ConstUtil.NOT_FOUND_USER, response.getMessage());
            assertEquals(HttpStatus.NOT_FOUND, response.getStatus());

            verify(passportService, never()).deletePassport(any());
            verify(passportService, never()).addPassport(requestDto);
            verify(userRepository, never()).save(user);
        }

        @Test
        @DisplayName("Тест добавления адресов пользователю: успешное добавление адресов")
        void addAddressToIndividual_shouldAddAddressesForUserAndReturnMessage() {
            Individual user = (Individual) UserUtil.getIndividualUser();
            UpdateAddressesForIndividualRequestDto requestDto = UpdateAddressesForIndividualRequestDtoUtil.getValidDto();
            AddressResponseDto regAddress = AddressResponseDtoUtil.getValidAddress();
            AddressResponseDto postAddress = AddressResponseDtoUtil.getValidAddress();

            when(individualRepository.findById(user.getId()))
                .thenReturn(Optional.of(user));
            when(userRepository.save(any(User.class))).thenReturn(user);
            when(addressService.addAddress(requestDto.addressRegistration())).thenReturn(
                regAddress);
            when(addressService.addAddress(requestDto.addressPost())).thenReturn(postAddress);

            UpdateAddressesForIndividualResponseDto response = userService.addAddressToIndividual(
                user.getId(), requestDto);

            assertNotNull(response);

            verify(addressService, never()).deleteAddress(any());
            verify(addressService, times(1)).addAddress(requestDto.addressPost());
            verify(addressService, times(1)).addAddress(requestDto.addressRegistration());
            verify(userRepository, times(1)).save(user);
        }

        @Test
        @DisplayName("Тест добавления адреса пользователю: успешное добавление адреса")
        void addAddressToIndividual_whenAddressesExist_shouldDeleteAddressesAddNewAddressesAndReturnMessage() {
            Individual user = (Individual) UserUtil.getIndividualUser();

            user.setAddressRegistration(new Address());
            user.setAddressPost(new Address());

            UpdateAddressesForIndividualRequestDto requestDto = UpdateAddressesForIndividualRequestDtoUtil.getValidDto();
            AddressResponseDto regAddress = AddressResponseDtoUtil.getValidAddress();
            AddressResponseDto postAddress = AddressResponseDtoUtil.getValidAddress();

            when(individualRepository.findById(user.getId()))
                .thenReturn(Optional.of(user));
            when(userRepository.save(any(User.class))).thenReturn(user);
            when(addressService.addAddress(requestDto.addressRegistration())).thenReturn(
                regAddress);
            when(addressService.addAddress(requestDto.addressPost())).thenReturn(postAddress);

            UpdateAddressesForIndividualResponseDto response = userService.addAddressToIndividual(
                user.getId(), requestDto);

            assertNotNull(response);

            verify(addressService, times(2)).deleteAddress(any());
            verify(addressService, times(1)).addAddress(requestDto.addressPost());
            verify(addressService, times(1)).addAddress(requestDto.addressRegistration());
            verify(userRepository, times(1)).save(user);
        }

        @Test
        @DisplayName("Тест изменения профиля пользователя: ошибка, если пользователь не найден")
        void addAddressToIndividual_whenUserNotExist_shouldThrowException() {
            Individual user = (Individual) UserUtil.getIndividualUser();

            user.setAddressRegistration(new Address());
            user.setAddressPost(new Address());

            UpdateAddressesForIndividualRequestDto requestDto = UpdateAddressesForIndividualRequestDtoUtil.getValidDto();

            when(individualRepository.findById(user.getId()))
                .thenReturn(Optional.empty());

            UserNotFoundException response = assertThrows(UserNotFoundException.class,
                () -> userService.addAddressToIndividual(user.getId(), requestDto));

            assertNotNull(ConstUtil.NOT_FOUND_USER, response.getMessage());
            assertEquals(HttpStatus.NOT_FOUND, response.getStatus());

            verify(addressService, never()).deleteAddress(any());
            verify(addressService, never()).addAddress(requestDto.addressPost());
            verify(addressService, never()).addAddress(requestDto.addressRegistration());
            verify(userRepository, never()).save(user);
        }

        @Test
        @DisplayName("Тест успешное удаление пользователя из Keycloak и БД по его id")
        void deleteUserByIdSuccess() {
            UUID userId = UUID.randomUUID();
            UUID keycloakId = UUID.randomUUID();
            User user = new User();
            user.setId(userId);
            user.setKeycloakId(keycloakId);

            when(userRepository.findById(userId)).thenReturn(Optional.of(user));

            userService.deleteUser(userId);
            verify(keycloakService).deleteKeycloakUser(keycloakId.toString());
            verify(userRepository).deleteById(userId);
        }

        @Test
        @DisplayName("Тест бросает исключение, если при удалении по id пользователь не найден")
        void deleteUserByIdIfUserNotFound() {
            UUID userId = UUID.randomUUID();

            when(userRepository.findById(userId)).thenReturn(Optional.empty());

            assertThrows(NotFoundException.class, () -> userService.deleteUser(userId));

            verifyNoInteractions(keycloakService);
            verify(userRepository, never()).deleteById(any());
        }

        @Test
        @DisplayName("Успешное обновление паспортных данных")
        void updateIndividualsPassportSuccess() {
            UUID userId = UUID.randomUUID();
            PassportUpdateRequestDto requestDto = PassportTestUtil.createValidPassportUpdateRequest(
                userId);
            User user = new User();
            Passport existingPassport = new Passport();
            user.setPassport(existingPassport);

            when(userRepository.findById(userId)).thenReturn(Optional.of(user));
            when(passportRepository.save(any(Passport.class))).thenReturn(existingPassport);

            PassportResponseDto expectedResponse = PassportTestUtil.createExpectedPassport();
            when(passportMapper.toDto(existingPassport)).thenReturn(expectedResponse);

            PassportResponseDto result = userService.updateIndividualsPassport(requestDto);

            assertNotNull(result);
            verify(userRepository, times(1)).findById(userId);
            verify(passportMapper, times(1)).updatePassportFromDto(requestDto.passports(),
                existingPassport);
            verify(passportRepository, times(1)).save(existingPassport);
        }

        @Test
        @DisplayName("Ошибка при обновлении - пользователь не найден")
        void updateIndividualsPassportUserNotFound() {
            UUID userId = UUID.randomUUID();
            PassportUpdateRequestDto requestDto = PassportTestUtil.createValidPassportUpdateRequest(
                userId);

            when(userRepository.findById(userId)).thenReturn(Optional.empty());

            UserNotFoundException exception = assertThrows(UserNotFoundException.class,
                () -> userService.updateIndividualsPassport(requestDto));

            assertEquals(HttpStatus.NOT_FOUND, exception.getStatus());
            assertEquals(ConstUtil.NOT_FOUND_USER, exception.getMessage());
            verify(userRepository, times(1)).findById(userId);
            verifyNoInteractions(passportMapper);
            verifyNoInteractions(passportRepository);
        }

        @Test
        @DisplayName("Обновление паспорта - проверка вызова маппера с правильными параметрами")
        void updateIndividualsPassportVerifyMapperCalledCorrectly() {
            UUID userId = UUID.randomUUID();
            PassportUpdateRequestDto requestDto = PassportTestUtil.createValidPassportUpdateRequest(
                userId);
            User user = new User();
            Passport existingPassport = new Passport();
            user.setPassport(existingPassport);

            when(userRepository.findById(userId)).thenReturn(Optional.of(user));
            when(passportRepository.save(any(Passport.class))).thenReturn(existingPassport);

            userService.updateIndividualsPassport(requestDto);

            verify(passportMapper, times(1))
                .updatePassportFromDto(requestDto.passports(), existingPassport);
        }

        @Test
        @DisplayName("Обновление паспорта - проверка сохранения обновленного паспорта")
        void updateIndividualsPassportVerifyPassportSaved() {
            UUID userId = UUID.randomUUID();
            PassportUpdateRequestDto requestDto = PassportTestUtil.createValidPassportUpdateRequest(
                userId);
            User user = new User();
            Passport existingPassport = new Passport();
            user.setPassport(existingPassport);

            when(userRepository.findById(userId)).thenReturn(Optional.of(user));

            doAnswer(inv -> {
                Passport passport = inv.getArgument(1);
                passport.setSeries(ConstUtil.NEW_SERIES_PASSPORT);
                return null;
            }).when(passportMapper).updatePassportFromDto(any(), any());

            PassportResponseDto expectedResponse = new PassportResponseDto(null,
                ConstUtil.NEW_SERIES_PASSPORT, null, null,
                null, null);

            when(passportMapper.toDto(existingPassport)).thenReturn(expectedResponse);
            PassportResponseDto result = userService.updateIndividualsPassport(requestDto);

            verify(passportRepository, times(1)).save(existingPassport);
            assertEquals(ConstUtil.NEW_SERIES_PASSPORT, result.series());
        }
    }

    @Nested
    @DisplayName("Тесты для работы с паспортами")
    class PassportTests {

        @Test
        @DisplayName("Тест добавления паспорта пользователю: успешное добавление паспорта")
        void addPassportToUser_shouldAddPassportForUserAndReturnPassport() {
            User user = UserUtil.getIndividualUser();
            PassportRequestDto requestDto = PassportRequestDtoUtil.getValidDto();
            Passport newPassport = PassportTestUtil.getPassport();

            when(userRepository.findById(user.getId()))
                .thenReturn(Optional.of(user));
            when(passportMapper.toEntity(requestDto)).thenReturn(newPassport);
            when(passportRepository.save(newPassport)).thenReturn(newPassport);
            when(passportMapper.toDto(newPassport)).thenReturn(
                PassportResponseDtoUtil.getValidDto());

            PassportResponseDto response = userService.addPassportToUser(user.getId(), requestDto);

            assertNotNull(response);
            assertEquals(requestDto.department(), response.department());
            verify(passportRepository, times(1)).save(newPassport);
            verify(userRepository, never()).save(user);
        }

        @Test
        @DisplayName("Тест добавления паспорта пользователю: успешное обновление существующего паспорта")
        void addPassportToUser_whenPassportExist_shouldUpdatePassportAndReturnPassport() {
            User user = UserUtil.getIndividualUser();
            Passport existingPassport = PassportTestUtil.getPassport();
            user.setPassport(existingPassport);
            PassportRequestDto requestDto = PassportRequestDtoUtil.getValidDto();

            when(userRepository.findById(user.getId()))
                .thenReturn(Optional.of(user));
            when(passportRepository.save(existingPassport)).thenReturn(existingPassport);
            when(passportMapper.toDto(existingPassport)).thenReturn(
                PassportResponseDtoUtil.getValidDto());

            PassportResponseDto response = userService.addPassportToUser(user.getId(), requestDto);

            assertNotNull(response);
            assertEquals(requestDto.department(), response.department());
            verify(passportMapper).updateFromDto(requestDto, existingPassport);
            verify(passportRepository, times(1)).save(existingPassport);
            verify(passportService, never()).deletePassport(any());
            verify(passportService, never()).addPassport(any());
        }

        @Test
        @DisplayName("Тест изменения профиля пользователя: ошибка, если пользователь не найден")
        void addPassportToUser_whenUserNotExist_shouldThrowException() {
            PassportRequestDto requestDto = PassportRequestDtoUtil.getValidDto();

            when(userRepository.findById(ConstUtil.USER_ID))
                .thenReturn(Optional.empty());

            assertThrows(UserNotFoundException.class,
                () -> userService.addPassportToUser(ConstUtil.USER_ID, requestDto));

            verify(userRepository, times(1)).findById(ConstUtil.USER_ID);
            verifyNoMoreInteractions(userRepository);
            verifyNoInteractions(passportRepository, passportMapper);
        }
    }

    @Nested
    @DisplayName("Тесты для работы с адресами пользователя")
    class AddressTests {

        private Individual user;
        private UpdateAddressesForIndividualRequestDto validRequest;
        private AddressResponseDto addressResponse;

        @BeforeEach
        void setUp() {
            user = (Individual) UserUtil.getIndividualUser();
            validRequest = UpdateAddressesForIndividualRequestDtoUtil.getValidDto();
            addressResponse = AddressResponseDtoUtil.getValidAddress();
        }

        @Test
        @DisplayName("Обновление адресов: успешная замена существующих адресов")
        void updateAddresses_shouldReplaceExistingAddresses() {
            user.setAddressRegistration(new Address());
            user.setAddressPost(new Address());

            when(individualRepository.findById(user.getId())).thenReturn(Optional.of(user));
            when(addressService.addAddress(any())).thenReturn(addressResponse);

            UpdateAddressesForIndividualResponseDto response =
                userService.addAddressToIndividual(user.getId(), validRequest);

            assertNotNull(response);
            verify(addressService, times(2)).deleteAddress(any());
            verify(addressService, times(2)).addAddress(any());
            verify(userRepository).save(user);
        }

        @Test
        @DisplayName("Обновление адресов: ошибка при отсутствии пользователя")
        void updateAddresses_whenUserNotFound_shouldThrowException() {
            when(individualRepository.findById(user.getId())).thenReturn(Optional.empty());

            UserNotFoundException exception = assertThrows(UserNotFoundException.class,
                () -> userService.addAddressToIndividual(user.getId(), validRequest));

            assertEquals(ConstUtil.NOT_FOUND_USER, exception.getMessage());
            assertEquals(HttpStatus.NOT_FOUND, exception.getStatus());
            verifyNoInteractions(addressService);
            verifyNoInteractions(userRepository);
        }

        @Test
        @DisplayName("Тест обновление адреса проживания пользователю: успешное обновление адреса")
        void updatePostAddressToIndividual_shouldUpdatePostAddressesForUserAndReturnMessage() {
            user = (Individual) UserUtil.getIndividualUser();
            UpdatePostAddressForIndividualRequestDto requestDto =
                UpdateAddressForIndividualRequestDtoUtil.getValidPostDto();

            AddressResponseDto postAddress = AddressResponseDtoUtil.getValidAddress();

            when(individualRepository.findById(user.getId())).thenReturn(Optional.of(user));
            when(userRepository.save(any(User.class))).thenReturn(user);
            when(addressService.updateAddress(requestDto.addressPost())).thenReturn(postAddress);

            UpdatePostAddressForIndividualResponseDto response = userService.updatePostAddressForIndividual(
                user.getId(), postAddress.id(), requestDto);

            assertNotNull(response);

            verify(addressService, times(1)).updateAddress(requestDto.addressPost());
            verify(userRepository, times(1)).save(user);
        }

        @Test
        @DisplayName("Тест обновление адреса проживания пользователю: ошибка, если пользователь не найден")
        void updatePostAddressToIndividual_whenUserNotExist_shouldThrowException() {
            user = (Individual) UserUtil.getIndividualUser();
            UpdatePostAddressForIndividualRequestDto requestDto =
                UpdateAddressForIndividualRequestDtoUtil.getValidPostDto();

            AddressResponseDto postAddress = AddressResponseDtoUtil.getValidAddress();

            when(individualRepository.findById(user.getId())).thenReturn(Optional.empty());

            UserNotFoundException response = assertThrows(UserNotFoundException.class,
                () -> userService.updatePostAddressForIndividual(user.getId(), postAddress.id(),
                    requestDto));

            assertNotNull(ConstUtil.NOT_FOUND_USER, response.getMessage());
            assertEquals(HttpStatus.NOT_FOUND, response.getStatus());

            verify(addressService, never()).updateAddress(requestDto.addressPost());
            verify(userRepository, never()).save(user);
        }
    }

    @Nested
    @DisplayName("Тесты для удаления пользователей")
    class DeleteUserTests {

        @Test
        @DisplayName("Тест успешное удаление пользователя из Keycloak и БД по его id")
        void deleteUserByIdSuccess() {
            User user = UserUtil.getIndividualUser();
            user.setKeycloakId(ConstUtil.KEYCLOAK_ID);
            when(userRepository.findById(user.getId())).thenReturn(Optional.of(user));

            userService.deleteUser(user.getId());

            verify(keycloakService).deleteKeycloakUser(user.getKeycloakId().toString());
            verify(userRepository).deleteById(user.getId());
        }

        @Test
        @DisplayName("Тест бросает исключение, если при удалении по id пользователь не найден")
        void deleteUserByIdIfUserNotFound() {
            when(userRepository.findById(any())).thenReturn(Optional.empty());

            assertThrows(NotFoundException.class, () -> userService.deleteUser(ConstUtil.USER_ID));

            verifyNoInteractions(keycloakService);
            verify(userRepository, never()).deleteById(any());
        }
    }

    @Nested
    @DisplayName("BlockStrategyFactory — применение стратегий блокировки через BlockContext")
    class BlockStrategyApplicationTests {

        private BlockStrategyFactory strategyFactory;
        private RedisTemplate redisTemplate;

        @BeforeEach
        void init() {
            redisTemplate = mock(RedisTemplate.class);
            userRepository = mock(UserRepository.class);

            BlockStrategyImplBlock block = new BlockStrategyImplBlock(redisTemplate,
                userRepository);
            BlockStrategyImplUnblock unblock = new BlockStrategyImplUnblock(redisTemplate,
                userRepository);
            BlockStrategyImplAutoUnblock autoUnblock = new BlockStrategyImplAutoUnblock(
                redisTemplate,
                userRepository);

            strategyFactory = new BlockStrategyFactory(block, unblock, autoUnblock);

        }

        @ParameterizedTest(name = "Status={0}, blockTime={1}, shouldSave={2}, shouldBeNull={3}")
        @DisplayName("Применяет стратегию блокировки: устанавливает или сбрасывает blockTime,"
                     + " сохраняет пользователя при необходимости")
        @MethodSource("provideStrategyScenarios")
        void shouldApplyCorrectStrategy(BlockStatus status, LocalDateTime blockTime,
            boolean shouldSave, boolean shouldBeNull) {

            BlockContextUtil.Result result = BlockContextUtil.createUserWithContext(blockTime);
            BlockContext ctx = result.context();

            if (status == null) {
                InvalidLockStatusException ex = assertThrows(InvalidLockStatusException.class, () ->
                    strategyFactory.getStrategy(null).apply(ctx)
                );
                assertEquals(HttpStatus.BAD_REQUEST, ex.getStatus());
                assertEquals(ConstantsUtil.INVALID_LOCK_STATUS, ex.getMessage());
                return;
            }

            strategyFactory.getStrategy(status).apply(ctx);

            if (shouldBeNull) {
                assertNull(result.user().getBlockTime(), "Ожидалось, что blockTime будет сброшен");
            } else {
                assertNotNull(result.user().getBlockTime(),
                    "Ожидалось, что blockTime будет установлен");
            }

            if (shouldSave) {
                verify(userRepository).save(result.user());
            } else {
                verify(userRepository, never()).save(result.user());
            }
        }

        private static Stream<Arguments> provideStrategyScenarios() {
            return Stream.of(
                Arguments.of(BlockStatus.BLOCK, LocalDateTime.now(), false, false),
                Arguments.of(BlockStatus.UNBLOCK, LocalDateTime.now(), true, true),
                Arguments.of(BlockStatus.UNBLOCK, null, false, true),
                Arguments.of(BlockStatus.AUTO_UNBLOCK, LocalDateTime.now().minusMonths(2), true,
                    true),
                Arguments.of(BlockStatus.AUTO_UNBLOCK, LocalDateTime.now().minusDays(5), false,
                    false),
                Arguments.of(null, null, false, false)
            );
        }
    }
}
