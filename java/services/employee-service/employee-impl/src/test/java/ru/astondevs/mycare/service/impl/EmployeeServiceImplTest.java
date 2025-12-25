package ru.astondevs.mycare.service.impl;

import static org.junit.Assert.assertSame;
import static org.junit.Assert.assertThrows;
import static org.junit.Assert.assertTrue;
import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertNotNull;
import static org.mockito.ArgumentMatchers.any;
import static org.mockito.Mockito.mock;
import static org.mockito.Mockito.mockStatic;
import static org.mockito.Mockito.never;
import static org.mockito.Mockito.times;
import static org.mockito.Mockito.verify;
import static org.mockito.Mockito.verifyNoInteractions;
import static org.mockito.Mockito.when;

import java.text.MessageFormat;
import java.time.LocalDate;
import java.time.LocalDateTime;
import java.util.List;
import java.util.Optional;
import java.util.UUID;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.MockedStatic;
import org.mockito.junit.jupiter.MockitoExtension;
import ru.astondevs.mycare.dto.auth.response.EmployeeInfoResponseDto;
import ru.astondevs.mycare.dto.employee.response.BaseEmployeeDto;
import ru.astondevs.mycare.dto.employee.response.EmployeeDto;
import ru.astondevs.mycare.dto.employee.response.EmployeeProfileDto;
import ru.astondevs.mycare.exception.auth.InvalidKeycloakIdException;
import ru.astondevs.mycare.exception.general.EmployeeNotFoundException;
import ru.astondevs.mycare.mapper.EmployeeMapper;
import ru.astondevs.mycare.model.entity.ContactNumber;
import ru.astondevs.mycare.model.entity.Employee;
import ru.astondevs.mycare.model.enums.EmployeeRole;
import ru.astondevs.mycare.model.enums.Gender;
import ru.astondevs.mycare.model.enums.OperatingMode;
import ru.astondevs.mycare.model.enums.Status;
import ru.astondevs.mycare.repository.ContactNumberRepository;
import ru.astondevs.mycare.repository.DepartmentRepository;
import ru.astondevs.mycare.repository.EmployeeRepository;
import ru.astondevs.mycare.security.model.CurrentUser;
import ru.astondevs.mycare.security.utils.SecurityUtils;
import ru.astondevs.mycare.service.employee.impl.EmployeeServiceImpl;
import ru.astondevs.mycare.service.impl.utils.dto.PersonalInformationBlockDtoTestData;
import ru.astondevs.mycare.util.ConstantsUtil;
import util.UuidCreator;

@ExtendWith(MockitoExtension.class)
class EmployeeServiceImplTest {

    @Mock
    private EmployeeRepository employeeRepository;

    @Mock
    private ContactNumberRepository contactNumberRepository;

    @Mock
    private DepartmentRepository departmentRepository;

    @Mock
    private EmployeeMapper employeeMapper;

    @InjectMocks
    private EmployeeServiceImpl employeeService;

    private static final String EXCEPTION_MESSAGE_PATTERN = "{0}: {1}";
    private static final UUID TEST_UUID = UuidCreator.timeBasedRandomUUID();
    private static final String TEST_PHONE = "+1234567890";

    private static final UUID USER_ID = UuidCreator.timeBasedRandomUUID();

    @Test
    void getAllPersonalInformation_validEmployee_returnsResponse() {
        Employee emp = PersonalInformationBlockDtoTestData.buildValidEmployee(USER_ID);
        when(employeeRepository.findById(USER_ID)).thenReturn(Optional.of(emp));
        when(employeeMapper.toPersonalInformationBlockDto(emp))
            .thenReturn(PersonalInformationBlockDtoTestData.validDto());

        try (MockedStatic<SecurityUtils> utils = mockSecurityUtils()) {
            var response = employeeService.getAllPersonalInformation();
            assertEquals(PersonalInformationBlockDtoTestData.validDto(), response);
        }
    }

    @Test
    void getAllPersonalInformation_employeeNotFound_throwsException() {
        when(employeeRepository.findById(USER_ID)).thenReturn(Optional.empty());

        try (MockedStatic<SecurityUtils> utils = mockSecurityUtils()) {
            assertThrows(EmployeeNotFoundException.class,
                () -> employeeService.getAllPersonalInformation());
        }
    }

    @Test
    void getAllPersonalInformation_noCurrentUser_throwsIllegalStateException() {

        try (var ignored = mockStatic(SecurityUtils.class)) {
            ignored.when(SecurityUtils::getCurrentUser)
                .thenThrow(new IllegalStateException(ConstantsUtil.USER_IS_NOT_AUTHENTICATED));

            IllegalStateException exception = assertThrows(
                IllegalStateException.class,
                () -> employeeService.getAllPersonalInformation()
            );

            assertEquals(ConstantsUtil.USER_IS_NOT_AUTHENTICATED, exception.getMessage());
        }
    }

    @Test
    void getEmployeeProfile_whenEmployeeExists() {
        UUID userId = UuidCreator.timeBasedRandomUUID();

        Employee employee = new Employee();
        EmployeeProfileDto dto = new EmployeeProfileDto(null, null, null, null, null, null);

        CurrentUser currentUser = mock(CurrentUser.class);
        when(currentUser.userId()).thenReturn(userId);

        try (MockedStatic<SecurityUtils> utilities = mockStatic(SecurityUtils.class)) {
            utilities.when(SecurityUtils::getCurrentUser).thenReturn(currentUser);

            when(employeeRepository.findProfileDataByEmployeeId(userId)).thenReturn(
                Optional.of(employee));
            when(employeeMapper.employeeToEmployeeProfileDto(employee)).thenReturn(dto);

            EmployeeProfileDto actual = employeeService.getEmployeeProfile();

            assertSame(dto, actual);
            verify(employeeRepository, times(1)).findProfileDataByEmployeeId(userId);
            verify(employeeMapper, times(1)).employeeToEmployeeProfileDto(employee);
        }
    }

    @Test
    void getEmployeeProfile_whenEmployeeNotFound() {
        UUID userId = UuidCreator.timeBasedRandomUUID();

        CurrentUser currentUser = mock(CurrentUser.class);
        when(currentUser.userId()).thenReturn(userId);

        try (MockedStatic<SecurityUtils> utilities = mockStatic(SecurityUtils.class)) {
            utilities.when(SecurityUtils::getCurrentUser).thenReturn(currentUser);

            when(employeeRepository.findProfileDataByEmployeeId(userId)).thenReturn(
                Optional.empty());

            EmployeeNotFoundException ex = assertThrows(
                EmployeeNotFoundException.class,
                () -> employeeService.getEmployeeProfile()
            );

            assertTrue(ex.getMessage().contains(userId.toString()));

            verify(employeeRepository, times(1)).findProfileDataByEmployeeId(userId);
            verifyNoInteractions(employeeMapper);
        }
    }


    private MockedStatic<SecurityUtils> mockSecurityUtils() {
        MockedStatic<SecurityUtils> mocked = mockStatic(SecurityUtils.class);
        mocked.when(SecurityUtils::getCurrentUser)
            .thenReturn(PersonalInformationBlockDtoTestData.buildMockCurrentUser(
                EmployeeServiceImplTest.USER_ID));
        return mocked;
    }

    @Test
    void getIdByKeycloakId_ReturnEmployeeDto() {
        UUID keycloakId = TEST_UUID;
        Employee employee = new Employee();
        EmployeeDto expectedDto = new EmployeeDto(null, null, null);

        when(employeeRepository.findByKeycloakId(keycloakId))
            .thenReturn(Optional.of(employee));
        when(employeeMapper.employeeToDto(employee))
            .thenReturn(expectedDto);

        EmployeeDto result = employeeService.getIdByKeycloakId(keycloakId);

        assertNotNull(result);
        assertEquals(expectedDto, result);
        verify(employeeRepository).findByKeycloakId(keycloakId);
        verify(employeeMapper).employeeToDto(employee);
    }

    @Test
    void getIdByKeycloakId_EmployeeNotFoundException() {
        UUID keycloakId = TEST_UUID;

        when(employeeRepository.findByKeycloakId(keycloakId))
            .thenReturn(Optional.empty());

        EmployeeNotFoundException exception = assertThrows(
            EmployeeNotFoundException.class,
            () -> employeeService.getIdByKeycloakId(keycloakId)
        );

        String expectedMessage = MessageFormat.format(EXCEPTION_MESSAGE_PATTERN,
            ConstantsUtil.EMPLOYEE_NOT_FOUND_BY_KEYCLOAK_ID, keycloakId);
        assertEquals(expectedMessage, exception.getMessage());
        verify(employeeRepository).findByKeycloakId(keycloakId);
        verify(employeeMapper, never()).employeeToDto(any());
    }

    @Test
    void getAllEmployees_ReturnListOfBaseEmployeeDto() {
        Employee employee1 = new Employee();
        Employee employee2 = new Employee();
        BaseEmployeeDto dto1 = new BaseEmployeeDto(null, null, null, null, null, null, null, null,
            null, null, null, null, null, null, null, null, null, null);
        BaseEmployeeDto dto2 = new BaseEmployeeDto(null, null, null, null, null, null, null, null,
            null, null, null, null, null, null, null, null, null, null);
        List<Employee> employees = List.of(employee1, employee2);

        when(employeeRepository.findAll()).thenReturn(employees);
        when(employeeMapper.toDto(employee1)).thenReturn(dto1);
        when(employeeMapper.toDto(employee2)).thenReturn(dto2);

        List<BaseEmployeeDto> result = employeeService.getAllEmployees();

        assertNotNull(result);
        assertEquals(2, result.size());
        assertTrue(result.contains(dto1));
        assertTrue(result.contains(dto2));
        verify(employeeRepository).findAll();
        verify(employeeMapper, times(2)).toDto(any(Employee.class));
    }

    @Test
    void getAllEmployees_ReturnEmptyList() {
        when(employeeRepository.findAll()).thenReturn(List.of());

        List<BaseEmployeeDto> result = employeeService.getAllEmployees();

        assertNotNull(result);
        assertTrue(result.isEmpty());
        verify(employeeRepository).findAll();
        verify(employeeMapper, never()).toDto(any());
    }

    @Test
    void getById_ReturnBaseEmployeeDto() {
        UUID employeeId = TEST_UUID;
        Employee employee = new Employee();
        BaseEmployeeDto expectedDto = new BaseEmployeeDto(null, null, null, null, null, null, null,
            null, null, null, null, null, null, null, null, null, null, null);

        when(employeeRepository.findById(employeeId))
            .thenReturn(Optional.of(employee));
        when(employeeMapper.toDto(employee))
            .thenReturn(expectedDto);

        BaseEmployeeDto result = employeeService.getById(employeeId);

        assertNotNull(result);
        assertEquals(expectedDto, result);
        verify(employeeRepository).findById(employeeId);
        verify(employeeMapper).toDto(employee);
    }

    @Test
    void getById_EmployeeNotFoundException() {
        UUID employeeId = TEST_UUID;

        when(employeeRepository.findById(employeeId))
            .thenReturn(Optional.empty());

        EmployeeNotFoundException exception = assertThrows(
            EmployeeNotFoundException.class,
            () -> employeeService.getById(employeeId)
        );

        String expectedMessage = MessageFormat.format(EXCEPTION_MESSAGE_PATTERN,
            ConstantsUtil.EMPLOYEE_NOT_FOUND_BY_KEYCLOAK_ID, employeeId);
        assertEquals(expectedMessage, exception.getMessage());
        verify(employeeRepository).findById(employeeId);
        verify(employeeMapper, never()).toDto(any());
    }

    @Test
    void getByPhone_ReturnBaseEmployeeDto() {
        String phoneNumber = TEST_PHONE;
        ContactNumber contactNumber = new ContactNumber();
        Employee employee = new Employee();
        BaseEmployeeDto expectedDto = new BaseEmployeeDto(null, null, null, null, null, null, null, null,
            null, null, null, null, null, null, null, null, null, null);

        contactNumber.setEmployee(employee);
        when(contactNumberRepository.findByNumber(phoneNumber))
            .thenReturn(Optional.of(contactNumber));
        when(employeeMapper.toDto(employee))
            .thenReturn(expectedDto);

        BaseEmployeeDto result = employeeService.getByPhone(phoneNumber);

        assertNotNull(result);
        assertEquals(expectedDto, result);
        verify(contactNumberRepository).findByNumber(phoneNumber);
        verify(employeeMapper).toDto(employee);
    }

    @Test
    void getByPhone_ContactNumberNotFoundException() {
        String phoneNumber = TEST_PHONE;

        when(contactNumberRepository.findByNumber(phoneNumber))
            .thenReturn(Optional.empty());

        EmployeeNotFoundException exception = assertThrows(
            EmployeeNotFoundException.class,
            () -> employeeService.getByPhone(phoneNumber)
        );

        String expectedMessage = MessageFormat.format(EXCEPTION_MESSAGE_PATTERN,
            ConstantsUtil.EMPLOYEE_NOT_FOUND_BY_PHONE, phoneNumber);
        assertEquals(expectedMessage, exception.getMessage());
        verify(contactNumberRepository).findByNumber(phoneNumber);
        verify(employeeMapper, never()).toDto(any());
    }

    @Test
    void createEmployeeIfNotExists_ReturnExistingEmployee() {
        UUID keycloakId = UuidCreator.timeBasedRandomUUID();
        String keycloakIdString = keycloakId.toString();

        EmployeeInfoResponseDto employeeInfoDto = EmployeeInfoResponseDto.builder()
            .id(keycloakIdString)
            .name("Иван Петров")
            .firstName("Иван")
            .lastName("Петров")
            .email("ivan.petrov@example.com")
            .username("ivan.petrov")
            .isVerified(true)
            .roles(List.of("EMPLOYEE"))
            .build();

        Employee existingEmployee = new Employee();
        existingEmployee.setId(UUID.fromString("550e8400-e29b-41d4-a716-446655440000"));
        existingEmployee.setKeycloakId(keycloakId);

        BaseEmployeeDto expectedDto = new BaseEmployeeDto(
            UUID.fromString("550e8400-e29b-41d4-a716-446655440000"),
            UUID.fromString("8f14e45f-e29b-41d4-a716-446655440001"),
            EmployeeRole.INSURANCE_SPECIALIST_CC,
            LocalDateTime.parse("2025-09-17T15:20:30"), LocalDateTime.parse("2025-09-17T16:45:00"),
            UUID.fromString("123e4567-e89b-12d3-a456-426614174000"),
            "ivan.petrov@example.com", "ivan.petrov@example.com", "Иван", "Петров", "Иванович", Gender.MALE,
            LocalDate.parse("1990-05-15"),
            "INSURANCE", "Специалист по работе с физ.лицами", "Отделение по страховым выплатам",
            Status.ACTIVE, OperatingMode.HYBRID);

        when(employeeRepository.findByKeycloakId(keycloakId))
            .thenReturn(Optional.of(existingEmployee));
        when(employeeMapper.toDto(existingEmployee))
            .thenReturn(expectedDto);

        BaseEmployeeDto result = employeeService.createEmployeeIfNotExists(employeeInfoDto);

        assertNotNull(result);
        assertEquals(expectedDto, result);
        verify(employeeRepository, times(1)).findByKeycloakId(keycloakId);
        verify(employeeMapper, times(1)).toDto(existingEmployee);
        verify(employeeRepository, never()).save(any(Employee.class));
        verify(employeeMapper, never()).dtoToEmployee(any(EmployeeInfoResponseDto.class));
    }

    @Test
    void createEmployeeIfNotExists_InvalidKeycloakIdException() {
        String invalidKeycloakId = "invalid-uuid";

        EmployeeInfoResponseDto employeeInfoDto = EmployeeInfoResponseDto.builder()
            .id(invalidKeycloakId)
            .name("Иван Петров")
            .firstName("Иван")
            .lastName("Петров")
            .email("ivan.petrov@example.com")
            .username("ivan.petrov")
            .isVerified(true)
            .roles(List.of("EMPLOYEE"))
            .build();

        InvalidKeycloakIdException exception = assertThrows(
            InvalidKeycloakIdException.class,
            () -> employeeService.createEmployeeIfNotExists(employeeInfoDto)
        );

        assertEquals(ConstantsUtil.BAD_UUID_KEYCLOAK, exception.getMessage());
        assertEquals(invalidKeycloakId, exception.getInvalidValue());

        verify(employeeRepository, never()).findByKeycloakId(any(UUID.class));
        verify(employeeMapper, never()).dtoToEmployee(any(EmployeeInfoResponseDto.class));
        verify(employeeRepository, never()).save(any(Employee.class));
        verify(employeeMapper, never()).toDto(any(Employee.class));
    }

    @Test
    void createEmployeeIfNotExists_EmptyKeycloakIdException() {
        EmployeeInfoResponseDto employeeInfoDto = EmployeeInfoResponseDto.builder()
            .id("")
            .name("Иван Петров")
            .firstName("Иван")
            .lastName("Петров")
            .email("ivan.petrov@example.com")
            .username("ivan.petrov")
            .isVerified(true)
            .roles(List.of("EMPLOYEE"))
            .build();

        InvalidKeycloakIdException exception = assertThrows(
            InvalidKeycloakIdException.class,
            () -> employeeService.createEmployeeIfNotExists(employeeInfoDto)
        );
        assertEquals(ConstantsUtil.BAD_UUID_KEYCLOAK, exception.getMessage());
        assertEquals("", exception.getInvalidValue());

        verify(employeeRepository, never()).findByKeycloakId(any(UUID.class));
        verify(employeeMapper, never()).dtoToEmployee(any(EmployeeInfoResponseDto.class));
        verify(employeeRepository, never()).save(any(Employee.class));
        verify(employeeMapper, never()).toDto(any(Employee.class));
    }
}
