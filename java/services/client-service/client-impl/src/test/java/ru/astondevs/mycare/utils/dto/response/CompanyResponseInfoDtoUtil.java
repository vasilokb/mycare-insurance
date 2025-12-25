package ru.astondevs.mycare.utils.dto.response;

import java.util.List;
import lombok.experimental.UtilityClass;
import ru.astondevs.mycare.dto.company.response.CompanyResponseInfoDto;
import ru.astondevs.mycare.dto.company.response.DetailedCompanyInfoResponseDto;
import ru.astondevs.mycare.utils.ConstUtil;

@UtilityClass
public class CompanyResponseInfoDtoUtil {

    public static CompanyResponseInfoDto getCompanyResponseInfoDto() {
        return CompanyResponseInfoDto.builder()
            .id(ConstUtil.TEST_COMPANY_ID1)
            .fullName(ConstUtil.COMPANY_NAME)
            .shortName(ConstUtil.COMPANY_SHORT_NAME)
            .inn(ConstUtil.INN)
            .ogrn(ConstUtil.COMPANY_OGRN)
            .kpp(ConstUtil.COMPANY_KPP)
            .bank(ConstUtil.COMPANY_BANK)
            .paymentAccount(ConstUtil.COMPANY_PAYMENT_ACCOUNT)
            .build();
    }

    public static DetailedCompanyInfoResponseDto getDetailedCompanyInfoResponseDto() {
        return DetailedCompanyInfoResponseDto.builder()
            .companyId(ConstUtil.TEST_COMPANY_ID1)
            .fullName(ConstUtil.COMPANY_NAME)
            .shortName(ConstUtil.COMPANY_SHORT_NAME)
            .inn(ConstUtil.INN)
            .ogrn(ConstUtil.COMPANY_OGRN)
            .kpp(ConstUtil.COMPANY_KPP)
            .addresses(List.of(AddressResponseDtoUtil.getDetailedCompanyInfoAddressDto()))
            .documents(List.of(DocumentResponseInfoDtoUtil.getDetailedCompanyInfoDocumentDto()))
            .representativeInfo(RepresentativeResponseUtil.getDetailedCompanyRepresentativeInfoDto())
            .employees(List.of(EmployeeResponceDtoUtil.getDetailedCompanyInfoEmployees()))
            .build();
    }
}
