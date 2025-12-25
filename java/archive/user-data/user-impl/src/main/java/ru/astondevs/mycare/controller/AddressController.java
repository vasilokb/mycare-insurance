package ru.astondevs.mycare.controller;

import io.swagger.v3.oas.annotations.Parameter;
import io.swagger.v3.oas.annotations.tags.Tag;
import jakarta.validation.Valid;
import java.util.UUID;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.validation.annotation.Validated;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PatchMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;
import ru.astondevs.mycare.AddressControllerAPI;
import ru.astondevs.mycare.dto.address.AddressAddDto;
import ru.astondevs.mycare.dto.address.AddressForUpdateDto;
import ru.astondevs.mycare.dto.address.AddressToCreateDto;
import ru.astondevs.mycare.dto.address.AddressUpdateDto;
import ru.astondevs.mycare.dto.client.ClientAddressCreateDto;
import ru.astondevs.mycare.dto.id.ClientAddressIdDto;
import ru.astondevs.mycare.service.chain.dto.IndividualAddressesResponseDto;
import ru.astondevs.mycare.model.entity.Address;
import ru.astondevs.mycare.service.impl.AddressService;

/**
 * Контроллер для управления адресами пользователей
 *
 * @author Filipp Stavcev
 */
@Validated
@RestController
@RequiredArgsConstructor
@RequestMapping("/api/v1/user-service")
@Tag(name = "AddressController", description = "Контроллер для управления адресом")
public class AddressController implements AddressControllerAPI {

    private final AddressService service;

    /**
     * Возвращает адреса пользователя.
     *
     * @param individualId UUID физ. лица
     * @return объект {@link IndividualAddressesResponseDto}, содержащий адреса пользователя
     */
    @GetMapping("/individual/address/{individualId}")
    public ResponseEntity<IndividualAddressesResponseDto> getAddress(
        @PathVariable UUID individualId) {
        return ResponseEntity.ok(service.getAddressesByIndividualId(individualId));
    }

    /**
     * Обновляет адрес пользователя
     *
     * @param individualId     id пользователя
     * @param addressId        id адреса
     * @param addressUpdateDto Объект с информацией об адресе
     * @return Обновленный объект адреса
     */
    @PutMapping("/individuals/{individualId}/addresses/{addressId}")
    public ResponseEntity<AddressUpdateDto> updateAddress(@PathVariable @Parameter(description =
        "id пользователя") UUID individualId,
        @PathVariable @Parameter(description = "id адреса") UUID addressId,
        @Valid @RequestBody AddressUpdateDto addressUpdateDto) {
        service.updateAddress(individualId, addressId, addressUpdateDto);

        return ResponseEntity.status(HttpStatus.NO_CONTENT).build();
    }

    /**
     * Добавляет новый {@link Address} для физ.лица
     *
     * @param individualId       id физ.лица
     * @param addressToCreateDto Объект с информацией о создаваемом адресе
     * @return ResponseEntity с HTTP статусом 201 (Created) в случае успешного добавления адреса
     */
    @PostMapping("/individuals/{individualId}/addresses")
    public ResponseEntity<Void> addAddressForIndividual(
        @PathVariable @Parameter(description = "id физ.лица") UUID individualId,
        @Valid @RequestBody AddressToCreateDto addressToCreateDto) {
        service.addAddressForIndividual(individualId, addressToCreateDto);

        return ResponseEntity.status(HttpStatus.CREATED).build();
    }

    /**
     * Добавляет новый {@link Address} для компании
     *
     * @param companyId id компании
     * @param dto       Объект с информацией о создаваемом адресе
     * @return ResponseEntity с HTTP статусом 201 (Created) в случае успешного добавления адреса
     */
    @PostMapping("/address/{companyId}")
    public ResponseEntity<Void> add(
            @PathVariable UUID companyId,
            @Valid @RequestBody AddressAddDto dto) {
        service.create(companyId, dto);

        return ResponseEntity.ok().build();
    }

    /**
     * Добавляет новый {@linkplain Address} для клиента
     *
     * @param dto ДТО для создания адреса клиента
     * @return ResponseEntity с id созданного адреса
     */
    @PostMapping("/client/address")
    public ResponseEntity<ClientAddressIdDto> addAddressForClient(
        @Valid @RequestBody ClientAddressCreateDto dto) {
        return ResponseEntity.status(HttpStatus.CREATED).body(service.createAddressForClient(dto));
    }


    @PatchMapping("/company/address/{companyId}")
    public ResponseEntity<Void> updateCompanyLegalAddress(
        @PathVariable UUID companyId,
        @Valid @RequestBody AddressForUpdateDto dto) {
        service.updateCompanyLegalAddress(companyId, dto);
        return ResponseEntity.ok().build();
    }
}
