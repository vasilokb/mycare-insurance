package ru.astondevs.mycare.service.chain.dto;

import java.util.List;
import java.util.UUID;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;
import ru.astondevs.mycare.dto.address.AddressCreateDto;
import ru.astondevs.mycare.model.entity.Address;

/**
 * DTO для передачи данных в процессе поиска адресов физ. лица
 *
 * @author Pavel Zhykhar
 */
@Setter
@Getter
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class AddressCreateProcessForSearchDto {

    /**
     * Идентификатор физ. лица
     * Этот UUID используется для поиска адресов физ. лица
     */
    private UUID individualId;

    /**
     * Список адресов фил. лица
     */
    private List<Address> addresses;

    /**
     * Список адресов в формате DTO
     */
    private List<AddressCreateDto> addressDto;

    /**
     * Финальный ответ с адресами фил. лица
     */
    private IndividualAddressesResponseDto responseDto;
}
