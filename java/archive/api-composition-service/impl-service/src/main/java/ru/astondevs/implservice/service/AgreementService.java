package ru.astondevs.implservice.service;

import java.util.List;
import java.util.Map;
import java.util.UUID;
import java.util.concurrent.CompletableFuture;
import lombok.AllArgsConstructor;
import org.springframework.stereotype.Service;
import ru.astondevs.implservice.dto.CommonDto;
import ru.astondevs.implservice.service.agregate.AgreementFacade;

/**
 * Сервис для работы с договорами
 *
 * @author Egor Chagorov
 */
@Service
@AllArgsConstructor
public class AgreementService {

    /**
     * Сервис для операций с договорами
     */
    private final AgreementFacade agreementFacade;

    /**
     * Получение договоров по идентификатору физического лица
     *
     * @param individualId Идентификатор физического лица
     * @return Список договоров и информация о клиентах
     */
    public CompletableFuture<Map<String, List<CommonDto>>> getAggregatedAgreements(
            UUID individualId) {
        return agreementFacade.getAggregatedAgreements(individualId);
    }
}
