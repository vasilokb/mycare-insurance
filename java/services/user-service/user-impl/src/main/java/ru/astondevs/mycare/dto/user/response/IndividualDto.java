package ru.astondevs.mycare.dto.user.response;

import lombok.Getter;
import lombok.experimental.SuperBuilder;
import ru.astondevs.mycare.dto.address.response.AddressResponseDto;

/**
 * DTO для пользователя типа "физическое лицо"
 *
 * @author Mikhail Snikhovskii
 */
@SuperBuilder
@Getter
public class IndividualDto extends BaseUserDto {
    private final AddressResponseDto addressRegistration;
    private final AddressResponseDto addressPost;
}