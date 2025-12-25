package ru.astondevs.mycare.dto.client.response;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Getter;
import ru.astondevs.mycare.dto.address.response.AddressResponseDto;

/**
 * DTO для пользователя типа "юридическое лицо"
 *
 * @author Mikhail Snikhovskii
 */
@Builder
public record CompanyDto(
    String name,
    String shortName,
    String inn,
    String kpp,
    String ogrn,
    String bank,
    String billNumber,
    AddressResponseDto address) {

}
