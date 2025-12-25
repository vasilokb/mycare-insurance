package ru.astondevs.mycare.service;

import java.util.UUID;
import ru.astondevs.mycare.dto.address.request.UpdateAddressForCompanyRequestDto;
import ru.astondevs.mycare.dto.address.response.UpdateAddressForCompanyResponseDto;
import ru.astondevs.mycare.dto.company.UpdateCompanyRequestDto;
import ru.astondevs.mycare.dto.company.response.CompanyResponseInfoDto;
import ru.astondevs.mycare.dto.company.response.DetailedCompanyInfoResponseDto;
import ru.astondevs.mycare.model.entity.Company;

/**
 * Сервис для работы с {@linkplain Company компаниями}
 *
 * @author Ruslan Radevich
 */
public interface CompanyService {

    /**
     * Метод, который изменяет адрес компаний
     *
     * @return Сообщение об успешном обновлений данных
     */
    UpdateAddressForCompanyResponseDto updateAddress(UUID companyId,
        UpdateAddressForCompanyRequestDto dto);

    /**
     * Метод, который изменяет информацию компании
     */
    void updateCompany(UUID companyId, UpdateCompanyRequestDto dto);

    CompanyResponseInfoDto getCompanyById(UUID companyId);

    DetailedCompanyInfoResponseDto getDetailedInformationAboutAttachedCompanyById(UUID companyId);

}
