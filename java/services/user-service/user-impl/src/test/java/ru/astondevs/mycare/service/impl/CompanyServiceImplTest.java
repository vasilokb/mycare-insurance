package ru.astondevs.mycare.service.impl;

import java.util.Optional;
import java.util.UUID;
import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Nested;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;
import ru.astondevs.mycare.dto.address.request.UpdateAddressForCompanyRequestDto;
import ru.astondevs.mycare.dto.address.response.UpdateAddressForCompanyResponseDto;
import ru.astondevs.mycare.dto.company.UpdateCompanyRequestDto;
import ru.astondevs.mycare.dto.company.response.CompanyResponseInfoDto;
import ru.astondevs.mycare.exception.AddressNotFoundException;
import ru.astondevs.mycare.exception.CompanyNotFoundException;
import ru.astondevs.mycare.mapper.CompanyMapper;
import ru.astondevs.mycare.model.entity.Address;
import ru.astondevs.mycare.model.entity.Company;
import ru.astondevs.mycare.repository.AddressRepository;
import ru.astondevs.mycare.repository.CompanyRepository;
import ru.astondevs.mycare.starterexceptionhandler.exception.NotFoundException;
import ru.astondevs.mycare.util.ConstantsUtil;
import ru.astondevs.mycare.utils.dto.request.UpdateCompanyRequestDtoUtil;

import static org.junit.Assert.assertThrows;
import static org.mockito.ArgumentMatchers.any;
import static org.mockito.Mockito.doNothing;
import static org.mockito.Mockito.never;
import static org.mockito.Mockito.verify;
import static org.mockito.Mockito.verifyNoInteractions;
import static org.mockito.Mockito.when;
import static ru.astondevs.mycare.utils.dto.request.UpdateAddressForCompanyDtoUtil.getUpdateAddressDto;
import static ru.astondevs.mycare.utils.dto.response.CompanyResponseInfoDtoUtil.getCompanyResponseInfoDto;

@ExtendWith(MockitoExtension.class)
@DisplayName("Тестирование CompanyServiceImpl")
public class CompanyServiceImplTest {

    @Mock
    private CompanyRepository companyRepository;

    @Mock
    private AddressRepository addressRepository;

    @Mock
    private CompanyMapper companyMapper;

    @InjectMocks
    private CompanyServiceImpl companyService;

    private final UUID userId = UUID.randomUUID();

    @Nested
    @DisplayName("Тесты для updateAddress")
    class UpdateAddressTests {

        private final UpdateAddressForCompanyRequestDto dto = getUpdateAddressDto();
        private final Address address = new Address();
        private final Company company = new Company();

        @BeforeEach
        void setUp() {
            company.setAddress(address);
        }

        @Test
        @DisplayName("Тест проверяет успешное обновление адреса")
        void updateAddress_WhenCompanyAndAddressExist_UpdatesAndReturnsResponse() {
            when(companyRepository.findById(userId)).thenReturn(Optional.of(company));
            doNothing().when(companyMapper).toEntity(dto, address);
            when(addressRepository.save(address)).thenReturn(address);

            UpdateAddressForCompanyResponseDto response =
                companyService.updateAddress(userId, dto);

            Assertions.assertNotNull(response);
            Assertions.assertEquals(address.getId(), response.id());
            Assertions.assertEquals(ConstantsUtil.DATA_CHANGED_SUCCESSFULLY, response.message());
            verify(companyRepository).findById(userId);
            verify(companyMapper).toEntity(dto, address);
            verify(addressRepository).save(address);
        }

        @Test
        @DisplayName("Тест проверяет выбрасывание исключения если компания не найдена")
        void updateAddress_WhenCompanyNotFound_ThrowsNotFoundException() {
            when(companyRepository.findById(userId)).thenReturn(Optional.empty());

                CompanyNotFoundException ex = assertThrows(CompanyNotFoundException.class,
                () -> companyService.updateAddress(userId, dto));

            Assertions.assertEquals(ConstantsUtil.COMPANY_NOT_FOUND, ex.getMessage());
            verify(companyRepository).findById(userId);
            verifyNoInteractions(companyMapper, addressRepository);
        }

        @Test
        @DisplayName("Тест проверяет выбрасывание исключения если адресс не найден")
        void updateAddress_WhenAddressIsNull_ThrowsNotFoundException() {
            company.setAddress(null);
            when(companyRepository.findById(userId)).thenReturn(Optional.of(company));

            AddressNotFoundException ex = assertThrows(AddressNotFoundException.class,
                () -> companyService.updateAddress(userId, dto));

            Assertions.assertEquals(ConstantsUtil.ADDRESS_NOT_FOUND, ex.getMessage());
            verify(companyRepository).findById(userId);
            verifyNoInteractions(companyMapper, addressRepository);
        }
    }

    @Nested
    @DisplayName("Тесты для updateCompany")
    class UpdateCompanyTests {

        private final UpdateCompanyRequestDto dto = UpdateCompanyRequestDtoUtil.getUpdateCompanyRequestDto();
        private final Company company = new Company();

        @Test
        @DisplayName("Тест проверяет успешное обновление данных компании")
        void updateCompanySuccess() {
            when(companyRepository.findById(userId)).thenReturn(Optional.of(company));
            doNothing().when(companyMapper).toEntity(dto, company);
            when(companyRepository.save(company)).thenReturn(company);

            companyService.updateCompany(userId, dto);

            verify(companyRepository).findById(userId);
            verify(companyMapper).toEntity(dto, company);
            verify(companyRepository).save(company);
        }

        @Test
        @DisplayName("Тест проверяет выбрасывание исключения если компания не найдена")
        void updateCompany_WhenCompanyNotFound_ThrowsNotFoundException() {
            when(companyRepository.findById(userId)).thenReturn(Optional.empty());

            NotFoundException ex = assertThrows(NotFoundException.class,
                () -> companyService.updateCompany(userId, dto));

            Assertions.assertEquals(ConstantsUtil.COMPANY_NOT_FOUND, ex.getMessage());
            verify(companyRepository).findById(userId);
            verifyNoInteractions(companyMapper);
            verify(companyRepository, never()).save(any());
        }
    }

    @Nested
    @DisplayName("Тесты для getCompanyById")
    class GetCompanyByIdTests {

        private final Company company = new Company();
        private final CompanyResponseInfoDto expectedDto = getCompanyResponseInfoDto();

        @Test
        @DisplayName("Тест проверяет успешное получение компании по ID")
        void getCompanyById_WhenCompanyExists_ReturnsCompanyInfo() {
            when(companyRepository.findById(userId)).thenReturn(Optional.of(company));
            when(companyMapper.toCompanyInfoDto(company)).thenReturn(expectedDto);

            CompanyResponseInfoDto result = companyService.getCompanyById(userId);

            Assertions.assertNotNull(result);
            Assertions.assertEquals(expectedDto, result);
            verify(companyRepository).findById(userId);
            verify(companyMapper).toCompanyInfoDto(company);
        }

        @Test
        @DisplayName("Тест проверяет выбрасывание исключения если компания не найдена")
        void getCompanyById_WhenCompanyNotFound_ThrowsNotFoundException() {
            when(companyRepository.findById(userId)).thenReturn(Optional.empty());

            NotFoundException ex = assertThrows(NotFoundException.class,
                () -> companyService.getCompanyById(userId));

            Assertions.assertEquals(ConstantsUtil.COMPANY_NOT_FOUND, ex.getMessage());
            verify(companyRepository).findById(userId);
            verifyNoInteractions(companyMapper);
        }
    }
}
