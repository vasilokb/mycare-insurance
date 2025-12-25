package ru.astondevs.mycare.service;

import java.util.List;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import ru.astondevs.mycare.dto.request.TravelClaimRejectStatusDto;
import ru.astondevs.mycare.dto.request.TravelClaimRequest;
import ru.astondevs.mycare.dto.request.TravelClaimUpdateStatusDto;
import ru.astondevs.mycare.dto.response.CreateClaimResponse;

import java.util.UUID;
import ru.astondevs.mycare.dto.response.TravelClaimResponseDto;

/**
 * Сервис для работы с заявлениями на страховую выплату
 *
 * @author Nazar Darvesh
 */
public interface TravelClaimService {

    /**
     * Создание заявления на страховую выплату
     *
     * @param travelClaimRequest данные для создания заявления
     */
    CreateClaimResponse create(TravelClaimRequest travelClaimRequest);

    /**
     * TODO будем переделан на эндпоинт по отклонения заявки
     * Обновление информации по заявлению на страховую выплату сотрудником
     * @param travelClaimId id заявления
     * @param toUpdateRequestDto данные заявки
     */
   void updateClaimStatus(UUID travelClaimId,
                          TravelClaimUpdateStatusDto toUpdateRequestDto);

    /**
     * Одобрение заявлению на страховую выплату сотрудником
     * @param travelClaimId id заявления
     */
    void approveClaimStatus(UUID travelClaimId);

    /**
     * Отклонение заявления на страховую выплату сотрудником
     * @param travelClaimId id заявления
     * @param claimRejectStatusDto дто с сообщением причиной отказа
     */
    void rejectClaimStatus(UUID travelClaimId, TravelClaimRejectStatusDto claimRejectStatusDto);

    /**
     * Получение списка всех заявлений по Id пользователя с пагинацией и сортировкой
     * @param individualId id пользователя
     */
     Page<TravelClaimResponseDto> getAllClaimsById(UUID individualId, Pageable pageable);

    /**
     * Получение списка всех заявлений по Id пользователя без пагинации и без сортировки
     * @param individualId id пользователя
     */
    List<TravelClaimResponseDto> getAllClaimsById(UUID individualId);
}
