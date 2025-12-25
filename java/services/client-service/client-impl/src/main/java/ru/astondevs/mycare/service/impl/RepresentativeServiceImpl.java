package ru.astondevs.mycare.service.impl;

import java.util.ArrayList;
import java.util.List;
import java.util.Optional;
import java.util.UUID;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import ru.astondevs.mycare.dto.companyemployee.response.CorporateClientResponseDto;
import ru.astondevs.mycare.dto.representative.response.CompaniesIdResponseDto;
import ru.astondevs.mycare.dto.representative.response.RepresentativeUnattachedCompaniesResponseDto;
import ru.astondevs.mycare.exception.ClientNotFoundException;
import ru.astondevs.mycare.exception.CompanyNotFoundException;
import ru.astondevs.mycare.exception.ConflictException;
import ru.astondevs.mycare.mapper.CompanyEmployeeMapper;
import ru.astondevs.mycare.mapper.RepresentativeMapper;
import ru.astondevs.mycare.model.entity.Company;
import ru.astondevs.mycare.model.entity.CompanyEmployee;
import ru.astondevs.mycare.repository.CompanyEmployeeRepository;
import ru.astondevs.mycare.repository.CompanyRepository;
import ru.astondevs.mycare.repository.RepresentativeRepository;
import ru.astondevs.mycare.security.model.CurrentUser;
import ru.astondevs.mycare.security.utils.SecurityUtils;
import ru.astondevs.mycare.service.RepresentativeService;
import ru.astondevs.mycare.util.ConstantsUtil;

@Slf4j
@Service
@RequiredArgsConstructor
public class RepresentativeServiceImpl implements RepresentativeService {

    private final RepresentativeRepository representativeRepository;
    private final CompanyEmployeeRepository companyEmployeeRepository;
    private final RepresentativeMapper representativeMapper;
    private final CompanyEmployeeMapper companyEmployeeMapper;
    private final CompanyRepository companyRepository;

    @Override
    public List<RepresentativeUnattachedCompaniesResponseDto> getUnattachedCompanies() {
        return representativeRepository.findUnattachedCompanies()
            .stream()
            .map(representativeMapper::projectionToDto)
            .toList();
    }

    @Transactional
    @Override
    public CompaniesIdResponseDto detachCompaniesByInsuranceSpecialistCc(
        CompaniesIdResponseDto companiesIds) {
        UUID employeeId = SecurityUtils.getCurrentUser().userId();

        int companyIdFound = companyEmployeeRepository.searchCompanyByEmployeeIdAndCompanyId(
            employeeId, companiesIds.companiesIds());

        if (companyIdFound != companiesIds.companiesIds().size()) {
            throw new CompanyNotFoundException(ConstantsUtil.ANY_COMPANY_NOT_FOUND);
        }

        companiesIds.companiesIds()
            .forEach(companyId -> companyEmployeeRepository
                .detachCompanyByInsuranceSpecialist(employeeId, companyId));

        return companiesIds;
    }

    @Override
    @Transactional
    public CompaniesIdResponseDto attachCompaniesInsuranceSpecialistCc(
        CompaniesIdResponseDto companiesIds) {

        if (companiesIds == null || companiesIds.companiesIds().isEmpty()) {
            throw new CompanyNotFoundException(ConstantsUtil.COMPANY_NOT_FOUND);
        }

        UUID employeeId = SecurityUtils.getCurrentUser().userId();

        long found = companyRepository.countByIdIn(companiesIds.companiesIds());
        if (found != companiesIds.companiesIds().size()) {
            throw new CompanyNotFoundException("Некоторые компании не найдены");
        }

        List<CompanyEmployee> toSave = new ArrayList<>();

        for (UUID companyId : companiesIds.companiesIds()) {

            Optional<CompanyEmployee> existing = companyEmployeeRepository
                .findByCompanyId(companyId);

            CompanyEmployee rep;
            if (existing.isPresent()) {
                rep = existing.get();

                if (!rep.getInsuranceSpecialistCc().equals(employeeId)) {
                    throw new ConflictException(
                        "Компания уже прикреплена к другому специалисту");
                }

                rep.setInsuranceSpecialistCc(employeeId);
            } else {

                rep = CompanyEmployee.builder()
                    .company(Company.builder().id(companyId).build())
                    .insuranceSpecialistCc(employeeId)
                    .build();
            }
            toSave.add(rep);
        }

        companyEmployeeRepository.saveAll(toSave);

        return companiesIds;
    }


    @Transactional(readOnly = true)
    @Override
    public List<CorporateClientResponseDto> getClientsForCurrentEmployee() {

        CurrentUser user = SecurityUtils.getCurrentUser();

        List<CompanyEmployee> corporateClient = companyEmployeeRepository.findAllByInsuranceSpecialistEmployeeId(
            user.userId());

        if (corporateClient.isEmpty()) {
            throw new ClientNotFoundException(ConstantsUtil.NO_CLIENTS_FOUND);
        }

        return corporateClient.stream()
            .map(companyEmployeeMapper::toDto)
            .toList();
    }
}
