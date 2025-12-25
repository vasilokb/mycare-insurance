package ru.astondevs.mycare.controller.impl;

import static net.logstash.logback.argument.StructuredArguments.keyValue;

import java.util.List;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.validation.annotation.Validated;
import org.springframework.web.bind.annotation.RestController;
import ru.astondevs.mycare.controller.contract.RepresentativeController;
import ru.astondevs.mycare.dto.companyemployee.response.CorporateClientResponseDto;
import ru.astondevs.mycare.dto.representative.response.CompaniesIdResponseDto;
import ru.astondevs.mycare.dto.representative.response.RepresentativeUnattachedCompaniesResponseDto;
import ru.astondevs.mycare.service.RepresentativeService;

@RestController
@RequiredArgsConstructor
@Validated
@Slf4j
public class RepresentativeControllerImpl implements RepresentativeController {

    private final RepresentativeService representativeService;

    @Override
    public List<RepresentativeUnattachedCompaniesResponseDto> getUnattachedCompanies() {
        log.info("Получен запрос на просмотр списка юр. лиц, доступных для прикрепления");

        return representativeService.getUnattachedCompanies();
    }

    @Override
    public CompaniesIdResponseDto detachCompaniesByInsuranceSpecialistCc(
        CompaniesIdResponseDto companiesIds) {
        log.info("Получен запрос на открепление компаний от страхового специалиста",
            keyValue("companyIds", companiesIds.companiesIds()));

        return representativeService.detachCompaniesByInsuranceSpecialistCc(companiesIds);
    }

    @Override
    public List<CorporateClientResponseDto> getClientsForCurrentEmployee() {
        log.info("Получен запрос на получение списка клиентов для текущего сотрудника");

        return representativeService.getClientsForCurrentEmployee();
    }

    @Override
    public CompaniesIdResponseDto attachCompanies(CompaniesIdResponseDto companiesIds) {
        log.info("Получен запрос на прикрепление компаний к страховому специалисту",
            keyValue("companyIds", companiesIds.companiesIds()));

        return representativeService.attachCompaniesInsuranceSpecialistCc(companiesIds);
    }
}
