package ru.astondevs.mycare.mapper.phone;

import org.mapstruct.Mapper;
import org.mapstruct.Mapping;
import ru.astondevs.mycare.dto.phone.PhoneCreateDto;
import ru.astondevs.mycare.model.entity.Company;
import ru.astondevs.mycare.model.entity.Phone;
import ru.astondevs.mycare.service.chain.company.CompanyChainPart;

/**
 * Маппер для преобразования {@linkplain Phone} и {@linkplain PhoneCreateDto}
 *
 * @author Egor Chagorov
 * @see CompanyChainPart
 */
@Mapper(componentModel = "spring")
public interface PhoneCompanyChainMapper {

    /**
     * Преобразует {@link PhoneCreateDto} в {@link Phone}
     *
     * @param phoneDto Объект PhoneDto для преобразования
     * @return {@link Phone}
     */
    @Mapping(target = "company", ignore = true)
    Phone mapToCompanyChainEntity(PhoneCreateDto phoneDto);

    /**
     * Устанавливает дополнительные поля в объект {@link Phone}
     *
     * @param phone Объект Phone для установки данных
     * @param company Объект Company, представляющий компанию
     * @return Обновленный {@link Phone}
     */
    default Phone setAdditionalFields(Phone phone, Company company) {
        phone.setCompany(company);
        return phone;
    }
}

