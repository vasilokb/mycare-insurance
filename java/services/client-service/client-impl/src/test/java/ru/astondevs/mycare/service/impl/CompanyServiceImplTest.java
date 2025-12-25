package ru.astondevs.mycare.service.impl;

import static org.junit.Assert.assertThrows;
import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.mockito.ArgumentMatchers.any;
import static org.mockito.ArgumentMatchers.eq;
import static org.mockito.Mockito.doNothing;
import static org.mockito.Mockito.never;
import static org.mockito.Mockito.times;
import static org.mockito.Mockito.verify;
import static org.mockito.Mockito.verifyNoInteractions;
import static org.mockito.Mockito.when;
import static ru.astondevs.mycare.utils.dto.request.UpdateAddressForCompanyDtoUtil.getUpdateAddressDto;
import static ru.astondevs.mycare.utils.dto.response.CompanyResponseInfoDtoUtil.getCompanyResponseInfoDto;

import java.util.List;
import java.util.Optional;
import java.util.UUID;
import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Nested;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;
import ru.astondevs.mycare.dto.address.request.UpdateAddressForCompanyRequestDto;
import ru.astondevs.mycare.dto.company.UpdateCompanyRequestDto;
import ru.astondevs.mycare.dto.company.response.CompanyResponseInfoDto;
import ru.astondevs.mycare.exception.AddressNotFoundException;
import ru.astondevs.mycare.exception.CompanyNotFoundException;
import ru.astondevs.mycare.mapper.AddressMapper;
import ru.astondevs.mycare.mapper.ClientMapper;
import ru.astondevs.mycare.mapper.CompanyMapper;
import ru.astondevs.mycare.mapper.DocumentMapper;
import ru.astondevs.mycare.model.entity.Address;
import ru.astondevs.mycare.model.entity.Company;
import ru.astondevs.mycare.model.entity.CompanyAddress;
import ru.astondevs.mycare.model.projection.AddressProjection;
import ru.astondevs.mycare.model.projection.DetailedCompanyInformationProjection;
import ru.astondevs.mycare.model.projection.DocumentProjection;
import ru.astondevs.mycare.model.projection.EmployeeProjection;
import ru.astondevs.mycare.model.projection.RepresentativeBioAndPassportProjection;
import ru.astondevs.mycare.repository.AddressRepository;
import ru.astondevs.mycare.repository.CompanyRepository;
import ru.astondevs.mycare.repository.DocumentsRepository;
import ru.astondevs.mycare.repository.RepresentativeRepository;
import ru.astondevs.mycare.starterexceptionhandler.exception.NotFoundException;
import ru.astondevs.mycare.utils.ConstUtil;
import ru.astondevs.mycare.utils.dto.request.UpdateCompanyRequestDtoUtil;
import ru.astondevs.mycare.utils.dto.response.AddressResponseDtoUtil;
import ru.astondevs.mycare.utils.dto.response.CompanyResponseInfoDtoUtil;
import ru.astondevs.mycare.utils.dto.response.DocumentResponseInfoDtoUtil;
import ru.astondevs.mycare.utils.dto.response.EmployeeResponceDtoUtil;

@ExtendWith(MockitoExtension.class)
@DisplayName("Тестирование CompanyServiceImpl")
public class CompanyServiceImplTest {

    @Mock
    private CompanyRepository companyRepository;

    @Mock
    private AddressRepository addressRepository;

    @InjectMocks
    private CompanyServiceImpl companyService;

    @Mock
    private RepresentativeRepository representativeRepository;

    @Mock
    private DocumentsRepository documentsRepository;

    @Mock
    private ClientMapper clientMapper;

    @Mock
    private CompanyMapper companyMapper;

    @Mock
    private AddressMapper addressMapper;

    @Mock
    private DocumentMapper documentMapper;

    @Mock
    private RepresentativeBioAndPassportProjection detailedRepresentativeInfoProjection;

    @Mock
    private DetailedCompanyInformationProjection detailedCompanyInfoProjection;

    @Mock
    private EmployeeProjection employeeProjectionOne;

    @Mock
    private EmployeeProjection employeeProjectionTwo;

    @Mock
    private DocumentProjection documentProjectionOne;

    @Mock
    private DocumentProjection documentProjectionTwo;

    @Mock
    private AddressProjection addressProjectionOne;

    @Mock
    private AddressProjection addressProjectionTwo;

    @Nested
    @DisplayName("Тесты для updateAddress")
    class UpdateAddressTests {

        private final UpdateAddressForCompanyRequestDto dto = getUpdateAddressDto();
        private final Company company = new Company();

        @Test
        @DisplayName("Тест проверяет успешное обновление адреса")
        void updateAddress_WhenCompanyAndAddressExist_UpdatesAndReturnsResponse() {
            UUID companyId = UUID.randomUUID();

            UpdateAddressForCompanyRequestDto requestDto = getUpdateAddressDto();

            CompanyAddress companyAddress = new CompanyAddress();
            Address address = new Address();
            address.setId(UUID.randomUUID());
            companyAddress.setAddress(address);
            company.setCompanyAddresses(List.of(companyAddress));

            when(companyRepository.findById(companyId)).thenReturn(Optional.of(company));

            AddressNotFoundException exception = assertThrows(AddressNotFoundException.class, () ->
                companyService.updateAddress(companyId, requestDto));

            assertEquals("Адрес не найден", exception.getMessage());

            verify(companyRepository).findById(companyId);
            verifyNoInteractions(companyMapper);
            verifyNoInteractions(addressRepository);
        }

        @Test
        @DisplayName("Тест проверяет выбрасывание исключения если компания не найдена")
        void updateAddress_WhenCompanyNotFound_ThrowsNotFoundException() {
            when(companyRepository.findById(ConstUtil.TEST_COMPANY_ID1)).thenReturn(
                Optional.empty());

            CompanyNotFoundException ex = assertThrows(CompanyNotFoundException.class,
                () -> companyService.updateAddress(ConstUtil.TEST_COMPANY_ID1, dto));

            assertEquals(ConstUtil.COMPANY_NOT_FOUND_MESSAGE, ex.getMessage());
            verify(companyRepository).findById(ConstUtil.TEST_COMPANY_ID1);
            verifyNoInteractions(companyMapper, addressRepository);
        }

        @Test
        @DisplayName("Тест проверяет выбрасывание исключения если адресс не найден")
        void updateAddress_WhenAddressIsNull_ThrowsNotFoundException() {
            when(companyRepository.findById(ConstUtil.TEST_COMPANY_ID1)).thenReturn(
                Optional.of(company));

            AddressNotFoundException ex = assertThrows(AddressNotFoundException.class,
                () -> companyService.updateAddress(ConstUtil.TEST_COMPANY_ID1, dto));

            assertEquals(ConstUtil.ADDRESS_NOT_FOUND, ex.getMessage());
            verify(companyRepository).findById(ConstUtil.TEST_COMPANY_ID1);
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
            when(companyRepository.findById(ConstUtil.TEST_COMPANY_ID1)).thenReturn(
                Optional.of(company));
            doNothing().when(companyMapper).toEntity(dto, company);
            when(companyRepository.save(company)).thenReturn(company);

            companyService.updateCompany(ConstUtil.TEST_COMPANY_ID1, dto);

            verify(companyRepository).findById(ConstUtil.TEST_COMPANY_ID1);
            verify(companyMapper).toEntity(dto, company);
            verify(companyRepository).save(company);
        }

        @Test
        @DisplayName("Тест проверяет выбрасывание исключения если компания не найдена")
        void updateCompany_WhenCompanyNotFound_ThrowsNotFoundException() {
            when(companyRepository.findById(ConstUtil.TEST_COMPANY_ID1)).thenReturn(
                Optional.empty());

            NotFoundException ex = assertThrows(NotFoundException.class,
                () -> companyService.updateCompany(ConstUtil.TEST_COMPANY_ID1, dto));

            assertEquals(ConstUtil.COMPANY_NOT_FOUND_MESSAGE, ex.getMessage());
            verify(companyRepository).findById(ConstUtil.TEST_COMPANY_ID1);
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
            when(companyRepository.findById(ConstUtil.TEST_COMPANY_ID1)).thenReturn(
                Optional.of(company));
            when(companyMapper.toCompanyInfoDto(company)).thenReturn(expectedDto);

            CompanyResponseInfoDto result = companyService.getCompanyById(
                ConstUtil.TEST_COMPANY_ID1);

            Assertions.assertNotNull(result);
            assertEquals(expectedDto, result);
            verify(companyRepository).findById(ConstUtil.TEST_COMPANY_ID1);
            verify(companyMapper).toCompanyInfoDto(company);
        }

        @Test
        @DisplayName("Тест проверяет выбрасывание исключения если компания не найдена")
        void getCompanyById_WhenCompanyNotFound_ThrowsNotFoundException() {
            when(companyRepository.findById(ConstUtil.TEST_COMPANY_ID1)).thenReturn(
                Optional.empty());

            CompanyNotFoundException ex = assertThrows(CompanyNotFoundException.class,
                () -> companyService.getCompanyById(ConstUtil.TEST_COMPANY_ID1));

            assertEquals(ConstUtil.COMPANY_NOT_FOUND_MESSAGE, ex.getMessage());
            verify(companyRepository).findById(ConstUtil.TEST_COMPANY_ID1);
            verifyNoInteractions(companyMapper);
        }
    }

    @Nested
    @DisplayName("Тесты для getDetailedInformationAboutAttachedCompanyById")
    class GetDetailedInformationAboutAttachedCompanyByIdTests {

        UUID companyId = UUID.randomUUID();

        @Test
        @DisplayName("Успешно получает данные и возвращает DTO")
        void shouldGetDetailedInformationAboutAttachedCompanyById() {
            when(representativeRepository.getRepresentativeInfoByCompanyId(companyId))
                .thenReturn(Optional.of(detailedRepresentativeInfoProjection));
            when(companyRepository.findDetailedCompanyInformationById(companyId))
                .thenReturn(Optional.of(detailedCompanyInfoProjection));
            when(documentsRepository.getDocumentsByCompanyId(companyId))
                .thenReturn(List.of(documentProjectionOne, documentProjectionTwo));
            when(addressRepository.getAllCompanyAddressesByCompanyId(companyId))
                .thenReturn(List.of(addressProjectionOne, addressProjectionTwo));
            when(representativeRepository.getAllEmployeesByCompanyId(companyId))
                .thenReturn(List.of(employeeProjectionOne, employeeProjectionTwo));

            var employeeDtoOne = EmployeeResponceDtoUtil.getDetailedCompanyInfoEmployees();
            var employeeDtoTwo = EmployeeResponceDtoUtil.getDetailedCompanyInfoEmployees();

            var documentDtoOne = DocumentResponseInfoDtoUtil.getDetailedCompanyInfoDocumentDto();
            var documentDtoTwo = DocumentResponseInfoDtoUtil.getDetailedCompanyInfoDocumentDto();

            var addressDtoOne = AddressResponseDtoUtil.getDetailedCompanyInfoAddressDto();
            var addressDtoTwo = AddressResponseDtoUtil.getDetailedCompanyInfoAddressDto();

            when(clientMapper.toEmployeesDto(employeeProjectionOne)).thenReturn(employeeDtoOne);
            when(clientMapper.toEmployeesDto(employeeProjectionTwo)).thenReturn(employeeDtoTwo);
            when(documentMapper.toDetailedCompanyDocumentInfoDto(documentProjectionOne))
                .thenReturn(documentDtoOne);
            when(documentMapper.toDetailedCompanyDocumentInfoDto(documentProjectionTwo))
                .thenReturn(documentDtoTwo);
            when(addressMapper.toDetailedCompanyAddressInfoDto(addressProjectionOne))
                .thenReturn(addressDtoOne);
            when(addressMapper.toDetailedCompanyAddressInfoDto(addressProjectionTwo))
                .thenReturn(addressDtoTwo);

            var expectedDetailedCompanyInfoResponseDto =
                CompanyResponseInfoDtoUtil.getDetailedCompanyInfoResponseDto();

            when(companyMapper.detailedCompanyInformationToDto(
                eq(detailedCompanyInfoProjection),
                eq(detailedRepresentativeInfoProjection),
                eq(List.of(addressDtoOne, addressDtoTwo)),
                eq(List.of(documentDtoOne, documentDtoTwo)),
                eq(List.of(employeeDtoOne, employeeDtoTwo))))
                .thenReturn(expectedDetailedCompanyInfoResponseDto);

            var actualDetailedCompanyInfoResponseDto =
                companyService.getDetailedInformationAboutAttachedCompanyById(companyId);

            Assertions.assertNotNull(actualDetailedCompanyInfoResponseDto);

            Assertions.assertSame(expectedDetailedCompanyInfoResponseDto,
                actualDetailedCompanyInfoResponseDto);

            verify(clientMapper, times(2)).toEmployeesDto(any());

            verify(documentMapper, times(2))
                .toDetailedCompanyDocumentInfoDto(any());

            verify(addressMapper, times(2))
                .toDetailedCompanyAddressInfoDto(any());

            verify(companyMapper).detailedCompanyInformationToDto(
                detailedCompanyInfoProjection,
                detailedRepresentativeInfoProjection,
                List.of(addressDtoOne, addressDtoTwo),
                List.of(documentDtoOne, documentDtoTwo),
                List.of(employeeDtoOne, employeeDtoTwo));
        }

        @Test
        @DisplayName("getRepresentativeInfoByCompanyId Выбрасывает CompanyNotFoundException" +
                     " если при получении информации по представителю не находит нужного companyId")
        void getRepresentativeInfoByCompanyIdShouldThrowCompanyNotFoundIfCompanyNotFound() {
            when(representativeRepository.getRepresentativeInfoByCompanyId(companyId))
                .thenReturn(Optional.empty());

            CompanyNotFoundException ex = assertThrows(
                CompanyNotFoundException.class,
                () -> companyService.getDetailedInformationAboutAttachedCompanyById(companyId)
            );

            assertEquals(ConstUtil.COMPANY_NOT_FOUND_MESSAGE, ex.getMessage());

            verify(representativeRepository).getRepresentativeInfoByCompanyId(companyId);
            verifyNoInteractions(companyRepository, documentsRepository, addressRepository,
                clientMapper, documentMapper, addressMapper, companyMapper);
        }

        @Test
        @DisplayName("findDetailedCompanyInformationById Выбрасывает CompanyNotFoundException" +
                     " если при получении информации по компании не находит нужного companyId")
        void findDetailedCompanyInformationByIdShouldThrowCompanyNotFoundIfCompanyNotFound() {
            when(representativeRepository.getRepresentativeInfoByCompanyId(companyId))
                .thenReturn(Optional.of(detailedRepresentativeInfoProjection));

            when(companyRepository.findDetailedCompanyInformationById(companyId))
                .thenReturn(Optional.empty());

            CompanyNotFoundException ex = assertThrows(
                CompanyNotFoundException.class,
                () -> companyService.getDetailedInformationAboutAttachedCompanyById(companyId)
            );

            assertEquals(ConstUtil.COMPANY_NOT_FOUND_MESSAGE, ex.getMessage());

            verify(companyRepository).findDetailedCompanyInformationById(companyId);
            verifyNoInteractions(documentsRepository, addressRepository,
                clientMapper, documentMapper, addressMapper, companyMapper);
        }

    }

}
