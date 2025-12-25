package ru.astondevs.mycare;

import io.swagger.v3.oas.annotations.Parameter;
import io.swagger.v3.oas.annotations.tags.Tag;
import jakarta.validation.Valid;
import java.util.UUID;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Component;
import org.springframework.web.bind.annotation.PatchMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import ru.astondevs.mycare.dto.address.AddressAddDto;
import ru.astondevs.mycare.dto.address.AddressForUpdateDto;
import ru.astondevs.mycare.dto.address.AddressToCreateDto;
import ru.astondevs.mycare.dto.address.AddressUpdateDto;
import ru.astondevs.mycare.dto.client.ClientAddressCreateDto;
import ru.astondevs.mycare.dto.id.ClientAddressIdDto;

/**
 * Контроллер для управления адресами
 *
 * <p>Предоставляет API для добавления, обновления и получения адресов для физических лиц и
 * компаний</p>
 *
 * <p>Конечные точки:</p>
 * <ul>
 *     <li>Обновление адреса физического лица</li>
 *     <li>Добавление адреса для физического лица</li>
 *     <li>Добавление адреса для компании</li>
 *     <li>Добавление адреса для клиента</li>
 *     <li>Обновление юридического адреса компании</li>
 * </ul>
 *
 * @author Pavel Zhykhar
 */
@RequestMapping("/api/v1/user-service")
@Tag(name = "AddressController", description = "Контроллер для управления адресом")
public interface AddressControllerAPI {

    @PutMapping("/individuals/{individualId}/addresses/{addressId}")
    ResponseEntity<AddressUpdateDto> updateAddress(
        @PathVariable @Parameter(description = "id пользователя") UUID individualId,
        @PathVariable @Parameter(description = "id адреса") UUID addressId,
        @Valid @RequestBody AddressUpdateDto addressUpdateDto);

    @PostMapping("/individuals/{individualId}/addresses")
    ResponseEntity<Void> addAddressForIndividual(
        @PathVariable @Parameter(description = "id физ.лица") UUID individualId,
        @Valid @RequestBody AddressToCreateDto addressToCreateDto);

    @PostMapping("/address/{companyId}")
    ResponseEntity<Void> add(
        @PathVariable UUID companyId,
        @Valid @RequestBody AddressAddDto dto);

    @PostMapping("/client/address")
    ResponseEntity<ClientAddressIdDto> addAddressForClient(
        @Valid @RequestBody ClientAddressCreateDto dto);

    @PatchMapping("/company/address/{companyId}")
    ResponseEntity<Void> updateCompanyLegalAddress(
        @PathVariable UUID companyId,
        @Valid @RequestBody AddressForUpdateDto dto);
}
