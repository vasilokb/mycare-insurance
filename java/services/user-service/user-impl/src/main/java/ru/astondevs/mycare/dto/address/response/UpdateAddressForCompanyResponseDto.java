package ru.astondevs.mycare.dto.address.response;

import java.util.UUID;
import lombok.Builder;

/**
 * DTO для вывода информаций об успешном изменений адреса компаний
 *
 * @author Ruslan Radevich
 */
@Builder
public record UpdateAddressForCompanyResponseDto(

    UUID id,
    String message

) {


}
