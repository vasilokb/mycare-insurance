package ru.astondevs.mycare.utils.dto.response;


import java.time.LocalDate;
import java.util.List;
import java.util.UUID;

import lombok.experimental.UtilityClass;
import ru.astondevs.mycare.dto.client.response.DetailedCompanyRepresentativeInfoDto;
import ru.astondevs.mycare.model.enums.Gender;

/**
 * @author Ivan Sakharov
 * @since 10/27/2025
 */
@UtilityClass
public class RepresentativeResponseUtil {

    public static DetailedCompanyRepresentativeInfoDto getDetailedCompanyRepresentativeInfoDto() {
        return DetailedCompanyRepresentativeInfoDto.builder()
                .representativeId(UUID.randomUUID())
                .firstName("First Name")
                .lastName("Last Name")
                .middleName("Middle Name")
                .birthDate(LocalDate.now())
                .gender(Gender.MALE)
                .contacts(ContactDtoUtil.getContactDto())
                .passport(PassportResponseDtoUtil.getNoIdPassportDto())
                .build();
    }
}
