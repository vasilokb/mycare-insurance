package ru.astondevs.mycare.mapper;

import static ru.astondevs.mycare.util.ConstantsUtil.EXCEPTION_MESSAGE_PATTERN;

import java.text.MessageFormat;
import java.time.Instant;
import java.time.LocalDateTime;
import java.time.ZoneOffset;
import java.util.Objects;
import java.util.Set;
import org.mapstruct.Mapper;
import org.mapstruct.Mapping;
import org.mapstruct.MappingTarget;
import org.springframework.util.CollectionUtils;
import ru.astondevs.mycare.dto.auth.request.RegisterEmployeeRequestDto;
import ru.astondevs.mycare.dto.auth.response.EmployeeInfoResponseDto;
import ru.astondevs.mycare.dto.employee.request.update.AddressUpdateRequestDto;
import ru.astondevs.mycare.dto.employee.request.update.EmployeeAddressInfoUpdateRequestDto;
import ru.astondevs.mycare.dto.employee.request.update.EmployeeContactInfoUpdateRequestDto;
import ru.astondevs.mycare.dto.employee.request.update.EmployeeOfficeInfoUpdateRequestDto;
import ru.astondevs.mycare.dto.employee.request.update.EmployeePassportInfoUpdateRequestDto;
import ru.astondevs.mycare.dto.employee.request.update.EmployeeProfileFullUpdateRequestDto;
import ru.astondevs.mycare.dto.employee.response.BaseEmployeeDto;
import ru.astondevs.mycare.dto.employee.response.ContactsDto;
import ru.astondevs.mycare.dto.employee.response.EmployeeBriefInfoDto;
import ru.astondevs.mycare.dto.employee.response.EmployeeDto;
import ru.astondevs.mycare.dto.employee.response.EmployeeProfileDto;
import ru.astondevs.mycare.dto.employee.response.EmployeeProfileFullResponseDto;
import ru.astondevs.mycare.dto.employee.response.OfficeDto;
import ru.astondevs.mycare.dto.employee.response.PassportDataDto;
import ru.astondevs.mycare.dto.employee.response.PersonalDataDto;
import ru.astondevs.mycare.dto.employee.response.PersonalInformationBlockDto;
import ru.astondevs.mycare.dto.employee.response.SettingsDto;
import ru.astondevs.mycare.event.employee.EmployeeCreatedEvent;
import ru.astondevs.mycare.exception.auth.PassportNotFoundException;
import ru.astondevs.mycare.exception.general.AddressNotFoundException;
import ru.astondevs.mycare.exception.general.ContactsNotFoundException;
import ru.astondevs.mycare.model.entity.Address;
import ru.astondevs.mycare.model.entity.ContactNumber;
import ru.astondevs.mycare.model.entity.Department;
import ru.astondevs.mycare.model.entity.Employee;
import ru.astondevs.mycare.model.entity.EmployeeAddress;
import ru.astondevs.mycare.model.entity.EmployeePassport;
import ru.astondevs.mycare.model.entity.Office;
import ru.astondevs.mycare.model.enums.AddressType;
import ru.astondevs.mycare.model.enums.NumberType;
import ru.astondevs.mycare.util.ConstantsUtil;
import util.UuidCreator;

/**
 * Маппер для базовой сущности {@link Employee}
 *
 * @author Pavel Bakanov
 */
@Mapper(componentModel = "spring", uses = {AddressMapper.class}, imports = {UuidCreator.class})
public interface EmployeeMapper {

    EmployeeDto employeeToDto(Employee employee);

    BaseEmployeeDto toDto(Employee employee);

    Employee dtoToEmployee(RegisterEmployeeRequestDto requestDto);

    Employee dtoToEmployee(EmployeeInfoResponseDto requestDto);

    PersonalInformationBlockDto toPersonalInformationBlockDto(Employee employee);

    /**
     * Маппинг сущности Employee в DTO с краткой информацией о сотруднике.
     *
     * @param employee Сущность сотрудника
     * @return DTO с краткой информацией о сотруднике
     */
    EmployeeBriefInfoDto toEmployeeBriefInfoDto(Employee employee);

    default String map(Department department) {
        return department != null ? department.getName() : null;
    }

    @Mapping(target = "personalData", expression = "java(toPersonalDataDto(employee))")
    @Mapping(target = "passportData", expression = "java(toPassportDataDto(employee.getEmployeePassport()))")
    @Mapping(target = "addresses", source = "employeeAddress")
    @Mapping(target = "contacts", expression = "java(toContactsDto(employee.getEmployeeContactNumber(), employee))")
    @Mapping(target = "office", expression = "java(toOfficeDto(employee.getDepartment().getOffice()))")
    @Mapping(target = "settings", expression = "java(toSettingsDto(employee))")
    EmployeeProfileDto employeeToEmployeeProfileDto(Employee employee);

    default PersonalDataDto toPersonalDataDto(Employee e) {
        if (Objects.isNull(e)) {
            return null;
        }

        return new PersonalDataDto(e.getFirstName(), e.getLastName(), e.getMiddleName(),
            e.getBirthDate(), e.getGender(), e.getPosition(), e.getOperatingMode(),
            e.getManager().getFirstName() + " " + e.getManager().getLastName(),
            e.getDepartment().getName());
    }


    default PassportDataDto toPassportDataDto(EmployeePassport ep) {
        if (Objects.isNull(ep)) {
            return null;
        }

        return new PassportDataDto(ep.getSeries(), ep.getNumber(), ep.getDepartmentCode(),
            ep.getDepartment(), ep.getIssueDate());
    }

    default ContactsDto toContactsDto(Set<ContactNumber> c, Employee e) {
        if (Objects.isNull(e) || Objects.isNull(c)) {
            return null;
        }

        String personalPhone = null;
        String workPhone = null;
        String emergencyPhone = null;
        String preferredContact = null;

        for (ContactNumber cn : c) {
            if (cn == null) {
                continue;
            }
            if (cn.getNumberType() == NumberType.PERSONAL_PHONE) {
                personalPhone = cn.getNumber();
            } else if (cn.getNumberType() == NumberType.WORKER_PHONE) {
                workPhone = cn.getNumber();
            } else if (cn.getNumberType() == NumberType.EMERGENCY_PHONE) {
                emergencyPhone = cn.getNumber();
            }
            if (cn.isPrimary()) {
                preferredContact = cn.getNumberType().getDescription();
            }
        }

        return new ContactsDto(
            e.getEmail(),
            e.getWorkEmail(),
            e.getDepartment().getEmail(),
            personalPhone,
            workPhone,
            emergencyPhone,
            e.getDepartment().getPhone(),
            preferredContact
        );
    }

    default OfficeDto toOfficeDto(Office o) {
        if (Objects.isNull(o)) {
            return null;
        }

        return new OfficeDto(o.getOfficeNumber(), o.getAddress().getCountry(),
            o.getAddress().getRegion(), o.getAddress().getCity(), o.getAddress().getStreet(),
            o.getAddress().getHouseNumber(), o.getAddress().getBuildingNumber(),
            o.getAddress().getPostalCode());
    }

    default SettingsDto toSettingsDto(Employee e) {
        if (Objects.isNull(e)) {
            return null;
        }

        return new SettingsDto(e.getStatus());
    }

    @EmployeeUpdateMappings
    @Mapping(target = "department.office", ignore = true)
    void updateEmployeeFromRequest(EmployeeProfileFullUpdateRequestDto request,
        @MappingTarget Employee employee);

    default void updateEmployeeWithOffice(EmployeeProfileFullUpdateRequestDto request,
        Employee employee) {
        updateEmployeeFromRequest(request, employee);
        mapOffice(request.officeInfo(), employee);
    }

    default EmployeePassport mapPassport(EmployeePassportInfoUpdateRequestDto dto,
        Employee employee) {
        if (Objects.isNull(dto)) {
            return employee.getEmployeePassport();
        }

        EmployeePassport passport = employee.getEmployeePassport();
        if (Objects.isNull(passport)) {
            throw new PassportNotFoundException(MessageFormat.format(EXCEPTION_MESSAGE_PATTERN,
                ConstantsUtil.PASSPORT_NOT_FOUND_BY_EMPLOYEE_ID, employee.getId().toString()));
        }

        passport.setSeries(dto.series());
        passport.setNumber(dto.number());
        passport.setDepartmentCode(dto.departmentCode());
        passport.setIssueDate(dto.issueDate());

        return passport;
    }

    default Set<EmployeeAddress> mapAddresses(EmployeeAddressInfoUpdateRequestDto dto,
        Employee employee) {
        if (Objects.isNull(dto)) {
            return employee.getEmployeeAddress();
        }

        Set<EmployeeAddress> addresses = employee.getEmployeeAddress();
        if (CollectionUtils.isEmpty(addresses)) {
            throw new AddressNotFoundException(MessageFormat.format(EXCEPTION_MESSAGE_PATTERN,
                ConstantsUtil.ADDRESS_NOT_FOUND_BY_EMPLOYEE_ID, employee.getId().toString()));
        }

        if (Objects.nonNull(dto.registration())) {
            updateAddress(AddressType.REGISTRATION, dto.registration(), addresses);
        }
        if (Objects.nonNull(dto.residence())) {
            updateAddress(AddressType.RESIDENCE, dto.residence(), addresses);
        }

        return addresses;
    }

    private void updateAddress(AddressType type,
        AddressUpdateRequestDto dtoAddress,
        Set<EmployeeAddress> addresses) {
        EmployeeAddress existing = addresses.stream()
            .filter(a -> a.getType() == type)
            .findFirst()
            .orElseThrow(() -> new AddressNotFoundException(
                MessageFormat.format(EXCEPTION_MESSAGE_PATTERN,
                    ConstantsUtil.ADDRESS_NOT_FOUND_BY_TYPE, type)));

        Address address = existing.getAddress();
        address.setCountry(dtoAddress.country());
        address.setRegion(dtoAddress.region());
        address.setDistrict(dtoAddress.district());
        address.setCity(dtoAddress.city());
        address.setStreet(dtoAddress.street());
        address.setHouseNumber(dtoAddress.houseNumber());
        address.setBuildingNumber(dtoAddress.buildingNumber());
        address.setPorchNumber(dtoAddress.porchNumber());
        address.setFlatNumber(dtoAddress.flatNumber());
        address.setRoomNumber(dtoAddress.roomNumber());
        address.setPostalCode(dtoAddress.postalCode());
    }

    default Set<ContactNumber> mapContacts(EmployeeContactInfoUpdateRequestDto dto,
        Employee employee) {
        if (Objects.isNull(dto)) {
            return employee.getEmployeeContactNumber();
        }

        Set<ContactNumber> contacts = employee.getEmployeeContactNumber();
        if (CollectionUtils.isEmpty(contacts)) {
            throw new ContactsNotFoundException(MessageFormat.format(EXCEPTION_MESSAGE_PATTERN,
                ConstantsUtil.CONTACTS_NOT_FOUND_BY_EMPLOYEE_ID, employee.getId().toString()));
        }

        updateContact(NumberType.PERSONAL_PHONE, dto.personalPhone(), contacts);
        updateContact(NumberType.WORKER_PHONE, dto.workPhone(), contacts);
        updateContact(NumberType.EMERGENCY_PHONE, dto.emergencyPhone(), contacts);

        contacts.forEach(c -> c.setPrimary(false));

        contacts.stream()
            .filter(c -> dto.preferredContact().equals(c.getNumberType()))
            .findFirst().ifPresent(c -> c.setPrimary(true));

        return contacts;
    }

    private void updateContact(NumberType type, String newNumber,
        Set<ContactNumber> contacts) {
        if (Objects.isNull(newNumber)) {
            return;
        }

        ContactNumber existing = contacts.stream()
            .filter(c -> c.getNumberType() == type)
            .findFirst()
            .orElseThrow(() -> new ContactsNotFoundException(
                MessageFormat.format(EXCEPTION_MESSAGE_PATTERN,
                    ConstantsUtil.CONTACTS_NOT_FOUND_BY_TYPE, type)));

        existing.setNumber(newNumber);
    }

    /**
     * Преобразует сущность сотрудника в событие создания (Integration Event).
     * <p>
     * Особенности маппинга:
     * <ul>
     * <li><b>Flattening:</b> Поля {@code manager} и {@code department}
     * разворачиваются — из вложенных объектов извлекаются только их ID.</li>
     * <li><b>Renaming:</b> Поле {@code createdAt} мапится в {@code occurredOn}.</li>
     * <li><b>Generation:</b> Поле {@code eventId} генерируется автоматически
     * (новый {@link java.util.UUID}) при каждом вызове метода.</li>
     * </ul>
     *
     * @param employee исходная сущность сотрудника {@link Employee}.
     * @return объект события {@link EmployeeCreatedEvent}, готовый к отправке в брокер сообщений.
     */
    @Mapping(target = "employeeId", source = "id")
    @Mapping(target = "managerId", source = "manager.id")
    @Mapping(target = "departmentId", source = "department.id")
    @Mapping(target = "occurredOn", source = "createdAt")
    @Mapping(target = "eventId", expression = "java(UuidCreator.timeBasedRandomUUID())")
    EmployeeCreatedEvent employeeToEmployeeCreatedEvent(Employee employee);

    /**
     * Вспомогательный метод для преобразования {@link LocalDateTime} в {@link Instant}.
     * <p>
     * MapStruct использует этот метод автоматически при обнаружении соответствующих типов полей.
     * Преобразование производится с использованием смещения <b>UTC</b> (ZoneOffset.UTC).
     *
     * @param dateTime локальная дата и время (может быть null).
     * @return момент времени в UTC или {@code null}, если входной параметр был {@code null}.
     */
    default Instant mapToInstant(LocalDateTime dateTime) {
        if (dateTime == null) {
            return null;
        }
        return dateTime.toInstant(ZoneOffset.UTC);
    }

    default EmployeeProfileFullResponseDto employeeToEmployeeProfileFullResponseDto(
        Employee employee) {
        EmployeeProfileDto base = employeeToEmployeeProfileDto(employee);

        return new EmployeeProfileFullResponseDto(
            employee.getId(),
            base.personalData(),
            base.passportData(),
            base.addresses(),
            base.contacts(),
            base.office(),
            employee.getUpdatedAt()
        );
    }


    default Office mapOffice(EmployeeOfficeInfoUpdateRequestDto dto, Employee employee) {
        if (Objects.isNull(dto)) {
            return employee.getDepartment().getOffice();
        }

        Department department = employee.getDepartment();
        Office office = department.getOffice();

        if (Objects.isNull(office)) {
            throw new AddressNotFoundException(
                MessageFormat.format(EXCEPTION_MESSAGE_PATTERN,
                    ConstantsUtil.OFFICE_NOT_FOUND_BY_EMPLOYEE_ID, employee.getId().toString())
            );
        }

        office.setOfficeNumber(dto.officeNumber());

        Address address = office.getAddress();
        AddressUpdateRequestDto a = dto.address();

        address.setCountry(a.country());
        address.setRegion(a.region());
        address.setDistrict(a.district());
        address.setCity(a.city());
        address.setStreet(a.street());
        address.setHouseNumber(a.houseNumber());
        address.setBuildingNumber(a.buildingNumber());
        address.setPorchNumber(a.porchNumber());
        address.setFlatNumber(a.flatNumber());
        address.setRoomNumber(a.roomNumber());
        address.setPostalCode(a.postalCode());

        return office;
    }
}
