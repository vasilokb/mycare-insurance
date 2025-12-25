package ru.astondevs.mycare.dto.company.response;


import java.util.List;
import java.util.UUID;

import lombok.Builder;
import ru.astondevs.mycare.dto.address.response.DetailedCompanyInfoAddressDto;
import ru.astondevs.mycare.dto.client.response.DetailedCompanyInfoEmployeesDto;
import ru.astondevs.mycare.dto.client.response.DetailedCompanyRepresentativeInfoDto;
import ru.astondevs.mycare.dto.document.response.DetailedCompanyInfoDocumentDto;


/**
 * DTO для детальной информации по ЮЛ
 *
 * @param representativeInfo информация о представителе компании
 * @param addresses          список всех адресов офисов
 * @param documents          список всех документов
 * @param employees          список всех сотрудников компании
 * @author Ivan Sakharov
 * @since 10/19/2025
 */

@Builder
public record DetailedCompanyInfoResponseDto(
	UUID companyId,
	String fullName,
	String shortName,
	String inn,
	String ogrn,
	String ogrnDate,
	String kpp,
	List<DetailedCompanyInfoAddressDto> addresses,
	List<DetailedCompanyInfoDocumentDto> documents,
	DetailedCompanyRepresentativeInfoDto representativeInfo,
	List<DetailedCompanyInfoEmployeesDto> employees
) {

}
