package ru.astondevs.mycare.service.chain.dto;

import jakarta.validation.constraints.NotNull;
import io.swagger.v3.oas.annotations.media.Schema;
import jakarta.validation.constraints.NotEmpty;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;
import java.io.Serializable;
import java.util.List;
import java.util.UUID;
import ru.astondevs.mycare.dto.address.AddressCreateDto;

/**
 * DTO для передачи ответа с данными о пользователе и его адреса
 *
 * @author Pavel Zhykhar
 */
@Setter
@Getter
@Builder
@NoArgsConstructor
@AllArgsConstructor
@Schema(description = "Ответ с данными о пользователе и его адресах")
public class IndividualAddressesResponseDto implements Serializable {

    /**
     * Идентификатор физ. лица
     */
    @NotNull(message = "UUID individualId Не может быть пустым.")
    @Schema(description = "Идентификатор пользователя")
    private UUID individualId;

    /**
     * Список адресов физ. лица
     */
    @NotEmpty
    @Schema(description = "Список адресов пользователя")
    private List<AddressCreateDto> address;
}
