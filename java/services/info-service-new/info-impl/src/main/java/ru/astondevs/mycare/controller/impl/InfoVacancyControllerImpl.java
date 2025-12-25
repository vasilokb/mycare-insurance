package ru.astondevs.mycare.controller.impl;

import static net.logstash.logback.argument.StructuredArguments.keyValue;

import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.data.domain.Pageable;
import org.springframework.web.bind.annotation.RestController;
import ru.astondevs.mycare.controller.InfoVacancyController;
import ru.astondevs.mycare.dto.request.CreateVacancyDtoRequest;
import ru.astondevs.mycare.dto.request.UpdateVacancyStatusRequestDto;
import ru.astondevs.mycare.dto.request.VacancyDeleteDto;
import ru.astondevs.mycare.dto.request.DeleteVacanciesDtoRequest;
import ru.astondevs.mycare.dto.request.UpdateVacancyRequestDto;
import ru.astondevs.mycare.dto.response.CreateVacancyDtoResponse;
import ru.astondevs.mycare.dto.response.DeleteVacanciesDtoResponse;
import ru.astondevs.mycare.dto.response.DetailedVacancyResponseDto;
import ru.astondevs.mycare.dto.response.UpdateVacancyResponseDto;
import ru.astondevs.mycare.dto.response.VacancyGetResponseDto;
import ru.astondevs.mycare.dto.response.VacancyListGetResponseDto;
import ru.astondevs.mycare.model.entity.Vacancy;
import ru.astondevs.mycare.model.enums.VacancyStatus;
import ru.astondevs.mycare.service.InfoVacancyService;

import java.util.List;
import java.util.UUID;

/**
 * Контроллер для {@linkplain Vacancy управления вакансиями}
 *
 * @author Zolin Egor
 */
@RestController
@RequiredArgsConstructor
@Slf4j
public class InfoVacancyControllerImpl implements InfoVacancyController {

    private final InfoVacancyService infoVacancyService;

    @Override
    public List<VacancyGetResponseDto> getVacancies() {
        log.info("запрос для получения вакансий");
        return infoVacancyService.getVacancies();
    }

    @Override
    public CreateVacancyDtoResponse createVacancy(CreateVacancyDtoRequest createVacancyDtoRequest) {
        log.info("запрос для создания вакансии",
            keyValue("createVacancyDtoRequest", createVacancyDtoRequest));
        return infoVacancyService.createVacancy(createVacancyDtoRequest);
    }

    @Override
    public VacancyDeleteDto deleteVacancy(UUID vacancyId) {
        log.info("запрос для удаления вакансии",
            keyValue("vacancyId", vacancyId.toString()));
        return infoVacancyService.deleteVacancy(vacancyId);
    }

    @Override
    public DeleteVacanciesDtoResponse deleteVacancies(
        DeleteVacanciesDtoRequest deleteVacanciesDtoRequest) {
        log.info("запрос для удаления списка вакансий",
            keyValue("deleteVacanciesDtoRequest", deleteVacanciesDtoRequest));
        return infoVacancyService.deleteVacancies(deleteVacanciesDtoRequest);
    }

    @Override
    public UpdateVacancyResponseDto updateVacancy(UUID vacancyId, UpdateVacancyRequestDto request) {
        log.info("запрос для обновления вакансии",
            keyValue("vacancyId", vacancyId),
            keyValue("updateVacancyRequest", request));
        return infoVacancyService.updateVacancy(vacancyId, request);
    }

    @Override
    public VacancyListGetResponseDto getFilteredVacancyList(VacancyStatus status, Boolean isUpdated,
        Pageable pageable) {
        log.info("запрос на получение вакансий с сортировкой и пагинацией",
            keyValue("status", status),
            keyValue("isUpdated", isUpdated),
            keyValue("pageable", pageable));
        return infoVacancyService.getFilteredVacancyList(status, isUpdated, pageable);
    }

    @Override
    public void updateVacancyStatus(UUID vacancyId, UpdateVacancyStatusRequestDto request) {
        log.info("запрос на обновление статуса вакансии",
            keyValue("vacancyId", vacancyId),
            keyValue("status", request.status()));
        infoVacancyService.updateVacancyStatus(vacancyId, request);
    }

    @Override
    public DetailedVacancyResponseDto getDetailedVacancy(UUID vacancyId) {
        log.info("запрос на просмотр подробной информации вакансии",
            keyValue("vacancyId", vacancyId));
        return infoVacancyService.getDetailedVacancy(vacancyId);
    }
}
