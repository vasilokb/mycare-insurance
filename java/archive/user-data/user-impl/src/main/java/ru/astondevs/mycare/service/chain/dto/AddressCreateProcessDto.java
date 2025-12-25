package ru.astondevs.mycare.service.chain.dto;

import java.util.UUID;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;
import ru.astondevs.mycare.dto.address.AddressToCreateDto;
import ru.astondevs.mycare.model.entity.Address;
import ru.astondevs.mycare.model.entity.Individual;

/**
 * DTO для обновления информации об адресе. Используется для передачи данных между слоями приложения
 * при обработке информации о телефонах
 *
 * @author Filipp Stavcev
 */
@Setter
@Getter
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class AddressCreateProcessDto {

    /**
     * id адреса для обновления
     */
    private UUID addressId;

    /**
     * DTO адреса, содержащий информацию об адресе
     */
    private AddressToCreateDto addressToCreateDto;

    /**
     * Сущность адреса, содержащая информацию об адресе
     */
    private Address address;

    /**
     * Физ.лицо, связанное с адресом
     */
    private Individual individual;
}
