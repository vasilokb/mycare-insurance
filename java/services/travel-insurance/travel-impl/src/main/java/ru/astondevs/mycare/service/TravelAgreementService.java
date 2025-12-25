package ru.astondevs.mycare.service;

import java.util.List;
import java.util.UUID;
import ru.astondevs.mycare.dto.response.CreateAgreementResponse;
import ru.astondevs.mycare.dto.response.TravelAgreementByIdDto;

/**
 * Сервис для работы с договорами страхования
 *
 * @author Nazar Darvesh
 */
public interface TravelAgreementService {

    /**
     * Создание договора страхования путешествия
     *
     * @param travelInsuranceId id заявки на страхование
     */
    CreateAgreementResponse create(UUID travelInsuranceId);

    /**
     * Создание списка полисов страхования по Id пользователя
     *
     * @param individualId id пользователя
     */
     List<TravelAgreementByIdDto> findAgreementById (UUID individualId);

}
