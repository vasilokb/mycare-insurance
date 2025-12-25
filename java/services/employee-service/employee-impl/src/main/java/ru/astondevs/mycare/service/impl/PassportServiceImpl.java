package ru.astondevs.mycare.service.impl;

import static ru.astondevs.mycare.util.ConstantsUtil.EXCEPTION_MESSAGE_PATTERN;

import java.text.MessageFormat;
import java.util.UUID;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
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
import ru.astondevs.mycare.service.PassportService;
import ru.astondevs.mycare.util.ConstantsUtil;


@Service
@RequiredArgsConstructor
public class PassportServiceImpl implements PassportService {

    private final EmployeeRepository employeeRepository;
    private final PassportRepository passportRepository;
    private final PassportMapper passportMapper;

    @Override
    @Transactional
    public PassportResponseDto addPassportToEmployee(UUID employeeId, PassportRequestDto request) {

        Employee employee = employeeRepository.findById(employeeId)
            .orElseThrow(
                () -> new EmployeeNotFoundException(
                    MessageFormat.format(EXCEPTION_MESSAGE_PATTERN,
                        ConstantsUtil.EMPLOYEE_NOT_FOUND_BY_ID,
                        employeeId)));

        EmployeePassport passport = passportMapper.toEntity(request);
        passport.setEmployee(employee);

        EmployeePassport savedPassport = passportRepository.save(passport);

        return passportMapper.toResponseDto(savedPassport);
    }

    @Override
    @Transactional
    public PassportResponseDto updatePassportToEmployee(PassportUpdateRequestDto requestDto) {
        UUID employeeId = requestDto.employeeId();

        EmployeePassport existingPassport = passportRepository.findByEmployeeId(employeeId)
            .orElseThrow(
                () -> new PassportNotFoundException(MessageFormat.format(EXCEPTION_MESSAGE_PATTERN,
                    ConstantsUtil.PASSPORT_NOT_FOUND_BY_EMPLOYEE_ID,
                    employeeId.toString())));

        passportMapper.updateEntityFromDto(requestDto.passports(), existingPassport);

        EmployeePassport updatedPassport = passportRepository.save(existingPassport);

        return passportMapper.toResponseDto(updatedPassport);
    }
}
