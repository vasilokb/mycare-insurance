package ru.astondevs.mycare.dto.client.response;


import java.time.LocalDate;
import java.util.UUID;
import lombok.Builder;
import ru.astondevs.mycare.dto.passport.response.NoIdPassportResponseDto;
import ru.astondevs.mycare.model.enums.Gender;

/**
 * DTO для информации по представителю компании, для детальной информации по ЮЛ
 *
 * @author Ivan Sakharov
 * @since 10/22/2025
 */
@Builder
public record DetailedCompanyRepresentativeInfoDto(
    UUID representativeId,
    String firstName,
    String middleName,
    String lastName,
    LocalDate birthDate,
    Gender gender,
    ContactDto contacts,
    NoIdPassportResponseDto passport
) {

}
