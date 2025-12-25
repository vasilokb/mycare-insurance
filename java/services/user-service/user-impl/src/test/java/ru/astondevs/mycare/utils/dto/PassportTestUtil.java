package ru.astondevs.mycare.utils.dto;

import java.time.LocalDate;
import java.util.UUID;
import lombok.experimental.UtilityClass;
import ru.astondevs.mycare.dto.passport.request.PassportRequestDto;
import ru.astondevs.mycare.dto.passport.request.PassportUpdateRequestDto;
import ru.astondevs.mycare.dto.passport.response.PassportResponseDto;
import ru.astondevs.mycare.model.entity.Passport;
import ru.astondevs.mycare.utils.ConstUtil;

@UtilityClass
public class PassportTestUtil {

    public PassportUpdateRequestDto createValidPassportUpdateRequest(UUID userId) {
        return new PassportUpdateRequestDto(
            userId,
            new PassportRequestDto(
                ConstUtil.SERIES_PASSPORT,
                ConstUtil.NUMBER_PASSPORT,
                ConstUtil.VALIDITY_DATE,
                ConstUtil.ISSUE_DATE,
                ConstUtil.DEPARTMENT
            )
        );
    }

    public PassportResponseDto createExpectedPassport() {
        return new PassportResponseDto(
            null,
            ConstUtil.SERIES_PASSPORT,
            ConstUtil.NUMBER_PASSPORT,
            ConstUtil.VALIDITY_DATE,
            ConstUtil.DEPARTMENT,
            ConstUtil.ISSUE_DATE
        );
    }

    public static Passport getPassport() {
        return Passport.builder()
            .id(UUID.randomUUID())
            .series("1234")
            .number("56789012")
            .validityDate(LocalDate.now().plusYears(10))
            .department("Отделение УФМС России по г. Москве")
            .issueDate(LocalDate.now())
            .build();
    }
}
