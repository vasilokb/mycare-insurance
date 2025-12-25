package ru.astondevs.mycare.service.impl;

import static ru.astondevs.mycare.util.TextConstants.ADDRESS_NOT_UPDATED;

import java.util.List;
import java.util.UUID;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import ru.astondevs.mycare.dto.address.AddressAddDto;
import ru.astondevs.mycare.dto.address.AddressForUpdateDto;
import ru.astondevs.mycare.dto.client.ClientAddressCreateDto;
import ru.astondevs.mycare.service.chain.address.AddressSearchChainPart;
import ru.astondevs.mycare.service.chain.dto.AddressCreateProcessForSearchDto;
import ru.astondevs.mycare.service.chain.dto.IndividualAddressesResponseDto;
import ru.astondevs.mycare.dto.address.AddressToCreateDto;
import ru.astondevs.mycare.dto.address.AddressUpdateDto;
import ru.astondevs.mycare.dto.id.ClientAddressIdDto;
import ru.astondevs.mycare.exception.NotUpdatedException;
import ru.astondevs.mycare.model.entity.Address;
import ru.astondevs.mycare.repository.AddressRepository;
import ru.astondevs.mycare.service.chain.address.AddressCreateChainPart;
import ru.astondevs.mycare.service.chain.address.AddressUpdateChainPart;
import ru.astondevs.mycare.service.chain.dto.AddressCreateProcessDto;
import ru.astondevs.mycare.service.chain.dto.AddressUpdateProcessDto;

/**
 * Реализация сервиса для работы с информацией об {@linkplain Address}
 *
 * @author Filipp Stavcev
 */
@Service
@RequiredArgsConstructor
public class AddressService {

    private static final int UPDATE_FAILED = 0;

    private final List<AddressUpdateChainPart> addressProcessChain;
    private final List<AddressCreateChainPart> addressCreateProcessChain;
    private final List<AddressSearchChainPart> addressSearchChain;
    private final AddressRepository repository;

    /**
     * Получает адреса пользователя по идентификатору
     *
     * @param individualId id физ лица в формате {@link UUID}, который используется для поиска адресов
     * @return Объект {@link IndividualAddressesResponseDto}, содержащий id физ. лица и список его адресов
     */
    public IndividualAddressesResponseDto getAddressesByIndividualId(UUID individualId) {
        AddressCreateProcessForSearchDto processDto = new AddressCreateProcessForSearchDto();
        processDto.setIndividualId(individualId);

        for (AddressSearchChainPart part : addressSearchChain) {
            processDto = part.process(processDto);
        }

        return IndividualAddressesResponseDto.builder()
            .individualId(processDto.getIndividualId())
            .address(processDto.getAddressDto())
            .build();
    }

    /**
     * Обновляет адрес пользователя, выполняя цепочку обработки данных
     *
     * @param individualId id пользователя
     * @param addressId    id адреса
     * @param addressDto   Объект с информацией об адресе
     */
    public void updateAddress(UUID individualId, UUID addressId, AddressUpdateDto addressDto) {
        AddressUpdateProcessDto dtoForUpdateProcess = AddressUpdateProcessDto.builder()
            .individualID(individualId)
            .addressId(addressId)
            .addressUpdateDto(addressDto)
            .build();

        for (var chainPart : addressProcessChain) {
            chainPart.process(dtoForUpdateProcess);
        }
    }

    /**
     * Добавляет адрес для указанного физ.лица
     * Создает объект {@link AddressCreateProcessDto} с заданным id физ.лица и DTO адреса,
     * а затем последовательно передает его через цепочку обработки {@code addressCreateProcessChain}
     *
     * @param individualId        UUID физ.лица, для которого добавляется адрес
     * @param addressToCreateDto  DTO объект, содержащий данные для создания нового адреса
     */
    public void addAddressForIndividual(UUID individualId, AddressToCreateDto addressToCreateDto) {
        AddressCreateProcessDto dtoForCreateProcess = AddressCreateProcessDto.builder()
            .addressId(individualId)
            .addressToCreateDto(addressToCreateDto)
            .build();

        for (var chainPart : addressCreateProcessChain) {
            dtoForCreateProcess = chainPart.process(dtoForCreateProcess);
        }
    }

    /**
     * Добавляет новый адрес
     *
     * @param companyId id компании
     * @param dto DTO с информацией об адресе
     */
    public void create(UUID companyId, AddressAddDto dto) {
        repository.createAddress(companyId, dto);
    }

    /**
     * Добавляет адрес для клиента
     *
     * @param dto Дто для создания адреса клиента
     * @return Дто с id созданного адреса клиента
     */
    public ClientAddressIdDto createAddressForClient(ClientAddressCreateDto dto) {
        return new ClientAddressIdDto(repository.createAddressForClient(dto));
    }

    /**
     * Обновляет адресс компании с типом адреса LEGAL
     *
     * @param companyId Id компании, чей адрес нужно обновить
     * @param dto ДТО адреса с полями для обновления
     */
    public void updateCompanyLegalAddress(UUID companyId, AddressForUpdateDto dto) {
        if (repository.updateLegalAddressForCompany(companyId, dto) == UPDATE_FAILED) {
            throw new NotUpdatedException(ADDRESS_NOT_UPDATED.get());
        }
    }
}
