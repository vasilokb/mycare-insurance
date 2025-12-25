package ru.astondevs.mycare.service;

import org.springframework.data.domain.Pageable;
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

import java.util.List;
import java.util.UUID;
import ru.astondevs.mycare.model.enums.VacancyStatus;

/**
 * Сервис для работы с {@linkplain Vacancy вакансиями}
 *
 * @author Zolin Egor
 */
public interface InfoVacancyService {

    /**
     * Метод для получения списка вакансий
     */
    List<VacancyGetResponseDto> getVacancies();

    /**
     * Метод для создания вакансии
     */
    CreateVacancyDtoResponse createVacancy(CreateVacancyDtoRequest createVacancyDtoRequest);

    /**
     * Метод для обновлений вакансии по ID
     */

    UpdateVacancyResponseDto updateVacancy(UUID vacancyId, UpdateVacancyRequestDto request);


    /**
     * Метод для удаления вакансии по ID
     */
    VacancyDeleteDto deleteVacancy(UUID vacancyId);

    /**
     * Метод удаления нескольких вакансий
     */
    DeleteVacanciesDtoResponse deleteVacancies(DeleteVacanciesDtoRequest deleteVacanciesDtoRequest);

    /**
     * Метод для получения отфильтрованного списка вакансий
     */
    VacancyListGetResponseDto getFilteredVacancyList(VacancyStatus status,
        Boolean isUpdated, Pageable pageable);

    /**
     * Метод для обновления статуса вакансии
     */
    void updateVacancyStatus(UUID vacancyId, UpdateVacancyStatusRequestDto dto);

    /**
     * Метод для получения подробной информации о вакансии
     */
    DetailedVacancyResponseDto getDetailedVacancy(UUID vacancyId);
}
