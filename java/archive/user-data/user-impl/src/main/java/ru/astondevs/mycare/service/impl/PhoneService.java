package ru.astondevs.mycare.service.impl;

import java.util.List;
import java.util.UUID;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import ru.astondevs.mycare.dto.phone.PhoneAddDto;
import ru.astondevs.mycare.dto.phone.PhoneDto;
import ru.astondevs.mycare.dto.phone.PhoneIdDto;
import ru.astondevs.mycare.dto.phone.PhoneToCreateDto;
import ru.astondevs.mycare.model.entity.Individual;
import ru.astondevs.mycare.model.entity.Phone;
import ru.astondevs.mycare.repository.PhoneRepository;
import ru.astondevs.mycare.service.chain.dto.PhoneProcessDto;
import ru.astondevs.mycare.service.chain.phone.PhoneChainPart;

/**
 * Реализация сервиса для работы с {@linkplain Phone}
 *
 * @author Filipp Stavcev
 */
@Service
@RequiredArgsConstructor
public class PhoneService {

    private final List<PhoneChainPart> chain;
    private final PhoneRepository repository;

    /**
     * Добавляет новый телефон по id {@link Individual}
     *
     * @param individualId     id физ.лица
     * @param phoneToCreateDto DTO с информацией о телефоне
     */
    public void addPhone(UUID individualId, PhoneToCreateDto phoneToCreateDto) {
        PhoneProcessDto dtoForProcess = PhoneProcessDto.builder()
            .individualID(individualId)
            .phoneToCreateDto(phoneToCreateDto)
            .build();

        for (var chainPart : chain) {
            chainPart.process(dtoForProcess);
        }
    }

    /**
     * Добавляет новый телефон
     *
     * @param companyId id компании
     * @param dto       DTO с информацией о телефоне
     */
    public void create(UUID companyId, PhoneDto dto) {
        repository.createPhone(companyId, dto);
    }

    /**
     * Добавляет новый телефон
     *
     * @param dto DTO с информацией о телефоне
     */
    public PhoneIdDto createPhoneToClient(PhoneAddDto dto) {
        return new PhoneIdDto(repository.createPhoneToClient(dto));
    }
}
