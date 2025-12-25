package ru.astondevs.mycare.util.dto.request;


import lombok.experimental.UtilityClass;
import ru.astondevs.mycare.dto.request.UpdateVacancyStatusRequestDto;
import ru.astondevs.mycare.model.enums.VacancyStatus;

/**
 * @author Ivan Sakharov
 */
@UtilityClass
public class UpdateVacancyStatusRequestDtoUtil {

    public UpdateVacancyStatusRequestDto getUpdateVacancyStatusRequestDto() {
        return UpdateVacancyStatusRequestDto.builder()
            .status(VacancyStatus.CLOSED)
            .build();
    }

}
