package ru.astondevs.mycare.service;

import jakarta.validation.constraints.NotNull;
import java.util.List;
import ru.astondevs.mycare.dto.companyemployee.response.CorporateClientResponseDto;
import ru.astondevs.mycare.dto.representative.response.CompaniesIdResponseDto;
import ru.astondevs.mycare.dto.representative.response.RepresentativeUnattachedCompaniesResponseDto;

public interface RepresentativeService {

    /**
     * Возвращает список переданных юр. лиц, открепленных от текущего страхового специалиста
     *
     * @return список открепленных компаний
     */
    CompaniesIdResponseDto detachCompaniesByInsuranceSpecialistCc(
        @NotNull CompaniesIdResponseDto companiesIds);

    /**
     * Возвращает список переданных юр. лиц, прикрепленных к текущему страхового специалиста
     *
     * @return список прикрепленных компаний
     */
    CompaniesIdResponseDto attachCompaniesInsuranceSpecialistCc(
        @NotNull CompaniesIdResponseDto companiesIds);


    /**
     * Возвращает список переданных юр.лиц, прикрепленных к текущему страховому специалисту
     *
     * @return список прикрепленных компаний
     */
    List<CorporateClientResponseDto> getClientsForCurrentEmployee();

    List<RepresentativeUnattachedCompaniesResponseDto> getUnattachedCompanies();
}
