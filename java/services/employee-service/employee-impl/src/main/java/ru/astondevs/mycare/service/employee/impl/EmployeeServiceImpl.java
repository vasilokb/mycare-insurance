package ru.astondevs.mycare.service.employee.impl;

import static net.logstash.logback.argument.StructuredArguments.keyValue;
import static ru.astondevs.mycare.util.ConstantsUtil.EMPLOYEE_CREATED_EVENT_TOPIC;
import static ru.astondevs.mycare.util.ConstantsUtil.EXCEPTION_MESSAGE_PATTERN;

import java.text.MessageFormat;
import java.util.List;
import java.util.Objects;
import java.util.Optional;
import java.util.UUID;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.keycloak.representations.idm.UserRepresentation;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import ru.astondevs.mycare.dto.address.request.UpdateAddressesForEmployeeRequestDto;
import ru.astondevs.mycare.dto.address.response.UpdateAddressesForEmployeeResponseDto;
import ru.astondevs.mycare.dto.auth.request.RegisterEmployeeRequestDto;
import ru.astondevs.mycare.dto.auth.response.EmployeeInfoResponseDto;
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
import ru.astondevs.mycare.event.employee.EmployeeCreatedEvent;
import ru.astondevs.mycare.exception.auth.InvalidKeycloakIdException;
import ru.astondevs.mycare.exception.auth.KeycloakUserUpdateException;
import ru.astondevs.mycare.exception.general.DepartmentNotFoundException;
import ru.astondevs.mycare.exception.general.EmployeeNotFoundException;
import ru.astondevs.mycare.mapper.EmployeeMapper;
import ru.astondevs.mycare.model.entity.ContactNumber;
import ru.astondevs.mycare.model.entity.Department;
import ru.astondevs.mycare.model.entity.Employee;
import ru.astondevs.mycare.repository.ContactNumberRepository;
import ru.astondevs.mycare.repository.DepartmentRepository;
import ru.astondevs.mycare.repository.EmployeeRepository;
import ru.astondevs.mycare.security.utils.SecurityUtils;
import ru.astondevs.mycare.service.ContactNumberService;
import ru.astondevs.mycare.service.EmployeeAddressService;
import ru.astondevs.mycare.service.KeycloakService;
import ru.astondevs.mycare.service.PassportService;
import ru.astondevs.mycare.service.employee.EmployeeService;
import ru.astondevs.mycare.service.outbox.OutboxService;
import ru.astondevs.mycare.util.ConstantsUtil;
import ru.astondevs.mycare.util.UUIDUtils;
import util.UuidCreator;


/**
 * Реализация интерфейса {@linkplain EmployeeService}. Предоставляет методы для работы с базовой
 * сущностью {@link Employee}
 *
 * @author Pavel Bakanov
 */
@Slf4j
@Service
@RequiredArgsConstructor
public class EmployeeServiceImpl implements EmployeeService {

    private final EmployeeRepository employeeRepository;
    private final EmployeeMapper employeeMapper;
    private final ContactNumberRepository contactNumberRepository;
    private final ContactNumberService contactNumberService;
    private final DepartmentRepository departmentRepository;
    private final KeycloakService keycloakService;
    private final PassportService passportService;
    private final EmployeeAddressService employeeAddressService;
    private final OutboxService outboxService;

    @Override
    public EmployeeDto getIdByKeycloakId(UUID keycloakId) {
        Employee employee = employeeRepository.findByKeycloakId(keycloakId).orElseThrow(
            () -> new EmployeeNotFoundException(MessageFormat.format(EXCEPTION_MESSAGE_PATTERN,
                ConstantsUtil.EMPLOYEE_NOT_FOUND_BY_KEYCLOAK_ID,
                keycloakId)));

        return employeeMapper.employeeToDto(employee);
    }

    @Override
    public List<BaseEmployeeDto> getAllEmployees() {
        return employeeRepository.findAll().stream().map(employeeMapper::toDto).toList();
    }

    @Override
    public BaseEmployeeDto getById(UUID employeeId) {
        Employee employee = employeeRepository.findById(employeeId).orElseThrow(
            () -> new EmployeeNotFoundException(
                MessageFormat.format(EXCEPTION_MESSAGE_PATTERN,
                    ConstantsUtil.EMPLOYEE_NOT_FOUND_BY_KEYCLOAK_ID,
                    employeeId)));
        return employeeMapper.toDto(employee);
    }

    @Override
    public BaseEmployeeDto getByPhone(String phoneNumber) {
        ContactNumber contactNumber = contactNumberRepository.findByNumber(phoneNumber).orElseThrow(
            () -> new EmployeeNotFoundException(
                MessageFormat.format(EXCEPTION_MESSAGE_PATTERN,
                    ConstantsUtil.EMPLOYEE_NOT_FOUND_BY_PHONE,
                    phoneNumber)));
        return employeeMapper.toDto(contactNumber.getEmployee());
    }

    /**
     * Создает нового сотрудника в базе данных и формирует событие для асинхронной обработки.
     * <p>
     * Метод выполняется в рамках одной транзакции и включает следующие шаги:
     * <ol>
     * <li>Валидация существования департамента.</li>
     * <li>Генерация временного {@code keycloakId} (UUID) для целостности до синхронизации.</li>
     * <li>Генерация сущности ContactNumber</li>
     * <li>Сохранение сущности сотрудника.</li>
     * <li>Создание записи в таблице Outbox для отправки события {@code EmployeeCreatedEvent}.</li>
     * </ol>
     * Благодаря аннотации {@link Transactional}, сохранение сотрудника и события происходит атомарно.
     *
     * @param requestDto данные для регистрации сотрудника.
     * @return {@link UUID} идентификатор созданного сотрудника в БД (не Keycloak ID).
     * @throws DepartmentNotFoundException если указанный в DTO департамент не найден.
     */
    @Override
    @Transactional
    public Employee createEmployee(RegisterEmployeeRequestDto requestDto) {
        Department department = departmentRepository.findById(requestDto.getDepartmentId())
            .orElseThrow(() -> new DepartmentNotFoundException(
                MessageFormat.format(EXCEPTION_MESSAGE_PATTERN, ConstantsUtil.DEPARTMENT_NOT_FOUND,
                    requestDto.getDepartmentId().toString())));

        Employee manager = employeeRepository.findById(requestDto.getManagerId())
            .orElseThrow(() -> new EmployeeNotFoundException(
                MessageFormat.format(EXCEPTION_MESSAGE_PATTERN,
                    ConstantsUtil.EMPLOYEE_NOT_FOUND_BY_ID,
                    requestDto.getDepartmentId().toString())));

        Employee employee = employeeMapper.dtoToEmployee(requestDto);

        employee.setKeycloakId(UuidCreator.timeBasedRandomUUID());

        employee.setDepartment(department);

        employee.setManager(manager);

        Employee savedEmployee = employeeRepository.save(employee);

        contactNumberService.createContactNumber(requestDto.getPhoneNumber(),
            savedEmployee.getId());

        log.info("Employee created in DB with temporary KeycloakId",
            keyValue("temporary KeycloakId", savedEmployee.getKeycloakId()),
            keyValue("EmployeeId", savedEmployee.getId())
        );

        createAndSaveOutboxEvent(savedEmployee);

        return savedEmployee;
    }

    @Override
    public BaseEmployeeDto createEmployeeIfNotExists(
        EmployeeInfoResponseDto employeeInfoResponseDto) {
        UUID keycloakId = UUIDUtils.tryParse(employeeInfoResponseDto.getId());

        if (Objects.isNull(keycloakId)) {
            throw new InvalidKeycloakIdException(ConstantsUtil.BAD_UUID_KEYCLOAK,
                employeeInfoResponseDto.getId());
        }

        Optional<Employee> employeeOpt = employeeRepository.findByKeycloakId(keycloakId);
        if (employeeOpt.isPresent()) {
            return employeeMapper.toDto(employeeOpt.get());
        }

        Employee employee = employeeMapper.dtoToEmployee(employeeInfoResponseDto);

        if (employee == null) {
            throw new EmployeeNotFoundException(
                ConstantsUtil.EMPLOYEE_NOT_FOUND);
        }

        employee.setKeycloakId(keycloakId);
        employeeRepository.save(employee);

        return employeeMapper.toDto(employee);
    }

    @Override
    public boolean isEmployeeWithPhoneExists(String phoneNumber) {
        return contactNumberRepository.existsByNumber(phoneNumber);
    }

    @Override
    public boolean isEmployeeExistsByEmail(String email) {
        return employeeRepository.existsByEmail(email);
    }

    /**
     * Получает сотрудника по его Keycloak ID.
     *
     * @param keycloakId уникальный идентификатор пользователя в Keycloak
     * @return DTO сотрудника
     * @throws EmployeeNotFoundException если сотрудник не найден
     */
    @Override
    public BaseEmployeeDto getByKeycloakId(UUID keycloakId) {
        Employee employee = employeeRepository.findByKeycloakId(keycloakId).orElseThrow(
            () -> new EmployeeNotFoundException(
                MessageFormat.format(EXCEPTION_MESSAGE_PATTERN,
                    ConstantsUtil.EMPLOYEE_NOT_FOUND_BY_KEYCLOAK_ID,
                    keycloakId)));
        return employeeMapper.toDto(employee);
    }

    @Override
    public void deleteEmployee(UUID id) {
        Employee employee = employeeRepository.findById(id)
            .orElseThrow(
                () -> new EmployeeNotFoundException(MessageFormat.format(EXCEPTION_MESSAGE_PATTERN,
                    ConstantsUtil.EMPLOYEE_NOT_FOUND_BY_KEYCLOAK_ID, id)));
        keycloakService.deleteKeycloakUser(employee.getKeycloakId().toString());
        employeeRepository.deleteById(id);
    }

    @Transactional
    @Override
    public UpdateAddressesForEmployeeResponseDto addAddressToEmployee(UUID employeeId,
        UpdateAddressesForEmployeeRequestDto request) {
        return employeeAddressService.addAddressToEmployee(employeeId, request);
    }

    @Transactional
    @Override
    public PassportResponseDto addPassportToEmployee(UUID employeeId, PassportRequestDto request) {
        return passportService.addPassportToEmployee(employeeId, request);
    }

    @Override
    public PassportResponseDto updateEmployeesPassport(PassportUpdateRequestDto requestDto) {
        return passportService.updatePassportToEmployee(requestDto);
    }

    @Override
    public PersonalInformationBlockDto getAllPersonalInformation() {
        UUID userId = SecurityUtils.getCurrentUser().userId();

        return employeeRepository.findById(userId)
            .map(employeeMapper::toPersonalInformationBlockDto)
            .orElseThrow(() -> new EmployeeNotFoundException(
                MessageFormat.format(EXCEPTION_MESSAGE_PATTERN,
                    ConstantsUtil.EMPLOYEE_NOT_FOUND_BY_ID,
                    userId)));
    }

    @Override
    @Transactional
    public EmployeeProfileFullResponseDto updateEmployeeProfile(
        EmployeeProfileFullUpdateRequestDto request) {

        UUID userId = SecurityUtils.getCurrentUser().userId();

        Employee employee = employeeRepository.findProfileDataByEmployeeId(userId)
            .orElseThrow(() -> new EmployeeNotFoundException(
                MessageFormat.format(EXCEPTION_MESSAGE_PATTERN,
                    ConstantsUtil.NOT_FOUND_EMPLOYEE, userId.toString())));

        String existingEmail = employee.getEmail();

        employeeMapper.updateEmployeeWithOffice(request, employee);

        employeeRepository.save(employee);

        updateKeycloakUser(existingEmail, employee);

        return employeeMapper.employeeToEmployeeProfileFullResponseDto(employee);
    }

    @Override
    public EmployeeProfileDto getEmployeeProfile() {
        UUID userId = SecurityUtils.getCurrentUser().userId();
        Employee employee = employeeRepository.findProfileDataByEmployeeId(userId)
            .orElseThrow(() -> new EmployeeNotFoundException(
                MessageFormat.format(EXCEPTION_MESSAGE_PATTERN,
                    ConstantsUtil.NOT_FOUND_EMPLOYEE, userId)));
        return employeeMapper.employeeToEmployeeProfileDto(employee);
    }

    private void updateKeycloakUser(String existingEmail, Employee employee) {
        try {
            UserRepresentation keycloakUser = keycloakService.findUserByUsername(
                existingEmail);
            keycloakUser.setFirstName(employee.getFirstName());
            keycloakUser.setLastName(employee.getLastName());
            keycloakUser.setEmail(employee.getEmail());
            keycloakUser.setUsername(employee.getEmail());

            keycloakService.updateKeycloakUser(keycloakUser);
        } catch (Exception e) {
            throw new KeycloakUserUpdateException(ConstantsUtil.UPDATE_KEYCLOAK_USER_FAILED);
        }
    }

    /**
     * {@inheritDoc}
     */
    @Override
    public EmployeeBriefInfoDto getEmployeeBriefInfo() {
        UUID userId = SecurityUtils.getCurrentUser().userId();
        log.info("Получение краткой информации о пользователе", keyValue("userId", userId));

        return employeeRepository.findById(userId)
            .map(employeeMapper::toEmployeeBriefInfoDto)
            .orElseThrow(() -> new EmployeeNotFoundException(
                MessageFormat.format(EXCEPTION_MESSAGE_PATTERN,
                    ConstantsUtil.EMPLOYEE_NOT_FOUND_BY_ID,
                    userId)));
    }

    /**
     * Вспомогательный метод для формирования и сохранения события создания сотрудника
     * (EmployeeCreatedEvent) в таблицу Outbox.
     * <p>
     * Метод конвертирует сущность {@link Employee} в пейлоад события и передает его в
     * {@code outboxService} для последующей асинхронной отправки kafka. Реализует паттерн
     * Transactional Outbox для гарантии доставки сообщения.
     *
     * @param employee сохраненная сущность сотрудника, на основе которой формируется событие.
     */
    private void createAndSaveOutboxEvent(Employee employee) {
        EmployeeCreatedEvent employeeCreatedEvent =
            employeeMapper.employeeToEmployeeCreatedEvent(employee);

        outboxService.createAndSaveEvent(
            EMPLOYEE_CREATED_EVENT_TOPIC,
            employee.getId(),
            Employee.class.getSimpleName(),
            employeeCreatedEvent
        );
    }
}
