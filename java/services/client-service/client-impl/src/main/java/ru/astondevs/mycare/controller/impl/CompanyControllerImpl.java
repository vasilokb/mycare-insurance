package ru.astondevs.mycare.controller.impl;

import static net.logstash.logback.argument.StructuredArguments.keyValue;
import static ru.astondevs.mycare.util.ConstantsUtil.COMPANY_ID;

import java.util.UUID;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.validation.annotation.Validated;
import org.springframework.web.bind.annotation.RestController;
import ru.astondevs.mycare.controller.contract.CompanyController;
import ru.astondevs.mycare.dto.address.request.UpdateAddressForCompanyRequestDto;
import ru.astondevs.mycare.dto.address.response.UpdateAddressForCompanyResponseDto;
import ru.astondevs.mycare.dto.company.UpdateCompanyRequestDto;
import ru.astondevs.mycare.dto.company.response.CompanyResponseInfoDto;
import ru.astondevs.mycare.dto.company.response.DetailedCompanyInfoResponseDto;
import ru.astondevs.mycare.service.CompanyService;

@RestController
@RequiredArgsConstructor
@Validated
@Slf4j
public class CompanyControllerImpl implements CompanyController {

    private final CompanyService companyService;

    @Override
    public UpdateAddressForCompanyResponseDto updateAddressForCompany(
        UUID companyId, UpdateAddressForCompanyRequestDto addressDto) {

        log.info("Запрос на обновление адреса компании",
            keyValue(COMPANY_ID, companyId),
            keyValue("updateAddressForCompanyRequestDto", addressDto));

        return companyService.updateAddress(companyId, addressDto);
    }

    @Override
    public void updateCompany(UUID companyId, UpdateCompanyRequestDto request) {

        log.info("Запрос на обновление информации о компании",
            keyValue(COMPANY_ID, companyId),
            keyValue("updateCompanyRequestDto", request));

        companyService.updateCompany(companyId, request);
    }

    @Override
    public CompanyResponseInfoDto getCompanyById(UUID companyId) {

        log.info("Запрос на получение информации о компании",
            keyValue(COMPANY_ID, companyId));

        return companyService.getCompanyById(companyId);
    }

    @Override
    public DetailedCompanyInfoResponseDto viewDetailedInformationAboutAttachedCompanyById(
        UUID companyId) {

        log.info("Запрос на получение подробной информации о прикреплённой компании",
            keyValue(COMPANY_ID, companyId));

        return companyService.getDetailedInformationAboutAttachedCompanyById(companyId);
    }

}
