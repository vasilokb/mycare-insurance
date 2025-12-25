package ru.astondevs.mycare.service.impl;

import java.util.List;
import java.util.UUID;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import ru.astondevs.mycare.dto.address.request.UpdateAddressForCompanyRequestDto;
import ru.astondevs.mycare.dto.address.response.DetailedCompanyInfoAddressDto;
import ru.astondevs.mycare.dto.address.response.UpdateAddressForCompanyResponseDto;
import ru.astondevs.mycare.dto.client.response.DetailedCompanyInfoEmployeesDto;
import ru.astondevs.mycare.dto.company.UpdateCompanyRequestDto;
import ru.astondevs.mycare.dto.company.response.CompanyResponseInfoDto;
import ru.astondevs.mycare.dto.company.response.DetailedCompanyInfoResponseDto;
import ru.astondevs.mycare.dto.document.response.DetailedCompanyInfoDocumentDto;
import ru.astondevs.mycare.exception.AddressNotFoundException;
import ru.astondevs.mycare.exception.CompanyNotFoundException;
import ru.astondevs.mycare.mapper.AddressMapper;
import ru.astondevs.mycare.mapper.ClientMapper;
import ru.astondevs.mycare.mapper.CompanyMapper;
import ru.astondevs.mycare.mapper.DocumentMapper;
import ru.astondevs.mycare.model.entity.Address;
import ru.astondevs.mycare.model.entity.Company;
import ru.astondevs.mycare.model.projection.AddressProjection;
import ru.astondevs.mycare.model.projection.DetailedCompanyInformationProjection;
import ru.astondevs.mycare.model.projection.DocumentProjection;
import ru.astondevs.mycare.model.projection.EmployeeProjection;
import ru.astondevs.mycare.model.projection.RepresentativeBioAndPassportProjection;
import ru.astondevs.mycare.repository.AddressRepository;
import ru.astondevs.mycare.repository.CompanyRepository;
import ru.astondevs.mycare.repository.DocumentsRepository;
import ru.astondevs.mycare.repository.RepresentativeRepository;
import ru.astondevs.mycare.service.CompanyService;
import ru.astondevs.mycare.starterexceptionhandler.exception.NotFoundException;
import ru.astondevs.mycare.util.ConstantsUtil;

@Slf4j
@Service
@RequiredArgsConstructor
public class CompanyServiceImpl implements CompanyService {
	
	private final AddressRepository addressRepository;
	private final CompanyMapper companyMapper;
	private final CompanyRepository companyRepository;
	private final RepresentativeRepository representativeRepository;
	private final DocumentsRepository documentsRepository;
	private final AddressMapper addressMapper;
	private final DocumentMapper documentMapper;
	private final ClientMapper clientMapper;
	
	
	@Override
	@Transactional
	@PreAuthorize("isAuthenticated()")
	public UpdateAddressForCompanyResponseDto updateAddress(UUID companyId,
		UpdateAddressForCompanyRequestDto dto) {
		Company company = companyRepository.findById(companyId)
			.orElseThrow(() -> new CompanyNotFoundException(ConstantsUtil.COMPANY_NOT_FOUND));
		
		Address address = company.getCompanyAddresses().stream()
			.filter((addressCompany) -> addressCompany.getAddress().getId().equals(dto.id()))
			.findFirst().orElseThrow(() ->
				new AddressNotFoundException(ConstantsUtil.ADDRESS_NOT_FOUND))
			.getAddress();
		if (address == null) {
			throw new NotFoundException(ConstantsUtil.ADDRESS_NOT_FOUND);
		}
		
		companyMapper.toEntity(dto, address);
		addressRepository.save(address);
		
		return new UpdateAddressForCompanyResponseDto(address.getId(),
			ConstantsUtil.DATA_CHANGED_SUCCESSFULLY);
	}
	
	@Override
	@Transactional
	@PreAuthorize("isAuthenticated()")
	public void updateCompany(UUID companyId, UpdateCompanyRequestDto dto) {
		Company company = companyRepository.findById(companyId)
			.orElseThrow(() -> new NotFoundException(ConstantsUtil.COMPANY_NOT_FOUND));
		companyMapper.toEntity(dto, company);
		companyRepository.save(company);
	}
	
	@Transactional(readOnly = true)
	@Override
	@PreAuthorize("isAuthenticated()")
	public CompanyResponseInfoDto getCompanyById(UUID companyId) {
		Company company = companyRepository.findById(companyId)
			.orElseThrow(() -> new CompanyNotFoundException(ConstantsUtil.COMPANY_NOT_FOUND));
		return companyMapper.toCompanyInfoDto(company);
	}
	
	/**
	 * Метод получения детальной информации о конкретной компании. Получает данные из разных таблиц
	 * и объединяет в одну DTO
	 *
	 * @param companyId уникальный идентификатор компании
	 * @return DTO Содержащий все необходимые поля и списки
	 */
	@Transactional(readOnly = true)
	@Override
	@PreAuthorize("hasRole('INSURANCE_SPECIALIST_CC')")
	public DetailedCompanyInfoResponseDto getDetailedInformationAboutAttachedCompanyById(
		UUID companyId) {
		
		RepresentativeBioAndPassportProjection representativeInfoByCompanyId =
			representativeRepository.getRepresentativeInfoByCompanyId(companyId)
				.orElseThrow(() -> new CompanyNotFoundException(ConstantsUtil.COMPANY_NOT_FOUND));
		
		DetailedCompanyInformationProjection detailedCompanyInformationById =
			companyRepository.findDetailedCompanyInformationById(companyId)
				.orElseThrow(() -> new CompanyNotFoundException(ConstantsUtil.COMPANY_NOT_FOUND));
		
		List<EmployeeProjection> allEmployeesByCompanyId =
			representativeRepository.getAllEmployeesByCompanyId(companyId);
		
		List<DocumentProjection> allDocumentsByCompanyId =
			documentsRepository.getDocumentsByCompanyId(companyId);
		
		List<AddressProjection> allCompanyAddressesByCompanyId =
			addressRepository.getAllCompanyAddressesByCompanyId(companyId);
		
		List<DetailedCompanyInfoAddressDto> addresses = allCompanyAddressesByCompanyId.stream()
			.map(addressMapper::toDetailedCompanyAddressInfoDto)
			.toList();
		
		List<DetailedCompanyInfoDocumentDto> documents = allDocumentsByCompanyId.stream()
			.map(documentMapper::toDetailedCompanyDocumentInfoDto)
			.toList();
		List<DetailedCompanyInfoEmployeesDto> employees = allEmployeesByCompanyId.stream()
			.map(clientMapper::toEmployeesDto)
			.toList();
		
		return companyMapper.detailedCompanyInformationToDto(detailedCompanyInformationById,
			representativeInfoByCompanyId, addresses, documents, employees);
	}
}
