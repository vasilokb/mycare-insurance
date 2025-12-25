package ru.astondevs.mycare.service.impl;

import static ru.astondevs.mycare.util.TextConstants.COMPANY_NOT_FOUND;
import static ru.astondevs.mycare.util.TextConstants.COMPANY_NOT_UPDATED;

import java.util.List;
import java.util.Optional;
import java.util.UUID;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import ru.astondevs.mycare.dto.company.CompanyDto;
import ru.astondevs.mycare.dto.company.CompanyGetDto;
import ru.astondevs.mycare.dto.company.CompanyPatchDto;
import ru.astondevs.mycare.dto.company.CompanyUpdateDto;
import ru.astondevs.mycare.exception.NotFoundException;
import ru.astondevs.mycare.exception.NotUpdatedException;
import ru.astondevs.mycare.mapper.address.AddressMapper;
import ru.astondevs.mycare.mapper.company.CompanyMapper;
import ru.astondevs.mycare.mapper.phone.PhoneMapper;
import ru.astondevs.mycare.model.entity.Address;
import ru.astondevs.mycare.model.entity.Company;
import ru.astondevs.mycare.model.entity.Phone;
import ru.astondevs.mycare.repository.AddressRepository;
import ru.astondevs.mycare.repository.CompanyRepository;
import ru.astondevs.mycare.repository.PhoneRepository;
import ru.astondevs.mycare.service.chain.company.CompanyChainPart;
import ru.astondevs.mycare.service.chain.dto.CompanyProcessDto;

/**
 * Реализация сервиса для работы с {@linkplain Company}
 *
 * @author Egor Chagorov
 */
@Service
@RequiredArgsConstructor
public class CompanyService {

    private static final int UPDATE_FAILED = 0;

    private final CompanyRepository companyRepository;
    private final CompanyMapper companyMapper;
    private final List<CompanyChainPart> chain;
    private final PhoneRepository phoneRepository;
    private final AddressRepository addressRepository;
    private final AddressMapper addressMapper;
    private final PhoneMapper phoneMapper;

    /**
     * Получает компанию по id
     *
     * @param companyId id компании в формате UUID
     * @return Объект DTO, представляющий компанию
     * @throws NotFoundException Если компания с указанным id не найдена
     */
    public CompanyGetDto getCompanyByCompanyId(UUID companyId) {
        Company company = getEntity(companyRepository.findById(companyId),
            COMPANY_NOT_FOUND.get(), companyId);

        Address address = getEntity(addressRepository.findByCompany(company),
            "Адрес для компании с id %s не найден", company.getCompanyId());

        Phone phone = getEntity(phoneRepository.findByCompany(company),
            "Телефон для компании с id %s не найден", company.getCompanyId());

        return companyMapper.mapToDto(company).toBuilder()
            .address(addressMapper.mapToDto(address))
            .phone(phoneMapper.mapToDto(phone))
            .build();
    }

    /**
     * Добавляет новую компанию
     *
     * @param companyDto Объект DTO компании для добавления
     */
    public void addCompany(CompanyDto companyDto) {
        CompanyProcessDto companyProcessDto = CompanyProcessDto
            .builder()
            .companyDto(companyDto)
            .build();

        for (var chainPart : chain) {
            chainPart.process(companyProcessDto);
        }
    }

    /**
     * Обновляет компанию
     *
     * @param companyId id компании
     * @param dto       Объект DTO компании для обновления
     */
    public void add(UUID companyId, CompanyUpdateDto dto) {
        if (companyRepository.updateCompany(companyId, dto) == UPDATE_FAILED) {
            throw new NotFoundException(COMPANY_NOT_FOUND.get());
        }
    }

    /**
     * Обновляет данные компании
     *
     * @param companyId Id компании для обновления
     * @param dto Дто для обновления компании
     */
    public void update(UUID companyId, CompanyPatchDto dto) {
        if (companyRepository.updateForPatch(companyId, dto) == UPDATE_FAILED) {
            throw new NotUpdatedException(COMPANY_NOT_UPDATED.get());
        }
    }

    private <T> T getEntity(Optional<T> entity, String errorMessage, Object... args) {
        return entity.orElseThrow(() -> new NotFoundException(String.format(errorMessage, args)));
    }
}
