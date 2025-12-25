package ru.astondevs.mycare.dto.response;

import java.time.LocalDate;
import java.util.UUID;
import lombok.AllArgsConstructor;
import lombok.Data;

@Data
@AllArgsConstructor
public class InsuranceClaimReviewResponseDto {
    UUID claimId;
    LocalDate reviewDate;
}