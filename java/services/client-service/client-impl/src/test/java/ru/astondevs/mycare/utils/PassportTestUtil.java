package ru.astondevs.mycare.utils;

import java.time.LocalDate;
import java.util.UUID;
import lombok.experimental.UtilityClass;
import ru.astondevs.mycare.dto.passport.request.PassportRequestDto;
import ru.astondevs.mycare.dto.passport.request.PassportUpdateRequestDto;
import ru.astondevs.mycare.dto.passport.response.PassportResponseDto;
import ru.astondevs.mycare.model.entity.Passport;

@UtilityClass
public class PassportTestUtil {

    public static PassportUpdateRequestDto createValidPassportUpdateRequest(UUID clientId) {
        return new PassportUpdateRequestDto(
            clientId,
            new PassportRequestDto(
                ConstUtil.SERIES_PASSPORT,
                ConstUtil.NUMBER_PASSPORT,
                ConstUtil.ISSUE_DATE,
                ConstUtil.DEPARTMENT,
                ConstUtil.DEPARTMENT_CODE
            )
        );
    }

    public static PassportResponseDto createExpectedPassport() {
        return new PassportResponseDto(
            null,
            ConstUtil.SERIES_PASSPORT,
            ConstUtil.NUMBER_PASSPORT,
            ConstUtil.DEPARTMENT,
            ConstUtil.ISSUE_DATE,
            ConstUtil.DEPARTMENT_CODE
        );
    }

    public static Passport getPassport() {
        return Passport.builder()
            .id(UUID.randomUUID())
            .series("1234")
            .number("56789012")
            .department("Отделение УФМС России по г. Москве")
            .departmentCode("501-000")
            .issueDate(LocalDate.now())
            .build();
    }
}
