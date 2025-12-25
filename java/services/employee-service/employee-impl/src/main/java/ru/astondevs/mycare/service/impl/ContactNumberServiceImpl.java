package ru.astondevs.mycare.service.impl;

import static ru.astondevs.mycare.util.ConstantsUtil.EXCEPTION_MESSAGE_PATTERN;

import java.text.MessageFormat;
import java.util.UUID;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import ru.astondevs.mycare.exception.general.EmployeeNotFoundException;
import ru.astondevs.mycare.model.entity.ContactNumber;
import ru.astondevs.mycare.model.entity.Employee;
import ru.astondevs.mycare.model.enums.NumberType;
import ru.astondevs.mycare.repository.ContactNumberRepository;
import ru.astondevs.mycare.repository.EmployeeRepository;
import ru.astondevs.mycare.service.ContactNumberService;
import ru.astondevs.mycare.util.ConstantsUtil;


/**
 * Реализация интерфейса {@linkplain ContactNumberService}.
 * Предоставляет методы для работы с сущностью {@link ContactNumber}
 *
 * @author igor.borzenkov
 *
 */
@Service
@RequiredArgsConstructor
public class ContactNumberServiceImpl implements ContactNumberService {

    private final ContactNumberRepository contactNumberRepository;
    private final EmployeeRepository employeeRepository;

    @Override
    public boolean isPhoneExists(String phone) {
        return contactNumberRepository.existsByNumber(phone);
    }

    @Override
    public ContactNumber createContactNumber(String phone, UUID employeeId) {
        Employee employee = employeeRepository.findById(employeeId)
            .orElseThrow(
                () -> new EmployeeNotFoundException(MessageFormat.format(EXCEPTION_MESSAGE_PATTERN,
                    ConstantsUtil.EMPLOYEE_NOT_FOUND_BY_ID,
                    employeeId)));

        ContactNumber contactNumber = ContactNumber.builder()
            .employee(employee)
            .number(phone)
            .numberType(NumberType.PERSONAL_PHONE)
            .isPrimary(true)
            .build();

        return contactNumberRepository.save(contactNumber);
    }
}
