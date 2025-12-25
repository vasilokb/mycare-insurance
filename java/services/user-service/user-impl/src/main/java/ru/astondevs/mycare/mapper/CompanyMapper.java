package ru.astondevs.mycare.mapper;

import org.mapstruct.Mapper;
import org.mapstruct.Mapping;
import org.mapstruct.MappingTarget;
import ru.astondevs.mycare.dto.address.request.UpdateAddressForCompanyRequestDto;
import ru.astondevs.mycare.dto.company.response.CompanyResponseInfoDto;
import ru.astondevs.mycare.dto.company.UpdateCompanyRequestDto;
import ru.astondevs.mycare.model.entity.Address;
import ru.astondevs.mycare.model.entity.Company;


/**
 * Маппер для преобразования {@linkplain Company}
 *
 * @author Ruslan Radevich
 */
@Mapper(componentModel = "spring")
public interface CompanyMapper {

  /**
   * Преобразует {@linkplain UpdateAddressForCompanyRequestDto} в {@linkplain Address}
   */
  void toEntity(UpdateAddressForCompanyRequestDto addressDto, @MappingTarget Address entity);

  /**
   * Преобразует {@linkplain UpdateCompanyRequestDto} в {@linkplain Company }
   */
  void toEntity(UpdateCompanyRequestDto addressDto, @MappingTarget Company entity);

  @Mapping(source = "id", target = "companyId")
  @Mapping(source = "name", target = "fullName")
  CompanyResponseInfoDto toCompanyInfoDto(Company company);
}
