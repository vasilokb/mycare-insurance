package ru.astondevs.mycare.mapper.address;

import org.mapstruct.Mapper;
import org.mapstruct.Mapping;
import ru.astondevs.mycare.dto.address.AddressCreateDto;
import ru.astondevs.mycare.model.entity.Address;
import ru.astondevs.mycare.model.entity.Company;
import ru.astondevs.mycare.service.chain.company.CompanyChainPart;

/**
 * Маппер для преобразования {@linkplain AddressCreateDto} и {@linkplain Address}
 *
 * @author Egor Chagorov
 * @see CompanyChainPart
 */
@Mapper(componentModel = "spring")
public interface AddressChainCompanyMapper {

    /**
     * Преобразует {@link AddressCreateDto} в {@link Address}
     *
     * @param addressDto Объект AddressDto для преобразования
     * @return {@link Address}
     */
    @Mapping(target = "company", ignore = true)
    Address mapToChainEntityWithCompany(AddressCreateDto addressDto);

    /**
     * Преобразует {@link AddressCreateDto} в {@link Address} и устанавливает {@link Company компанию}
     *
     * @param addressDto Объект AddressDto для преобразования
     * @param company    Объект Company, представляющий компанию
     * @return Обновленный объект {@link Address} с установленной компанией
     */
    default Address mapToEntityWithCompany(AddressCreateDto addressDto, Company company) {
        Address address = mapToChainEntityWithCompany(addressDto);
        address.setCompany(company);

        return address;
    }
}
