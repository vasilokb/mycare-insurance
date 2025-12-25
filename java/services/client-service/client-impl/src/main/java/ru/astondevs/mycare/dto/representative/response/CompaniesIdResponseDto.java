package ru.astondevs.mycare.dto.representative.response;

import java.util.List;
import java.util.UUID;
import lombok.Builder;

@Builder
public record CompaniesIdResponseDto(
    List<UUID> companiesIds
) {

}