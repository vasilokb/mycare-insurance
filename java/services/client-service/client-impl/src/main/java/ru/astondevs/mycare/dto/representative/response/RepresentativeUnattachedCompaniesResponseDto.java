package ru.astondevs.mycare.dto.representative.response;

import java.time.LocalDateTime;
import ru.astondevs.mycare.model.enums.ClientStatus;

public record RepresentativeUnattachedCompaniesResponseDto(
    String inn,
    LocalDateTime createdAt,
    String fullName,
    String representativeName,
    ClientStatus status) {

}
