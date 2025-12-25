package ru.astondevs.mycare.service;

import org.springframework.web.bind.annotation.PathVariable;
import ru.astondevs.mycare.dto.request.AutoInsuranceCreateRequest;
import ru.astondevs.mycare.dto.response.InsuranceByIndividualIdResponseDto;
import ru.astondevs.mycare.dto.response.InsuranceCreationResponseDto;
import ru.astondevs.mycare.model.entity.AutoInsurance;

import java.util.List;
import java.util.UUID;

/**
 * Сервис для работы с {@linkplain AutoInsurance} заявлениями на заключение страхового договора
 *
 * @author Mikhail Snikhovskii
 */
public interface AutoInsuranceService {

    /**
     * Метод для создания заявления на заключение договора автострахования
     *
     * @param request DTO, содержащий информацию для договора автострахования
     * @return InsuranceCreationResponseDto DTO, содержащий идентификатор созданного заявления
     */
    InsuranceCreationResponseDto create(AutoInsuranceCreateRequest request);

    /***
     * Получение списка заявок на страхование авто по id пользователя
     *
     * @param individualId id пользователя
     * @return список заявок
     */
    List<InsuranceByIndividualIdResponseDto> getInsuranceByIndividualId(UUID individualId);
}
