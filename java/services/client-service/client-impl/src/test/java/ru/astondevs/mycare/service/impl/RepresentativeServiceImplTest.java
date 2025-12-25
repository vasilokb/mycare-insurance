package ru.astondevs.mycare.service.impl;

import static org.assertj.core.api.AssertionsForClassTypes.assertThatThrownBy;
import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertNotNull;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.mockito.ArgumentMatchers.any;
import static org.mockito.Mockito.mockStatic;
import static org.mockito.Mockito.never;
import static org.mockito.Mockito.times;
import static org.mockito.Mockito.verify;
import static org.mockito.Mockito.when;

import java.time.LocalDateTime;
import java.util.Collections;
import java.util.List;
import java.util.UUID;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mapstruct.factory.Mappers;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.MockedStatic;
import org.mockito.Mockito;
import org.mockito.junit.jupiter.MockitoExtension;
import ru.astondevs.mycare.dto.representative.response.CompaniesIdResponseDto;
import ru.astondevs.mycare.exception.ClientNotFoundException;
import ru.astondevs.mycare.exception.CompanyNotFoundException;
import ru.astondevs.mycare.exception.auth.ClientAuthorizationException;
import ru.astondevs.mycare.mapper.CompanyEmployeeMapper;
import ru.astondevs.mycare.mapper.RepresentativeMapper;
import ru.astondevs.mycare.model.entity.Client;
import ru.astondevs.mycare.model.entity.Company;
import ru.astondevs.mycare.model.entity.CompanyEmployee;
import ru.astondevs.mycare.model.entity.Representative;
import ru.astondevs.mycare.model.enums.ClientStatus;
import ru.astondevs.mycare.repository.CompanyEmployeeRepository;
import ru.astondevs.mycare.repository.CompanyRepository;
import ru.astondevs.mycare.repository.RepresentativeRepository;
import ru.astondevs.mycare.security.model.CurrentUser;
import ru.astondevs.mycare.security.utils.SecurityUtils;
import ru.astondevs.mycare.util.ConstantsUtil;
import ru.astondevs.mycare.utils.auth.CurrentUserUtil;

@ExtendWith(MockitoExtension.class)
class RepresentativeServiceImplTest {

    private final CurrentUser currentUser = new CurrentUser(UUID.randomUUID(), UUID.randomUUID(),
        List.of("INSURANCE_SPECIALIST_CC"));

    @Mock
    private RepresentativeRepository representativeRepository;

    @Mock
    private CompanyEmployeeRepository companyEmployeeRepository;

    @Mock
    private CompanyRepository companyRepository;

    @InjectMocks
    private RepresentativeServiceImpl representativeServiceImpl;

    @BeforeEach
    void setUp() {
        RepresentativeMapper representativeMapper = Mappers.getMapper(RepresentativeMapper.class);
        CompanyEmployeeMapper companyEmployeeMapper = Mappers.getMapper(
            CompanyEmployeeMapper.class);

        representativeServiceImpl = new RepresentativeServiceImpl(
            representativeRepository,
            companyEmployeeRepository,
            representativeMapper,
            companyEmployeeMapper,
            companyRepository
        );

        Company company = new Company();
        company.setCreatedAt(LocalDateTime.now());
        company.setInn("1234567890");
        company.setFullName("ООО Ромашка");

        Client client = new Client();
        client.setFirstName("Иван");
        client.setLastName("Иванов");
        client.setMiddleName("Иванович");
        client.setPhone("89001234567");
        client.setStatus(ClientStatus.ACTIVE);

        Representative representative = new Representative();
        representative.setId(UUID.randomUUID());
        representative.setCompany(company);
        representative.setClient(client);

        CompanyEmployee companyEmployee = new CompanyEmployee();
        companyEmployee.setId(UUID.randomUUID());
        companyEmployee.setCompany(company);
    }

    @Test
    @DisplayName("Должен выбросить ClientNotFoundException, если у сотрудника нет прикрепленных клиентов")
    void getClientsForCurrentEmployeeWhenRoleIsNotAllowed() {

        try (
            MockedStatic<SecurityUtils> mockedSecurityUtils = mockStatic(SecurityUtils.class)) {
            mockedSecurityUtils.when(SecurityUtils::getCurrentUser)
                .thenReturn(CurrentUserUtil.getValidCurrentUser());

            mockedSecurityUtils.when(SecurityUtils::getCurrentUser)
                .thenReturn(currentUser);

            assertThatThrownBy(() ->
                representativeServiceImpl.getClientsForCurrentEmployee()
            )
                .isInstanceOf(ClientNotFoundException.class)
                .hasMessage(ConstantsUtil.NO_CLIENTS_FOUND);

            verify(companyEmployeeRepository, times(1))
                .findAllByInsuranceSpecialistEmployeeId(currentUser.userId());
        }
    }

    @Test
    @DisplayName("Должен выбросить ClientNotFoundException, если клиентов не найдено")
    void getClientsForCurrentEmployeeWhenRepositoryReturnsEmptyList() {

        try (
            MockedStatic<SecurityUtils> mockedSecurityUtils = mockStatic(SecurityUtils.class)) {
            mockedSecurityUtils.when(SecurityUtils::getCurrentUser)
                .thenReturn(CurrentUserUtil.getValidCurrentUser());

            mockedSecurityUtils.when(SecurityUtils::getCurrentUser)
                .thenReturn(currentUser);

            when(companyEmployeeRepository.findAllByInsuranceSpecialistEmployeeId(
                currentUser.userId()))
                .thenReturn(Collections.emptyList());

            assertThatThrownBy(() ->
                representativeServiceImpl.getClientsForCurrentEmployee()
            )
                .isInstanceOf(ClientNotFoundException.class)
                .hasMessage(ConstantsUtil.NO_CLIENTS_FOUND);

            verify(companyEmployeeRepository).findAllByInsuranceSpecialistEmployeeId(
                currentUser.userId());
        }
    }

    @Test
    @DisplayName("Тест должен обработать открепление компаний с пустым списком")
    void detachCompaniesByInsuranceSpecialistCc_EmptyListOfCompaniesIds() {

        CompaniesIdResponseDto request = new CompaniesIdResponseDto(List.of());
        try (MockedStatic<SecurityUtils> mockedSecurity = Mockito.mockStatic(SecurityUtils.class)) {
            mockedSecurity.when(SecurityUtils::getCurrentUser)
                .thenReturn(currentUser);
            CompaniesIdResponseDto result = representativeServiceImpl.detachCompaniesByInsuranceSpecialistCc(
                request);
            assertNotNull(result);
            assertEquals(request, result);
            verify(companyEmployeeRepository, never()).detachCompanyByInsuranceSpecialist(any(),
                any());
        }
    }

    @Test
    @DisplayName("Тест должен пробросить ClientAuthorizationException при получении текущего пользователя")
    void detachCompaniesByInsuranceSpecialistCc_GetCurrentUserClientAuthorizationException() {

        CompaniesIdResponseDto request = new CompaniesIdResponseDto(List.of(UUID.randomUUID()));
        try (MockedStatic<SecurityUtils> mockedSecurity = Mockito.mockStatic(SecurityUtils.class)) {
            mockedSecurity.when(SecurityUtils::getCurrentUser)
                .thenThrow(new ClientAuthorizationException("User not authorized"));

            ClientAuthorizationException exception = assertThrows(
                ClientAuthorizationException.class, () ->
                    representativeServiceImpl.detachCompaniesByInsuranceSpecialistCc(request));
            assertEquals("User not authorized", exception.getMessage());
        }
    }

    @Test
    @DisplayName("Тест должен пробросить NullPointerException при возврате null от getCurrentUser")
    void detachCompaniesByInsuranceSpecialistCc_GetCurrentUserReturnNull() {

        CompaniesIdResponseDto request = new CompaniesIdResponseDto(List.of(UUID.randomUUID()));
        try (MockedStatic<SecurityUtils> mockedSecurity = Mockito.mockStatic(SecurityUtils.class)) {
            mockedSecurity.when(SecurityUtils::getCurrentUser).thenReturn(null);

            assertThrows(NullPointerException.class, () ->
                representativeServiceImpl.detachCompaniesByInsuranceSpecialistCc(request));
        }
    }

    @Test
    @DisplayName("Тест должен пробросить CompanyNotFoundException при null или пустом companiesIds")
    void attachCompaniesInsuranceSpecialistCc_NullOrEmptyCompaniesIds() {

        assertThrows(CompanyNotFoundException.class, () ->
            representativeServiceImpl.attachCompaniesInsuranceSpecialistCc(null));

        CompaniesIdResponseDto emptyRequest = new CompaniesIdResponseDto(List.of());
        assertThrows(CompanyNotFoundException.class, () ->
            representativeServiceImpl.attachCompaniesInsuranceSpecialistCc(emptyRequest));
    }

    @Test
    @DisplayName("Тест должен пробросить CompanyNotFoundException если не все компании найдены")
    void attachCompaniesInsuranceSpecialistCc_NotAllCompaniesFound() {
        UUID companyId1 = UUID.randomUUID();
        UUID companyId2 = UUID.randomUUID();
        CompaniesIdResponseDto request = new CompaniesIdResponseDto(
            List.of(companyId1, companyId2));
        try (MockedStatic<SecurityUtils> mockedSecurity = Mockito.mockStatic(SecurityUtils.class)) {
            mockedSecurity.when(SecurityUtils::getCurrentUser).thenReturn(currentUser);

            when(companyRepository.countByIdIn(request.companiesIds())).thenReturn(1L);
            assertThrows(CompanyNotFoundException.class, () ->
                representativeServiceImpl.attachCompaniesInsuranceSpecialistCc(request));
        }
    }

    @Test
    @DisplayName("Тест должен пробросить ClientAuthorizationException при получении текущего пользователя")
    void attachCompaniesInsuranceSpecialistCc_GetCurrentUserThrowsClientAuthorizationException() {
        CompaniesIdResponseDto request = new CompaniesIdResponseDto(List.of(UUID.randomUUID()));
        try (MockedStatic<SecurityUtils> mockedSecurity = Mockito.mockStatic(SecurityUtils.class)) {
            mockedSecurity.when(SecurityUtils::getCurrentUser)
                .thenThrow(new ClientAuthorizationException("User not authorized"));
            assertThrows(ClientAuthorizationException.class, () ->
                representativeServiceImpl.attachCompaniesInsuranceSpecialistCc(request));
        }
    }

    @Test
    @DisplayName("Тест должен пробросить NullPointerException при возврате null от getCurrentUser")
    void attachCompaniesInsuranceSpecialistCc_GetCurrentUserReturnsNull() {
        CompaniesIdResponseDto request = new CompaniesIdResponseDto(List.of(UUID.randomUUID()));
        try (MockedStatic<SecurityUtils> mockedSecurity = Mockito.mockStatic(SecurityUtils.class)) {
            mockedSecurity.when(SecurityUtils::getCurrentUser).thenReturn(null);
            assertThrows(NullPointerException.class, () ->
                representativeServiceImpl.attachCompaniesInsuranceSpecialistCc(request));
        }
    }

    @Test
    @DisplayName("Успешное отсоединение компаний для специалиста по страхованию")
    void detachCompaniesByInsuranceSpecialistCc_Success() {
        List<UUID> companyIds = List.of(UUID.randomUUID(), UUID.randomUUID(), UUID.randomUUID());
        CompaniesIdResponseDto request = new CompaniesIdResponseDto(companyIds);
        try (MockedStatic<SecurityUtils> mockedSecurity = Mockito.mockStatic(SecurityUtils.class)) {
            mockedSecurity.when(SecurityUtils::getCurrentUser).thenReturn(currentUser);
            when(
                companyEmployeeRepository.searchCompanyByEmployeeIdAndCompanyId(
                    currentUser.userId(),
                    companyIds))
                .thenReturn(companyIds.size());

            CompaniesIdResponseDto result = representativeServiceImpl.detachCompaniesByInsuranceSpecialistCc(
                request);

            assertEquals(request, result);
            verify(companyEmployeeRepository, times(companyIds.size()))
                .detachCompanyByInsuranceSpecialist(any(), any(UUID.class));
        }
    }

    @Test
    @DisplayName("Исключение при отсутствии одной из компаний")
    void detachCompaniesByInsuranceSpecialistCc_CompanyNotFound() {
        List<UUID> companyIds = List.of(UUID.randomUUID(), UUID.randomUUID(), UUID.randomUUID());
        CompaniesIdResponseDto request = new CompaniesIdResponseDto(companyIds);
        try (MockedStatic<SecurityUtils> mockedSecurity = Mockito.mockStatic(SecurityUtils.class)) {
            mockedSecurity.when(SecurityUtils::getCurrentUser).thenReturn(currentUser);
            when(
                companyEmployeeRepository.searchCompanyByEmployeeIdAndCompanyId(
                    currentUser.userId(),
                    companyIds))
                .thenReturn(2);

            CompanyNotFoundException exception = assertThrows(CompanyNotFoundException.class,
                () -> representativeServiceImpl.detachCompaniesByInsuranceSpecialistCc(request));
            assertEquals(ConstantsUtil.ANY_COMPANY_NOT_FOUND, exception.getMessage());
            verify(companyEmployeeRepository, never()).detachCompanyByInsuranceSpecialist(any(),
                any(UUID.class));
        }
    }

    @Test
    @DisplayName("Исключение при отсутствии всех компаний")
    void detachCompaniesByInsuranceSpecialistCc_NoCompaniesFound() {
        List<UUID> companyIds = List.of(UUID.randomUUID(), UUID.randomUUID());
        CompaniesIdResponseDto request = new CompaniesIdResponseDto(companyIds);
        try (MockedStatic<SecurityUtils> mockedSecurity = Mockito.mockStatic(SecurityUtils.class)) {
            mockedSecurity.when(SecurityUtils::getCurrentUser).thenReturn(currentUser);
            when(
                companyEmployeeRepository.searchCompanyByEmployeeIdAndCompanyId(
                    currentUser.userId(),
                    companyIds))
                .thenReturn(0);

            CompanyNotFoundException exception = assertThrows(CompanyNotFoundException.class,
                () -> representativeServiceImpl.detachCompaniesByInsuranceSpecialistCc(request));
            assertEquals(ConstantsUtil.ANY_COMPANY_NOT_FOUND, exception.getMessage());
            verify(companyEmployeeRepository, never()).detachCompanyByInsuranceSpecialist(any(),
                any(UUID.class));
        }
    }
}
