package ru.astondevs.mycare.service.chain.dto;

import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;
import lombok.experimental.SuperBuilder;
import ru.astondevs.mycare.dto.company.CompanyDto;
import ru.astondevs.mycare.model.entity.Address;
import ru.astondevs.mycare.model.entity.Authority;
import ru.astondevs.mycare.model.entity.Company;
import ru.astondevs.mycare.model.entity.PersonForContact;
import ru.astondevs.mycare.model.entity.Phone;

/**
 * Представляет DTO добавления информации о компании
 *
 * @author Egor Chagorov
 */
@Setter
@Getter
@NoArgsConstructor
@AllArgsConstructor
@SuperBuilder(toBuilder = true)
public class CompanyProcessDto {

    /**
     * Сущность компании для добавления или обновления
     */
    private Company company;

    /**
     * Контактное лицо для компании
     */
    private PersonForContact personForContact;

    /**
     * Права доступа для компании
     */
    private Authority authority;

    /**
     * Адрес компании
     */
    private Address address;

    /**
     * Телефон компании
     */
    private Phone phone;

    /**
     * DTO компании, содержащее информацию о компании
     */
    private CompanyDto companyDto;
}
