package ru.astondevs.mycare.mapper;

import java.util.Objects;
import java.util.Set;
import org.mapstruct.Mapper;
import org.springframework.util.CollectionUtils;
import ru.astondevs.mycare.dto.address.request.UpdateAddressesForEmployeeRequestDto;
import ru.astondevs.mycare.dto.address.response.UpdateAddressesForEmployeeResponseDto;
import ru.astondevs.mycare.dto.employee.response.AddressDto;
import ru.astondevs.mycare.dto.employee.response.AddressesDto;
import ru.astondevs.mycare.model.entity.Address;
import ru.astondevs.mycare.model.entity.EmployeeAddress;
import ru.astondevs.mycare.model.enums.AddressType;

/**
 * Маппер для базовой сущности {@link Address}
 *
 * @author Pavel Bakanov
 */
@Mapper(componentModel = "spring")
public interface AddressMapper {

    EmployeeAddress toEntity(UpdateAddressesForEmployeeRequestDto dto);

    AddressDto toDto(Address entity);

    UpdateAddressesForEmployeeResponseDto toResponseDto(EmployeeAddress entity);

    default AddressesDto toAddressesDto(Set<EmployeeAddress> addresses) {
        if (CollectionUtils.isEmpty(addresses)) {
            return null;
        }

        AddressDto registration = null;
        AddressDto residence = null;

        for (EmployeeAddress a : addresses) {
            if (Objects.isNull(a) || Objects.isNull(a.getAddress())) {
                continue;
            }
            if (a.getType() == AddressType.REGISTRATION) {
                registration = toDto(a.getAddress());
            } else if (a.getType() == AddressType.RESIDENCE) {
                residence = toDto(a.getAddress());
            }
        }

        return new AddressesDto(registration, residence);
    }
}
