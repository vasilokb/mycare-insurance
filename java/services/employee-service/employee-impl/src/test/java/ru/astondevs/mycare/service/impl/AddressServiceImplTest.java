package ru.astondevs.mycare.service.impl;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertNotNull;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.mockito.ArgumentMatchers.any;
import static org.mockito.ArgumentMatchers.argThat;
import static org.mockito.Mockito.never;
import static org.mockito.Mockito.verify;
import static org.mockito.Mockito.when;
import static ru.astondevs.mycare.util.ConstantsUtil.EXCEPTION_MESSAGE_PATTERN;

import java.text.MessageFormat;
import java.util.Optional;
import java.util.UUID;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;
import ru.astondevs.mycare.dto.address.request.UpdateAddressesForEmployeeRequestDto;
import ru.astondevs.mycare.dto.address.response.UpdateAddressesForEmployeeResponseDto;
import ru.astondevs.mycare.exception.general.EmployeeNotFoundException;
import ru.astondevs.mycare.mapper.AddressMapper;
import ru.astondevs.mycare.model.entity.Employee;
import ru.astondevs.mycare.model.entity.EmployeeAddress;
import ru.astondevs.mycare.repository.EmployeeAddressRepository;
import ru.astondevs.mycare.repository.EmployeeRepository;
import ru.astondevs.mycare.util.ConstantsUtil;
import util.UuidCreator;

@ExtendWith(MockitoExtension.class)
class AddressServiceImplTest {

    @Mock
    private EmployeeRepository employeeRepository;

    @Mock
    private EmployeeAddressRepository employeeAddressRepository;

    @Mock
    private AddressMapper addressMapper;

    @InjectMocks
    private AddressServiceImpl addressService;

    private UUID employeeId;
    private Employee employee;
    private UpdateAddressesForEmployeeRequestDto requestDto;
    private EmployeeAddress employeeAddress;
    private UpdateAddressesForEmployeeResponseDto responseDto;

    @BeforeEach
    void setUp() {
        employeeId = UuidCreator.timeBasedRandomUUID();
        employee = new Employee();
        employee.setId(employeeId);

        requestDto = new UpdateAddressesForEmployeeRequestDto(null, null);

        employeeAddress = new EmployeeAddress();
        employeeAddress.setEmployee(employee);

        responseDto = new UpdateAddressesForEmployeeResponseDto(null, null, null);
    }

    @Test
    void addAddressToEmployee_ReturnResponseDto() {
        when(employeeRepository.findById(employeeId)).thenReturn(Optional.of(employee));
        when(addressMapper.toEntity(requestDto)).thenReturn(employeeAddress);
        when(employeeAddressRepository.save(employeeAddress)).thenReturn(employeeAddress);
        when(addressMapper.toResponseDto(employeeAddress)).thenReturn(responseDto);

        UpdateAddressesForEmployeeResponseDto result = addressService.addAddressToEmployee(
            employeeId, requestDto);

        assertNotNull(result);
        assertEquals(responseDto, result);

        verify(employeeRepository).findById(employeeId);
        verify(addressMapper).toEntity(requestDto);
        verify(employeeAddressRepository).save(employeeAddress);
        verify(addressMapper).toResponseDto(employeeAddress);

        assertEquals(employee, employeeAddress.getEmployee());
    }

    @Test
    void addAddressToEmployee_EmployeeNotFoundException() {
        when(employeeRepository.findById(employeeId)).thenReturn(Optional.empty());

        EmployeeNotFoundException exception = assertThrows(
            EmployeeNotFoundException.class,
            () -> addressService.addAddressToEmployee(employeeId, requestDto)
        );

        String expectedMessage = MessageFormat.format(
            EXCEPTION_MESSAGE_PATTERN,
            ConstantsUtil.EMPLOYEE_NOT_FOUND_BY_ID,
            employeeId
        );

        assertEquals(expectedMessage, exception.getMessage());

        verify(employeeRepository).findById(employeeId);
        verify(addressMapper, never()).toEntity(any());
        verify(employeeAddressRepository, never()).save(any());
        verify(addressMapper, never()).toResponseDto(any());
    }

    @Test
    void addAddressToEmployee_SaveReturnsNull() {
        when(employeeRepository.findById(employeeId)).thenReturn(Optional.of(employee));
        when(addressMapper.toEntity(requestDto)).thenReturn(employeeAddress);
        when(employeeAddressRepository.save(employeeAddress)).thenReturn(null);
        when(addressMapper.toResponseDto(null)).thenReturn(responseDto);

        UpdateAddressesForEmployeeResponseDto result = addressService.addAddressToEmployee(
            employeeId, requestDto);

        assertNotNull(result);
        assertEquals(responseDto, result);

        verify(employeeRepository).findById(employeeId);
        verify(addressMapper).toEntity(requestDto);
        verify(employeeAddressRepository).save(employeeAddress);
        verify(addressMapper).toResponseDto(null);
    }

    @Test
    void addAddressToEmployee_EmployeeSetToAddress() {
        EmployeeAddress addressWithoutEmployee = new EmployeeAddress();

        when(employeeRepository.findById(employeeId)).thenReturn(Optional.of(employee));
        when(addressMapper.toEntity(requestDto)).thenReturn(addressWithoutEmployee);
        when(employeeAddressRepository.save(any(EmployeeAddress.class))).thenAnswer(
            invocation -> invocation.<EmployeeAddress>getArgument(0));
        when(addressMapper.toResponseDto(any(EmployeeAddress.class))).thenReturn(responseDto);

        UpdateAddressesForEmployeeResponseDto result = addressService.addAddressToEmployee(
            employeeId, requestDto);

        assertNotNull(result);

        verify(employeeAddressRepository).save(argThat(address ->
            address.getEmployee() == employee
        ));
    }
}