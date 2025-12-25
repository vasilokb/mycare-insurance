package ru.astondevs.mycare.service.impl;

import static ru.astondevs.mycare.util.ConstantsUtil.EXCEPTION_MESSAGE_PATTERN;

import java.text.MessageFormat;
import java.util.UUID;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import ru.astondevs.mycare.dto.address.request.UpdateAddressesForEmployeeRequestDto;
import ru.astondevs.mycare.dto.address.response.UpdateAddressesForEmployeeResponseDto;
import ru.astondevs.mycare.exception.general.EmployeeNotFoundException;
import ru.astondevs.mycare.mapper.AddressMapper;
import ru.astondevs.mycare.model.entity.Employee;
import ru.astondevs.mycare.model.entity.EmployeeAddress;
import ru.astondevs.mycare.repository.EmployeeAddressRepository;
import ru.astondevs.mycare.repository.EmployeeRepository;
import ru.astondevs.mycare.service.EmployeeAddressService;
import ru.astondevs.mycare.util.ConstantsUtil;

@Service
@RequiredArgsConstructor
public class AddressServiceImpl implements EmployeeAddressService {

    private final EmployeeRepository employeeRepository;
    private final EmployeeAddressRepository employeeAddressRepository;
    private final AddressMapper addressMapper;

    @Override
    @Transactional
    public UpdateAddressesForEmployeeResponseDto addAddressToEmployee(UUID employeeId,
        UpdateAddressesForEmployeeRequestDto request) {

        Employee employee = employeeRepository.findById(employeeId)
            .orElseThrow(
                () -> new EmployeeNotFoundException(MessageFormat.format(EXCEPTION_MESSAGE_PATTERN,
                    ConstantsUtil.EMPLOYEE_NOT_FOUND_BY_ID,
                    employeeId)));

        EmployeeAddress address = addressMapper.toEntity(request);

        address.setEmployee(employee);

        EmployeeAddress savedAddress = employeeAddressRepository.save(address);

        return addressMapper.toResponseDto(savedAddress);
    }
}
