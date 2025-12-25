package ru.astondevs.mycare.service.chain.dto;

import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;
import lombok.experimental.SuperBuilder;
import ru.astondevs.mycare.dto.individual.IndividualAddressPhoneDto;
import ru.astondevs.mycare.model.entity.Address;
import ru.astondevs.mycare.model.entity.Individual;
import ru.astondevs.mycare.model.entity.Phone;

/**
 * Представляет DTO добавления информации о физ.лице
 *
 * @author Dmitrii Baltashov
 */
@Setter
@Getter
@NoArgsConstructor
@AllArgsConstructor
@SuperBuilder(toBuilder = true)
public class IndividualProcessDto {

    /**
     * Сущность физюлица для добавления
     */
    private Individual individual;
    /**
     * Адрес физ.лица
     */
    private Address address;

    /**
     * Телефон физ.лица
     */
    private Phone phone;

    /**
     * DTO, содержащее информацию о физ.лице
     */
    private IndividualAddressPhoneDto individualAddressPhoneDto;
}
