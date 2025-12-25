package ru.astondevs.mycare.mapper;

import java.util.List;
import org.mapstruct.Mapper;
import org.mapstruct.Mapping;
import org.mapstruct.MappingTarget;
import ru.astondevs.mycare.dto.address.request.UpdateAddressForCompanyRequestDto;
import ru.astondevs.mycare.dto.address.response.DetailedCompanyInfoAddressDto;
import ru.astondevs.mycare.dto.client.response.DetailedCompanyInfoEmployeesDto;
import ru.astondevs.mycare.dto.company.UpdateCompanyRequestDto;
import ru.astondevs.mycare.dto.company.response.CompanyResponseInfoDto;
import ru.astondevs.mycare.dto.company.response.DetailedCompanyInfoResponseDto;
import ru.astondevs.mycare.dto.document.response.DetailedCompanyInfoDocumentDto;
import ru.astondevs.mycare.model.entity.Address;
import ru.astondevs.mycare.model.entity.Company;
import ru.astondevs.mycare.model.projection.DetailedCompanyInformationProjection;
import ru.astondevs.mycare.model.projection.RepresentativeBioAndPassportProjection;

/**
 * Маппер для преобразования сущностей и DTO, связанных с компаниями.
 * <p>
 * Этот интерфейс использует MapStruct для автоматического маппинга полей между сущностями
 * {@link Company}, {@link Address}, проекциями и соответствующими DTO. Основное назначение —
 * преобразование данных для операций с компаниями в API, включая обновление, получение информации и
 * детальные данные.
 * <p>
 * Использует {@link ClientMapper} для вложенных маппингов.
 *
 * @author Ruslan Radevich
 * @since 1.0
 */
@Mapper(componentModel = "spring", uses = {ClientMapper.class})
public interface CompanyMapper {
	
	/**
	 * Обновляет сущность Address данными из DTO запроса.
	 * <p>
	 * Маппинг выполняется автоматически на основе имен полей.
	 *
	 * @param addressDto DTO запроса обновления адреса {@link UpdateAddressForCompanyRequestDto}
	 * @param entity     целевая сущность адреса для обновления {@link Address}
	 */
	void toEntity(UpdateAddressForCompanyRequestDto addressDto, @MappingTarget Address entity);
	
	/**
	 * Обновляет сущность Company данными из DTO запроса.
	 * <p>
	 * Маппинг выполняется автоматически на основе имен полей.
	 *
	 * @param addressDto DTO запроса обновления компании {@link UpdateCompanyRequestDto}
	 * @param entity     целевая сущность компании для обновления {@link Company}
	 */
	void toEntity(UpdateCompanyRequestDto addressDto, @MappingTarget Company entity);
	
	/**
	 * Преобразует сущность Company в DTO CompanyResponseInfoDto.
	 * <p>
	 * Маппинг выполняется автоматически на основе имен полей.
	 *
	 * @param company сущность компании {@link Company}
	 * @return DTO информации о компании {@link CompanyResponseInfoDto}
	 */
	CompanyResponseInfoDto toCompanyInfoDto(Company company);
	
	/**
	 * Преобразует проекции в детальный DTO информации о компании.
	 * <p>
	 * Маппинг включает:
	 * <ul>
	 *     <li>companyId — из companyInformationProjection.id</li>
	 *     <li>representativeInfo — из bioAndPassportProjection с использованием qualifiedByName</li>
	 * </ul>
	 * Объединяет данные из нескольких источников для полного описания компании.
	 *
	 * @param companyInformationProjection проекция детальной информации о компании
	 *                                     {@link DetailedCompanyInformationProjection}
	 * @param bioAndPassportProjection     проекция биографии и паспорта представителя
	 *                                     {@link RepresentativeBioAndPassportProjection}
	 * @param addresses                    список DTO адресов {@link DetailedCompanyInfoAddressDto}
	 * @param documents                    список DTO документов
	 *                                     {@link DetailedCompanyInfoDocumentDto}
	 * @param employees                    список DTO сотрудников
	 *                                     {@link DetailedCompanyInfoEmployeesDto}
	 * @return детальный DTO информации о компании {@link DetailedCompanyInfoResponseDto}
	 */
	@Mapping(target = "companyId", source = "companyInformationProjection.id")
	@Mapping(
		target = "representativeInfo",
		source = "bioAndPassportProjection",
		qualifiedByName = "toDetailedCompanyRepresentativeInfoDto"
	)
	DetailedCompanyInfoResponseDto detailedCompanyInformationToDto(
		DetailedCompanyInformationProjection companyInformationProjection,
		RepresentativeBioAndPassportProjection bioAndPassportProjection,
		List<DetailedCompanyInfoAddressDto> addresses,
		List<DetailedCompanyInfoDocumentDto> documents,
		List<DetailedCompanyInfoEmployeesDto> employees
	);
}