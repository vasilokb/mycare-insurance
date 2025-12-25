package ru.astondevs.mycare.service.impl;

import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.mockito.Mockito.any;
import static org.mockito.Mockito.never;
import static org.mockito.Mockito.verify;
import static org.mockito.Mockito.when;

import java.time.LocalDateTime;
import java.util.Optional;
import java.util.UUID;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;
import ru.astondevs.mycare.dto.address.AddressCreateDto;
import ru.astondevs.mycare.dto.company.CompanyGetDto;
import ru.astondevs.mycare.dto.company.CompanyUpdateDto;
import ru.astondevs.mycare.dto.phone.PhoneToCreateDto;
import ru.astondevs.mycare.enums.PhoneType;
import ru.astondevs.mycare.exception.NotFoundException;
import ru.astondevs.mycare.mapper.address.AddressMapper;
import ru.astondevs.mycare.mapper.company.CompanyMapper;
import ru.astondevs.mycare.mapper.phone.PhoneMapper;
import ru.astondevs.mycare.model.entity.Address;
import ru.astondevs.mycare.model.entity.Company;
import ru.astondevs.mycare.model.entity.Phone;
import ru.astondevs.mycare.repository.AddressRepository;
import ru.astondevs.mycare.repository.CompanyRepository;
import ru.astondevs.mycare.repository.PhoneRepository;

/**
 * Модульные тесты для {@linkplain CompanyService}
 *
 * @author Filipp Stavcev
 */
@ExtendWith(MockitoExtension.class)
class CompanyServiceTest {

    private static final int UPDATED = 1;
    private static final int NOT_UPDATED = 0;

    @Mock
    private CompanyRepository companyRepository;

    @Mock
    private CompanyMapper companyMapper;

    @Mock
    private PhoneRepository phoneRepository;

    @Mock
    private AddressRepository addressRepository;

    @Mock
    private AddressMapper addressMapper;

    @Mock
    private PhoneMapper phoneMapper;

    @InjectMocks
    private CompanyService service;

    private UUID companyId;
    private CompanyUpdateDto companyUpdateDto;

    @BeforeEach
    void setUp() {
        companyId = UUID.randomUUID();
        createCompany();
        createAddress();
        createPhone();
        createCompanyGetDto();
        companyUpdateDto = createCompanyUpdateDto();
    }

    /**
     * Тестирует метод {@link CompanyService#getCompanyByCompanyId(UUID)} в случае, если компания не
     * найдена
     * <p>
     * Проверяет, что метод выбрасывает исключение {@link NotFoundException}, если компания с id не
     * найдена
     * </p>
     */
    @Test
    void testGetCompanyByCompanyIdCompanyNotFound() {
        when(companyRepository.findById(companyId)).thenReturn(Optional.empty());

        assertThrows(NotFoundException.class, () -> service.getCompanyByCompanyId(companyId));

        verify(companyRepository).findById(companyId);
        verify(addressRepository, never()).findByCompany(any());
        verify(phoneRepository, never()).findByCompany(any());
        verify(companyMapper, never()).mapToDto(any());
        verify(addressMapper, never()).mapToDto(any());
        verify(phoneMapper, never()).mapToDto(any());
    }

    /**
     * Тестирует метод {@link CompanyService#add(UUID, CompanyUpdateDto)} для успешного обновления
     * компании
     * <p>
     * Проверяет, что метод успешно обновляет компанию
     * </p>
     */
    @Test
    void testAddCompanyUpdated() {
        when(companyRepository.updateCompany(companyId, companyUpdateDto)).thenReturn(UPDATED);

        service.add(companyId, companyUpdateDto);

        verify(companyRepository).updateCompany(companyId, companyUpdateDto);
    }

    /**
     * Тестирует метод {@link CompanyService#add(UUID, CompanyUpdateDto)} в случае неудачного
     * обновления компании
     * <p>
     * Проверяет, что метод выбрасывает исключение {@link NotFoundException}, если обновление
     * компании не удалось (репозиторий вернул 0)
     * </p>
     */
    @Test
    void testAddCompanyUpdateFailed() {
        when(companyRepository.updateCompany(companyId, companyUpdateDto)).thenReturn(NOT_UPDATED);

        assertThrows(NotFoundException.class, () -> service.add(companyId, companyUpdateDto));

        verify(companyRepository).updateCompany(companyId, companyUpdateDto);
    }

    private void createCompany() {
        Company company = new Company();
        company.setCompanyId(UUID.randomUUID());
    }

    private void createAddress() {
        Address address = new Address();
        address.setAddressId(UUID.randomUUID());
    }

    private void createPhone() {
        Phone phone = new Phone();
        phone.setPhoneId(UUID.randomUUID());
        phone.setType(PhoneType.MOBILE);
        phone.setPhone("string");
    }

    private void createCompanyGetDto() {
        CompanyGetDto.builder()
            .address(new AddressCreateDto())
            .phone(new PhoneToCreateDto(PhoneType.MOBILE, "string"))
            .build();
    }

    private CompanyUpdateDto createCompanyUpdateDto() {
        return new CompanyUpdateDto(
            "string",
            "string",
            "string",
            "string",
            "string",
            "string",
            "string",
            LocalDateTime.now(),
            true
        );
    }
}
