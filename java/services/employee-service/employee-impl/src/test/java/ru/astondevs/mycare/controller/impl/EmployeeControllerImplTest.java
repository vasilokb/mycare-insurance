package ru.astondevs.mycare.controller.impl;

import static org.junit.jupiter.api.Assertions.assertDoesNotThrow;
import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertNotNull;
import static org.junit.jupiter.api.Assertions.assertSame;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;
import static org.mockito.Mockito.doNothing;
import static org.mockito.Mockito.times;
import static org.mockito.Mockito.verify;
import static org.mockito.Mockito.when;

import java.util.List;
import java.util.UUID;
import org.junit.jupiter.api.BeforeAll;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;
import org.springframework.http.HttpStatus;
import org.springframework.web.server.ResponseStatusException;
import ru.astondevs.mycare.dto.address.request.UpdateAddressesForEmployeeRequestDto;
import ru.astondevs.mycare.dto.address.response.UpdateAddressesForEmployeeResponseDto;
import ru.astondevs.mycare.dto.employee.response.BaseEmployeeDto;
import ru.astondevs.mycare.dto.employee.response.EmployeeDto;
import ru.astondevs.mycare.dto.employee.response.EmployeeProfileDto;
import ru.astondevs.mycare.dto.employee.response.PersonalInformationBlockDto;
import ru.astondevs.mycare.dto.passport.request.PassportRequestDto;
import ru.astondevs.mycare.dto.passport.request.PassportUpdateRequestDto;
import ru.astondevs.mycare.dto.passport.response.PassportResponseDto;
import ru.astondevs.mycare.exception.general.EmployeeNotFoundException;
import ru.astondevs.mycare.service.employee.EmployeeService;
import ru.astondevs.mycare.util.ConstantsUtil;
import util.UuidCreator;

@ExtendWith(MockitoExtension.class)
class EmployeeControllerImplTest {

    @Mock
    private EmployeeService employeeService;

    @InjectMocks
    private EmployeeControllerImpl employeeController;

    private static final UUID testUuid = UuidCreator.timeBasedRandomUUID();
    private static final UUID testKeycloakId = UuidCreator.timeBasedRandomUUID();
    private static PersonalInformationBlockDto personalInformationBlockDto;
    private static EmployeeDto employeeDto;
    private static BaseEmployeeDto baseEmployeeDto;
    private static EmployeeProfileDto employeeProfileDto;
    private static PassportRequestDto passportRequestDto;
    private static PassportResponseDto passportResponseDto;
    private static UpdateAddressesForEmployeeRequestDto updateAddressesRequestDto;
    private static UpdateAddressesForEmployeeResponseDto updateAddressesResponseDto;
    private static PassportUpdateRequestDto passportUpdateRequestDto;

    @BeforeAll
    static void setUp() {
        personalInformationBlockDto = new PersonalInformationBlockDto(null, null,
            null, null);
        employeeDto = new EmployeeDto(null, null, null);
        employeeProfileDto = new EmployeeProfileDto(null, null,
            null, null, null, null);
        passportRequestDto = new PassportRequestDto("3453", "236234", null,
            null, null);
        baseEmployeeDto = new BaseEmployeeDto(null, null, null, null, null, null, null, null, null,
            null, null, null, null, null, null, null, null, null);
        passportResponseDto = new PassportResponseDto(null, null, null,
            null, null, null);
        updateAddressesRequestDto = new UpdateAddressesForEmployeeRequestDto(null,
            null);
        updateAddressesResponseDto = new UpdateAddressesForEmployeeResponseDto(
            null, null, null);
        passportUpdateRequestDto = new PassportUpdateRequestDto(UuidCreator.timeBasedRandomUUID(), passportRequestDto);
    }

    @Test
    @DisplayName("Должен успешно получить всю личную информацию")
    void getAllPersonalInformation_ReturnPersonalInformation() {
        when(employeeService.getAllPersonalInformation()).thenReturn(personalInformationBlockDto);

        PersonalInformationBlockDto result = employeeController.getAllPersonalInformation();

        assertNotNull(result);
        assertEquals(personalInformationBlockDto, result);
        verify(employeeService, times(1)).getAllPersonalInformation();
    }

    @Test
    @DisplayName("Должен успешно получить сотрудника по Keycloak ID")
    void getEmployeeByKeycloakId_ReturnEmployee() {
        when(employeeService.getIdByKeycloakId(testKeycloakId)).thenReturn(employeeDto);

        EmployeeDto result = employeeController.getEmployeeByKeycloakId(testKeycloakId);

        assertNotNull(result);
        assertEquals(employeeDto, result);
        verify(employeeService, times(1)).getIdByKeycloakId(testKeycloakId);
    }

    @Test
    @DisplayName("Должен успешно получить всех сотрудников")
    void getAllEmployees_ReturnEmployeeList() {
        List<BaseEmployeeDto> employeeList = List.of(baseEmployeeDto);
        when(employeeService.getAllEmployees()).thenReturn(employeeList);

        List<BaseEmployeeDto> result = employeeController.getAllEmployees();

        assertNotNull(result);
        assertEquals(1, result.size());
        assertEquals(baseEmployeeDto, result.get(0));
        verify(employeeService, times(1)).getAllEmployees();
    }

    @Test
    @DisplayName("Должен успешно получить профиль сотрудника")
    void getEmployeeProfile_ReturnEmployeeProfile() {
        when(employeeService.getEmployeeProfile()).thenReturn(employeeProfileDto);

        EmployeeProfileDto result = employeeController.getEmployeeProfile();

        assertNotNull(result);
        assertEquals(employeeProfileDto, result);
        verify(employeeService, times(1)).getEmployeeProfile();
    }

    @Test
    @DisplayName("Должен успешно получить сотрудника по ID")
    void getEmployeeById_ReturnEmployee() {
        when(employeeService.getById(testUuid)).thenReturn(baseEmployeeDto);

        BaseEmployeeDto result = employeeController.getEmployeeById(testUuid);

        assertNotNull(result);
        assertEquals(baseEmployeeDto, result);
        verify(employeeService, times(1)).getById(testUuid);
    }

    @Test
    @DisplayName("Должен успешно удалить сотрудника по ID")
    void deleteEmployeeById_CallService() {
        doNothing().when(employeeService).deleteEmployee(testUuid);

        assertDoesNotThrow(() -> employeeController.deleteEmployeeById(testUuid));
        verify(employeeService, times(1)).deleteEmployee(testUuid);
    }

    @Test
    @DisplayName("Должен успешно добавить паспорт сотруднику")
    void addPassportToEmployee_ReturnPassportResponse() {
        when(employeeService.addPassportToEmployee(testUuid, passportRequestDto))
            .thenReturn(passportResponseDto);

        PassportResponseDto result = employeeController.addPassportToEmployee(testUuid,
            passportRequestDto);

        assertNotNull(result);
        assertEquals(passportResponseDto, result);
        verify(employeeService, times(1)).addPassportToEmployee(testUuid, passportRequestDto);
    }

    @Test
    @DisplayName("Должен успешно добавить адреса сотруднику")
    void addAddressesToEmployee_ReturnAddressResponse() {
        when(employeeService.addAddressToEmployee(testUuid, updateAddressesRequestDto))
            .thenReturn(updateAddressesResponseDto);

        UpdateAddressesForEmployeeResponseDto result =
            employeeController.addAddressesToEmployee(testUuid, updateAddressesRequestDto);

        assertNotNull(result);
        assertEquals(updateAddressesResponseDto, result);
        verify(employeeService, times(1)).addAddressToEmployee(testUuid, updateAddressesRequestDto);
    }

    @Test
    @DisplayName("Должен успешно обновить паспорт сотрудника")
    void updateEmployeesPassport_ReturnPassportResponse() {
        when(employeeService.updateEmployeesPassport(passportUpdateRequestDto))
            .thenReturn(passportResponseDto);

        PassportResponseDto result = employeeController.updateEmployeesPassport(
            passportUpdateRequestDto);

        assertNotNull(result);
        assertEquals(passportResponseDto, result);
        verify(employeeService, times(1)).updateEmployeesPassport(passportUpdateRequestDto);
    }

    @Test
    @DisplayName("Должен корректно обработать случай, когда сотрудник не найден по Keycloak ID")
    void getEmployeeByKeycloakId_EmployeeNotFoundException() {
        when(employeeService.getIdByKeycloakId(testKeycloakId))
            .thenThrow(new ResponseStatusException(HttpStatus.NOT_FOUND, "Сотрудник не найден"));

        ResponseStatusException exception = assertThrows(ResponseStatusException.class,
            () -> employeeController.getEmployeeByKeycloakId(testKeycloakId));

        assertEquals(HttpStatus.NOT_FOUND, exception.getStatusCode());
        verify(employeeService, times(1)).getIdByKeycloakId(testKeycloakId);
    }

    @Test
    @DisplayName("Должен корректно обработать случай, когда сотрудник не найден по ID")
    void getEmployeeById_EmployeeNotFoundException() {
        when(employeeService.getById(testUuid))
            .thenThrow(new ResponseStatusException(HttpStatus.NOT_FOUND, "Сотрудник не найден"));

        ResponseStatusException exception = assertThrows(ResponseStatusException.class,
            () -> employeeController.getEmployeeById(testUuid));

        assertEquals(HttpStatus.NOT_FOUND, exception.getStatusCode());
        verify(employeeService, times(1)).getById(testUuid);
    }

    @Test
    @DisplayName("Должен корректно обработать случай, когда список сотрудников пуст")
    void getAllEmployees_NoEmployeesEmpty() {
        when(employeeService.getAllEmployees()).thenReturn(List.of());

        List<BaseEmployeeDto> result = employeeController.getAllEmployees();

        assertNotNull(result);
        assertTrue(result.isEmpty());
        verify(employeeService, times(1)).getAllEmployees();
    }

    @Test
    @DisplayName("Должен корректно обработать случай, когда сотрудник найден")
    void getEmployeeProfile_whenServiceReturnsDto() {
        EmployeeProfileDto dto = new EmployeeProfileDto(null, null,
            null, null, null, null);

        when(employeeService.getEmployeeProfile()).thenReturn(dto);

        EmployeeProfileDto actual = employeeController.getEmployeeProfile();

        assertSame(dto, actual);
        verify(employeeService, times(1)).getEmployeeProfile();
    }

    @Test
    @DisplayName("Должен корректно обработать случай, когда сотрудник не найден")
    void getEmployeeProfile_whenServiceException() {
        when(employeeService.getEmployeeProfile()).thenThrow(
            new EmployeeNotFoundException(ConstantsUtil.NOT_FOUND_EMPLOYEE));

        assertThrows(EmployeeNotFoundException.class,
            () -> employeeController.getEmployeeProfile());
        verify(employeeService, times(1)).getEmployeeProfile();
    }
}