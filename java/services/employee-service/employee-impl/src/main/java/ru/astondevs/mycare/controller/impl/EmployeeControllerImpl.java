package ru.astondevs.mycare.controller.impl;

import static net.logstash.logback.argument.StructuredArguments.keyValue;
import static ru.astondevs.mycare.util.ConstantsUtil.EMPLOYEE_ID;
import static ru.astondevs.mycare.util.ConstantsUtil.KEYCLOAK_ID;

import java.util.List;
import java.util.UUID;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.validation.annotation.Validated;
import org.springframework.web.bind.annotation.RestController;
import ru.astondevs.mycare.controller.EmployeeController;
import ru.astondevs.mycare.dto.address.request.UpdateAddressesForEmployeeRequestDto;
import ru.astondevs.mycare.dto.address.response.UpdateAddressesForEmployeeResponseDto;
import ru.astondevs.mycare.dto.employee.request.update.EmployeeProfileFullUpdateRequestDto;
import ru.astondevs.mycare.dto.employee.response.BaseEmployeeDto;
import ru.astondevs.mycare.dto.employee.response.EmployeeBriefInfoDto;
import ru.astondevs.mycare.dto.employee.response.EmployeeDto;
import ru.astondevs.mycare.dto.employee.response.EmployeeProfileDto;
import ru.astondevs.mycare.dto.employee.response.EmployeeProfileFullResponseDto;
import ru.astondevs.mycare.dto.employee.response.PersonalInformationBlockDto;
import ru.astondevs.mycare.dto.passport.request.PassportRequestDto;
import ru.astondevs.mycare.dto.passport.request.PassportUpdateRequestDto;
import ru.astondevs.mycare.dto.passport.response.PassportResponseDto;
import ru.astondevs.mycare.service.employee.EmployeeService;

@RestController
@RequiredArgsConstructor
@Validated
@Slf4j
public class EmployeeControllerImpl implements EmployeeController {

    private final EmployeeService employeeService;

    @Override
    public PersonalInformationBlockDto getAllPersonalInformation() {
        log.info("Получение блока с персональными " +
                 "данными специалиста по работе с юридическими лицами");
        return employeeService.getAllPersonalInformation();
    }

    @Override
    public EmployeeDto getEmployeeByKeycloakId(UUID keycloakId) {
        log.info("Получение сотрудника по keycloakId",
            keyValue(KEYCLOAK_ID, keycloakId));
        return employeeService.getIdByKeycloakId(keycloakId);
    }

    @Override
    public List<BaseEmployeeDto> getAllEmployees() {
        log.info("Получение списка всех сотрудников");
        return employeeService.getAllEmployees();
    }

    @Override
    public EmployeeProfileDto getEmployeeProfile() {
        log.info("Просмотр профиля специалиста ск/менеджера");
        return employeeService.getEmployeeProfile();
    }

    @Override
    public EmployeeProfileFullResponseDto updateEmployeeProfile(
        EmployeeProfileFullUpdateRequestDto request) {
        log.info("Полное обновление всех данных профиля текущего сотрудника",
            keyValue("EmployeePersonalInfoUpdateRequestDto", request.personalInfo()),
            keyValue("EmployeeAddressInfoUpdateRequestDto", request.addressInfo()),
            keyValue("EmployeeContactInfoUpdateRequestDto", request.contactInfo()),
            keyValue("EmployeeOfficeInfoUpdateRequestDto", request.officeInfo())
        );
        return employeeService.updateEmployeeProfile(request);
    }

    @Override
    public BaseEmployeeDto getEmployeeById(UUID employeeId) {
        log.info("Получение сотрудника по ID",
            keyValue(EMPLOYEE_ID, employeeId));
        return employeeService.getById(employeeId);
    }

    @Override
    public void deleteEmployeeById(UUID employeeId) {
        log.info("Удаление сотрудника по ID",
            keyValue(EMPLOYEE_ID, employeeId));
        employeeService.deleteEmployee(employeeId);
    }

    @Override
    public PassportResponseDto addPassportToEmployee(UUID employeeId, PassportRequestDto request) {
        log.info("Добавление паспортных данных сотруднику",
            keyValue(EMPLOYEE_ID, employeeId)
        );
        return employeeService.addPassportToEmployee(employeeId, request);
    }

    @Override
    public UpdateAddressesForEmployeeResponseDto addAddressesToEmployee(
        UUID employeeId, UpdateAddressesForEmployeeRequestDto request) {
        log.info("Добавление адресов сотруднику",
            keyValue(EMPLOYEE_ID, employeeId),
            keyValue("addressRegistration", request.addressRegistration()),
            keyValue("addressPost", request.addressPost())
        );
        return employeeService.addAddressToEmployee(employeeId, request);
    }

    @Override
    public PassportResponseDto updateEmployeesPassport(PassportUpdateRequestDto requestDto) {
        log.info("Изменение паспортных данных сотрудника",
            keyValue(EMPLOYEE_ID, requestDto.employeeId())
        );
        return employeeService.updateEmployeesPassport(requestDto);
    }

    /**
     * {@inheritDoc}
     */
    @Override
    public EmployeeBriefInfoDto getEmployeeBriefInfo() {
        log.info("Получения краткой информации о сотруднике страховой компании");
        return employeeService.getEmployeeBriefInfo();
    }
}
