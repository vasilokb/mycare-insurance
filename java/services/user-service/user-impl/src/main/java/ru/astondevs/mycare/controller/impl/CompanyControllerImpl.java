package ru.astondevs.mycare.controller.impl;

import static net.logstash.logback.argument.StructuredArguments.keyValue;
import static ru.astondevs.mycare.util.ConstantsUtil.COMPANY_ID;
import static ru.astondevs.mycare.util.ConstantsUtil.USER_ID;

import java.util.UUID;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.web.bind.annotation.RestController;
import ru.astondevs.mycare.controller.CompanyController;
import ru.astondevs.mycare.dto.address.request.UpdateAddressForCompanyRequestDto;
import ru.astondevs.mycare.dto.address.response.UpdateAddressForCompanyResponseDto;
import ru.astondevs.mycare.dto.company.UpdateCompanyRequestDto;
import ru.astondevs.mycare.dto.company.response.CompanyResponseInfoDto;
import ru.astondevs.mycare.service.CompanyService;

@Slf4j
@RestController
@RequiredArgsConstructor
public class CompanyControllerImpl implements CompanyController {

    private final CompanyService companyService;

    @Override
    public UpdateAddressForCompanyResponseDto updateAddressForCompany(UUID userId,
        UpdateAddressForCompanyRequestDto addressDto) {
        log.info("Обновление адреса компании",
            keyValue(USER_ID, userId.toString()),
            keyValue("updateAddressForCompanyRequestDto", addressDto.toString()));

        return companyService.updateAddress(userId, addressDto);
    }

    @Override
    public void updateCompany(UUID userId, UpdateCompanyRequestDto companyDto) {
        companyService.updateCompany(userId, companyDto);
        log.info("Обновление компании",
            keyValue(USER_ID, userId.toString()),
            keyValue("updateCompanyRequestDto", companyDto.toString()));

    }

    @Override
    public CompanyResponseInfoDto getCompanyById(UUID companyId) {
        log.info("Запрос компании по идентификатору",
            keyValue(COMPANY_ID, companyId.toString()));

        return companyService.getCompanyById(companyId);
    }
}
