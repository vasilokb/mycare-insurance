package ru.astondevs.mycare.service.impl;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertNotNull;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.mockito.ArgumentMatchers.any;
import static org.mockito.Mockito.doThrow;
import static org.mockito.Mockito.never;
import static org.mockito.Mockito.verify;
import static org.mockito.Mockito.when;

import java.time.LocalDate;
import java.util.Optional;
import java.util.UUID;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;
import ru.astondevs.mycare.dto.passport.request.PassportRequestDto;
import ru.astondevs.mycare.dto.passport.request.PassportUpdateRequestDto;
import ru.astondevs.mycare.dto.passport.response.PassportResponseDto;
import ru.astondevs.mycare.exception.auth.PassportNotFoundException;
import ru.astondevs.mycare.exception.general.EmployeeNotFoundException;
import ru.astondevs.mycare.mapper.PassportMapper;
import ru.astondevs.mycare.model.entity.Employee;
import ru.astondevs.mycare.model.entity.EmployeePassport;
import ru.astondevs.mycare.repository.EmployeeRepository;
import ru.astondevs.mycare.repository.PassportRepository;
import util.UuidCreator;

@ExtendWith(MockitoExtension.class)
class PassportServiceImplTest {

    @Mock
    private EmployeeRepository employeeRepository;

    @Mock
    private PassportRepository passportRepository;

    @Mock
    private PassportMapper passportMapper;

    @InjectMocks
    private PassportServiceImpl passportService;

    private UUID employeeId;
    private Employee employee;
    private EmployeePassport employeePassport;
    private PassportRequestDto passportRequestDto;
    private PassportUpdateRequestDto passportUpdateRequestDto;
    private PassportResponseDto passportResponseDto;

    @BeforeEach
    void setUp() {
        employeeId = UuidCreator.timeBasedRandomUUID();
        employee = new Employee();
        employee.setId(employeeId);

        employeePassport = new EmployeePassport();
        employeePassport.setId(UuidCreator.timeBasedRandomUUID());
        employeePassport.setEmployee(employee);

        passportRequestDto = new PassportRequestDto(
            "1234",
            "567890",
            LocalDate.parse("1990-01-01"),
            LocalDate.parse("2020-01-01"),
            "ОУФМС России"
        );

        passportUpdateRequestDto = new PassportUpdateRequestDto(
            employeeId,
            passportRequestDto
        );

        passportResponseDto = new PassportResponseDto(
            employeePassport.getId(),
            "1234",
            "567890",
            LocalDate.parse("1990-01-01"),
            "ОУФМС России",
            LocalDate.parse("2020-01-01")
        );
    }

    @Test
    void addPassportToEmployee_ReturnPassportResponseDto() {
        when(employeeRepository.findById(employeeId)).thenReturn(Optional.of(employee));
        when(passportMapper.toEntity(passportRequestDto)).thenReturn(employeePassport);
        when(passportRepository.save(any(EmployeePassport.class))).thenReturn(employeePassport);
        when(passportMapper.toResponseDto(employeePassport)).thenReturn(passportResponseDto);

        PassportResponseDto result = passportService.addPassportToEmployee(employeeId,
            passportRequestDto);

        assertNotNull(result);
        assertEquals(passportResponseDto, result);
        verify(employeeRepository).findById(employeeId);
        verify(passportMapper).toEntity(passportRequestDto);
        verify(passportRepository).save(employeePassport);
        verify(passportMapper).toResponseDto(employeePassport);

        assertEquals(employee, employeePassport.getEmployee());
    }

    @Test
    void addPassportToEmployee_EmployeeNotFoundException() {
        when(employeeRepository.findById(employeeId)).thenReturn(Optional.empty());

        EmployeeNotFoundException exception = assertThrows(
            EmployeeNotFoundException.class,
            () -> passportService.addPassportToEmployee(employeeId, passportRequestDto)
        );

        assertNotNull(exception);
        verify(employeeRepository).findById(employeeId);
        verify(passportMapper, never()).toEntity(any());
        verify(passportRepository, never()).save(any());
        verify(passportMapper, never()).toResponseDto(any());
    }

    @Test
    void updatePassportToEmployee_ReturnUpdatedPassportResponseDto() {
        when(passportRepository.findByEmployeeId(employeeId)).thenReturn(
            Optional.of(employeePassport));
        when(passportRepository.save(employeePassport)).thenReturn(employeePassport);
        when(passportMapper.toResponseDto(employeePassport)).thenReturn(passportResponseDto);

        PassportResponseDto result = passportService.updatePassportToEmployee(
            passportUpdateRequestDto);

        assertNotNull(result);
        assertEquals(passportResponseDto, result);
        verify(passportRepository).findByEmployeeId(employeeId);
        verify(passportMapper).updateEntityFromDto(passportRequestDto, employeePassport);
        verify(passportRepository).save(employeePassport);
        verify(passportMapper).toResponseDto(employeePassport);
    }

    @Test
    void updatePassportToEmployee_PassportNotFoundException() {
        when(passportRepository.findByEmployeeId(employeeId)).thenReturn(Optional.empty());

        PassportNotFoundException exception = assertThrows(
            PassportNotFoundException.class,
            () -> passportService.updatePassportToEmployee(passportUpdateRequestDto)
        );

        assertNotNull(exception);
        verify(passportRepository).findByEmployeeId(employeeId);
        verify(passportMapper, never()).updateEntityFromDto(any(), any());
        verify(passportRepository, never()).save(any());
        verify(passportMapper, never()).toResponseDto(any());
    }

    @Test
    void updatePassportToEmployee_NullPointerException() {
        assertThrows(
            NullPointerException.class,
            () -> passportService.updatePassportToEmployee(new PassportUpdateRequestDto(null, null))
        );
    }

    @Test
    void addPassportToEmployee_NullPointerException() {
        when(employeeRepository.findById(employeeId)).thenReturn(Optional.of(employee));

        assertThrows(
            NullPointerException.class,
            () -> passportService.addPassportToEmployee(employeeId, null)
        );
    }

    @Test
    void addPassportToEmployee_EmployeeNullException() {
        assertThrows(
            EmployeeNotFoundException.class,
            () -> passportService.addPassportToEmployee(null, passportRequestDto)
        );
    }

    @Test
    void updatePassportToEmployee_PropagateException() {
        when(passportRepository.findByEmployeeId(employeeId)).thenReturn(
            Optional.of(employeePassport));
        doThrow(new RuntimeException("Ошибка при преобразовании Entity через mapper"))
            .when(passportMapper).updateEntityFromDto(passportRequestDto, employeePassport);

        RuntimeException exception = assertThrows(
            RuntimeException.class,
            () -> passportService.updatePassportToEmployee(passportUpdateRequestDto)
        );

        assertEquals("Ошибка при преобразовании Entity через mapper", exception.getMessage());
        verify(passportRepository).findByEmployeeId(employeeId);
        verify(passportMapper).updateEntityFromDto(passportRequestDto, employeePassport);
        verify(passportRepository, never()).save(any());
    }
}