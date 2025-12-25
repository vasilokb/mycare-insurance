package ru.astondevs.mycare.dto.user.response;

import lombok.Getter;
import lombok.experimental.SuperBuilder;
import ru.astondevs.mycare.dto.address.response.AddressResponseDto;

/**
 * DTO для пользователя типа "юридическое лицо"
 *
 * @author Mikhail Snikhovskii
 */
@SuperBuilder
@Getter
public class CompanyDto extends BaseUserDto {
    private final String name;
    private final String shortName;
    private final String inn;
    private final String kpp;
    private final String ogrn;
    private final String bank;
    private final String billNumber;
    private final AddressResponseDto address;
}
