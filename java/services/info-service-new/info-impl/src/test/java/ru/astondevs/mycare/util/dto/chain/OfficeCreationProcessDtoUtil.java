package ru.astondevs.mycare.util.dto.chain;

import lombok.experimental.UtilityClass;
import ru.astondevs.mycare.service.chain.office.creation.dto.OfficeCreationProcessDto;
import ru.astondevs.mycare.util.dto.request.OfficeCreationRequestDtoUtil;
import ru.astondevs.mycare.util.model.CityUtil;
import ru.astondevs.mycare.util.model.OfficeUtil;

@UtilityClass
public class OfficeCreationProcessDtoUtil {

    public static OfficeCreationProcessDto getInitialDto() {
        return OfficeCreationProcessDto.builder()
            .requestDto(OfficeCreationRequestDtoUtil.getOfficeCreationRequestDto())
            .build();
    }

    public static OfficeCreationProcessDto getDtoAfterFirstStep() {
        OfficeCreationProcessDto processDto = getInitialDto();
        processDto.setCity(CityUtil.getCity());
        return processDto;
    }

    public static OfficeCreationProcessDto getCompleteDto() {
        OfficeCreationProcessDto processDto = getDtoAfterFirstStep();
        processDto.setOffice(OfficeUtil.getOffice());
        return processDto;
    }
}
