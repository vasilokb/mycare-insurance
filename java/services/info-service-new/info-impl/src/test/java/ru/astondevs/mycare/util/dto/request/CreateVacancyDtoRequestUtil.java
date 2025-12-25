package ru.astondevs.mycare.util.dto.request;

import lombok.experimental.UtilityClass;
import ru.astondevs.mycare.dto.request.CreateVacancyDtoRequest;
import ru.astondevs.mycare.util.JsonObjectUtil;

@UtilityClass
public class CreateVacancyDtoRequestUtil {
    public CreateVacancyDtoRequest getCreateVacancyDtoRequest() {
        return JsonObjectUtil.getObject("createVacancy.json", CreateVacancyDtoRequest.class);
    }
}
