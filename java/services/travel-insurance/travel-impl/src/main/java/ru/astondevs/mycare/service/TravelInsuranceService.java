package ru.astondevs.mycare.service;

import java.util.List;
import java.util.UUID;

import jakarta.validation.Valid;
import ru.astondevs.mycare.dto.request.AviationInsuranceRequest;
import ru.astondevs.mycare.dto.request.TravelInsuranceRequest;
import ru.astondevs.mycare.dto.request.TravelInsuranceToRenewDto;
import ru.astondevs.mycare.dto.response.InsuranceResponse;
import ru.astondevs.mycare.dto.response.InsuranceByIndividualIdResponse;

/**
 * Сервис для работы с заявлениями на страхование
 *
 * @author Nazar Darvesh
 */
public interface TravelInsuranceService {

    /**
     * Добавление новой заявки на страхование путешествия
     *
     * @param travelInsuranceRequest DTO из реквеста, содержащая данные о заявке
     */
    InsuranceResponse create(TravelInsuranceRequest travelInsuranceRequest);

    /**
     * Получение списка заявок на страхование путешествия по id пользователя
     *
     * @param individualId id пользователя
     * @return - список заявок
     */
    List<InsuranceByIndividualIdResponse> getInsuranceByIndividualId(UUID individualId);

    /**
     * Добавление новой заявки на страхование путешествия
     *
     * @param aviationInsuranceRequest DTO из реквеста, содержащая данные о заявке
     */
    InsuranceResponse create(AviationInsuranceRequest aviationInsuranceRequest);

    /**
     * Продление договора страхования
     *
     * @param travelAgreementId id договора страхования
     * @param travelInsuranceToRenewDto данные для изменения в новом заявлении
     * @return Dto созданного заявления
     */
    InsuranceResponse renew(UUID travelAgreementId, @Valid TravelInsuranceToRenewDto travelInsuranceToRenewDto);
}
