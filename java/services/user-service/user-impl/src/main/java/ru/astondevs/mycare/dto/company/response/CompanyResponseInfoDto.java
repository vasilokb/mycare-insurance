package ru.astondevs.mycare.dto.company.response;

import java.util.UUID;
import lombok.Builder;

@Builder
public record CompanyResponseInfoDto(
    UUID companyId,
    String fullName,
    String shortName,
    String inn,
    String ogrn,
    String kpp,
    String bank,
    String paymentAccount
) {

}