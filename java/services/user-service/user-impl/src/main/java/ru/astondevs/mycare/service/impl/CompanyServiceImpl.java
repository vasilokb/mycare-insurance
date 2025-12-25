package ru.astondevs.mycare.service.impl;


import java.util.UUID;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import ru.astondevs.mycare.dto.address.request.UpdateAddressForCompanyRequestDto;
import ru.astondevs.mycare.dto.address.response.UpdateAddressForCompanyResponseDto;
import ru.astondevs.mycare.dto.company.response.CompanyResponseInfoDto;
import ru.astondevs.mycare.dto.company.UpdateCompanyRequestDto;
import ru.astondevs.mycare.exception.AddressNotFoundException;
import ru.astondevs.mycare.exception.CompanyNotFoundException;
import ru.astondevs.mycare.mapper.CompanyMapper;
import ru.astondevs.mycare.model.entity.Address;
import ru.astondevs.mycare.model.entity.Company;
import ru.astondevs.mycare.repository.AddressRepository;
import ru.astondevs.mycare.repository.CompanyRepository;
import ru.astondevs.mycare.service.CompanyService;
import ru.astondevs.mycare.starterexceptionhandler.exception.NotFoundException;
import ru.astondevs.mycare.util.ConstantsUtil;

@Service
@RequiredArgsConstructor
public class CompanyServiceImpl implements CompanyService {

  private final AddressRepository addressRepository;

  private final CompanyMapper companyMapper;

  private final CompanyRepository companyRepository;


  @Override
  @Transactional
  public UpdateAddressForCompanyResponseDto updateAddress(UUID userId,
      UpdateAddressForCompanyRequestDto dto) {
    Company company = companyRepository.findById(userId)
        .orElseThrow(() -> new CompanyNotFoundException(ConstantsUtil.COMPANY_NOT_FOUND));

    Address address = company.getAddress();
    if (address == null) {
      throw new AddressNotFoundException(ConstantsUtil.ADDRESS_NOT_FOUND);
    }

    companyMapper.toEntity(dto, address);
    addressRepository.save(address);

    return new UpdateAddressForCompanyResponseDto(address.getId(),
        ConstantsUtil.DATA_CHANGED_SUCCESSFULLY);
  }

  @Override
  @Transactional
  public void updateCompany(UUID userId, UpdateCompanyRequestDto dto) {
    Company company = companyRepository.findById(userId)
        .orElseThrow(() -> new NotFoundException(ConstantsUtil.COMPANY_NOT_FOUND));
    companyMapper.toEntity(dto, company);
    companyRepository.save(company);
  }

  @Transactional(readOnly = true)
  @Override
  public CompanyResponseInfoDto getCompanyById(UUID companyId) {
    Company company = companyRepository.findById(companyId)
        .orElseThrow(() -> new NotFoundException(ConstantsUtil.COMPANY_NOT_FOUND));

    return companyMapper.toCompanyInfoDto(company);
  }
}
