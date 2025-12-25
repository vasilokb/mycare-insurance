package ru.astondevs.mycare.service.impl;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertNotNull;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;
import static org.mockito.ArgumentMatchers.any;
import static org.mockito.Mockito.never;
import static org.mockito.Mockito.times;
import static org.mockito.Mockito.verify;
import static org.mockito.Mockito.when;
import static ru.astondevs.mycare.util.ConstantsUtil.EMPLOYEE_NOT_FOUND_BY_ID;
import static ru.astondevs.mycare.util.ConstantsUtil.EXCEPTION_MESSAGE_PATTERN;

import java.text.MessageFormat;
import java.util.Optional;
import java.util.UUID;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;
import ru.astondevs.mycare.exception.general.EmployeeNotFoundException;
import ru.astondevs.mycare.model.entity.ContactNumber;
import ru.astondevs.mycare.model.entity.Employee;
import ru.astondevs.mycare.model.enums.NumberType;
import ru.astondevs.mycare.repository.ContactNumberRepository;
import ru.astondevs.mycare.repository.EmployeeRepository;
import util.UuidCreator;

/**
 * Тесты для {@link ContactNumberServiceImpl}
 */
@ExtendWith(MockitoExtension.class)
class ContactNumberServiceImplTest {

    @Mock
    private ContactNumberRepository contactNumberRepository;

    @Mock
    private EmployeeRepository employeeRepository;

    @InjectMocks
    private ContactNumberServiceImpl contactNumberService;

    @Test
    void isPhoneExists_PhoneExistsReturnTrue() {
        String phoneNumber = "+79991234567";
        when(contactNumberRepository.existsByNumber(phoneNumber)).thenReturn(true);

        boolean result = contactNumberService.isPhoneExists(phoneNumber);

        assertTrue(result);
        verify(contactNumberRepository, times(1)).existsByNumber(phoneNumber);
    }

    @Test
    void isPhoneExists_PhoneNotExistsReturnFalse() {
        String phoneNumber = "+79991234567";
        when(contactNumberRepository.existsByNumber(phoneNumber)).thenReturn(false);

        boolean result = contactNumberService.isPhoneExists(phoneNumber);

        assertFalse(result);
        verify(contactNumberRepository, times(1)).existsByNumber(phoneNumber);
    }

    @Test
    void createContactNumber_CreateAndReturnContactNumber() {
        String phoneNumber = "+79991234567";
        UUID employeeId = UuidCreator.timeBasedRandomUUID();

        Employee employee = Employee.builder()
            .id(employeeId)
            .build();

        ContactNumber expectedContactNumber = ContactNumber.builder()
            .employee(employee)
            .number(phoneNumber)
            .numberType(NumberType.PERSONAL_PHONE)
            .isPrimary(true)
            .build();

        when(employeeRepository.findById(employeeId)).thenReturn(Optional.of(employee));
        when(contactNumberRepository.save(any(ContactNumber.class))).thenReturn(
            expectedContactNumber);

        ContactNumber result = contactNumberService.createContactNumber(phoneNumber, employeeId);

        assertNotNull(result);
        assertEquals(phoneNumber, result.getNumber());
        assertEquals(NumberType.PERSONAL_PHONE, result.getNumberType());
        assertTrue(result.isPrimary());
        assertEquals(employee, result.getEmployee());

        verify(employeeRepository, times(1)).findById(employeeId);
        verify(contactNumberRepository, times(1)).save(any(ContactNumber.class));
    }

    @Test
    void createContactNumber_EmployeeNotFoundException() {
        String phoneNumber = "+79991234567";
        UUID employeeId = UuidCreator.timeBasedRandomUUID();

        String expectedMessage = MessageFormat.format(EXCEPTION_MESSAGE_PATTERN,
            EMPLOYEE_NOT_FOUND_BY_ID, employeeId);
        when(employeeRepository.findById(employeeId)).thenReturn(Optional.empty());

        EmployeeNotFoundException exception = assertThrows(
            EmployeeNotFoundException.class,
            () -> contactNumberService.createContactNumber(phoneNumber, employeeId)
        );

        assertEquals(expectedMessage, exception.getMessage());
        verify(employeeRepository, times(1)).findById(employeeId);
        verify(contactNumberRepository, never()).save(any(ContactNumber.class));
    }

    @Test
    void createContactNumber_EmployeeExistsWithCorrectParameters() {
        String phoneNumber = "+79991234567";
        UUID employeeId = UuidCreator.timeBasedRandomUUID();

        Employee employee = Employee.builder()
            .id(employeeId)
            .build();

        when(employeeRepository.findById(employeeId)).thenReturn(Optional.of(employee));
        when(contactNumberRepository.save(any(ContactNumber.class))).thenAnswer(invocation -> {
            ContactNumber contactNumber = invocation.getArgument(0);
            return contactNumber;
        });

        ContactNumber result = contactNumberService.createContactNumber(phoneNumber, employeeId);

        verify(contactNumberRepository, times(1)).save(any(ContactNumber.class));

        assertEquals(phoneNumber, result.getNumber());
        assertEquals(NumberType.PERSONAL_PHONE, result.getNumberType());
        assertTrue(result.isPrimary());
        assertEquals(employee, result.getEmployee());
    }

    @Test
    void createContactNumber_WithDifferentPhoneFormats() {
        String[] phoneNumbers = {"+79991234567", "89991234567", "+7 (999) 123-45-67"};
        UUID employeeId = UuidCreator.timeBasedRandomUUID();

        Employee employee = Employee.builder()
            .id(employeeId)
            .build();

        when(employeeRepository.findById(employeeId)).thenReturn(Optional.of(employee));
        when(contactNumberRepository.save(any(ContactNumber.class))).thenAnswer(invocation ->
            invocation.getArgument(0));

        for (String phoneNumber : phoneNumbers) {
            ContactNumber result = contactNumberService.createContactNumber(phoneNumber,
                employeeId);

            assertEquals(phoneNumber, result.getNumber());
            assertEquals(NumberType.PERSONAL_PHONE, result.getNumberType());
            assertTrue(result.isPrimary());
            assertEquals(employee, result.getEmployee());
        }

        verify(employeeRepository, times(phoneNumbers.length)).findById(employeeId);
        verify(contactNumberRepository, times(phoneNumbers.length)).save(any(ContactNumber.class));
    }
}