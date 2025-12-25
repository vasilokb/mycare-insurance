package ru.astondevs.mycare.service;

import java.util.List;
import java.util.UUID;
import ru.astondevs.mycare.dto.request.AgreementRenewingRequestDto;
import ru.astondevs.mycare.dto.response.AgreementCreationResponseDto;
import ru.astondevs.mycare.dto.response.AutoAgreementInfoResponseDto;
import ru.astondevs.mycare.dto.response.InsuranceCreationResponseDto;
import ru.astondevs.mycare.model.entity.AutoAgreement;

/**
 * Сервис для работы с {@linkplain AutoAgreement} договорами автострахования
 *
 * @author Mikhail Snikhovskii
 */
public interface AutoAgreementService {

    /**
     * Метод для создания договора автострахования
     *
     * @param autoInsuranceId id заявления на страхование
     * @return AgreementCreationResponseDto DTO, содержащий ID созданного договора
     */
    AgreementCreationResponseDto create(UUID autoInsuranceId);

    /**
     * Метод для продления договора на страхование автомобиля
     *
     * @param agreementId Идентификатор договора, действие которого требуется продлить
     * @param requestDto  DTO, хранящее в себе информацию из тела запроса на создание заявления о
     *                    получении страховой выплаты.
     * @return InsuranceCreationResponseDto DTO, содержащий Идентификатор созданного заявления на
     * продление договора автострахования
     */
    InsuranceCreationResponseDto renew(UUID agreementId, AgreementRenewingRequestDto requestDto);

    /**
     * Метод для возврата коллекции договоров автострахования по идентификатору пользователя
     *
     * @param individualId идентификатор пользователя
     * @return коллекция List<AutoAgreementInfoResponseDto>, содержащая список договоров
     * автострахования пользователя
     */
    List<AutoAgreementInfoResponseDto> getAgreementByIndividualId(UUID individualId);

}
