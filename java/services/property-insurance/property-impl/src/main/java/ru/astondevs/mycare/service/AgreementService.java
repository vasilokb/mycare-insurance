package ru.astondevs.mycare.service;

import java.util.List;
import java.util.UUID;
import ru.astondevs.mycare.dto.AgreementDto;
import ru.astondevs.mycare.dto.request.AgreementRequestBody;
import ru.astondevs.mycare.dto.response.listOfPoliciesOfAnIndividualDto.PropertyAgreementResponseDto;
import ru.astondevs.mycare.model.entity.Agreement;

/**
 * Сервис для работы с {@linkplain Agreement полисами}
 *
 * @author Filipp Stavcev
 */
public interface AgreementService {

    /**
     * Получает полис по его id
     *
     * @param agreementId id полиса
     * @return {@link AgreementDto DTO объект полиса}
     */
    AgreementDto getAgreementById(UUID agreementId);

    /**
     * Создаёт договора страхования
     *
     * @param requestBody {@link AgreementRequestBody} объект запроса, содержащий id заявления и id
     *                    типа страхуемого имущества
     * @return {@link AgreementDto DTO объект полиса}
     */
    AgreementDto createAgreement(AgreementRequestBody requestBody);


    /***
     * Получение списка полисов по id пользователя
     *
     * @param individualId id пользователя
     * @return список полисов
     */
    List<PropertyAgreementResponseDto> getPropertyAgreement(UUID individualId);

}