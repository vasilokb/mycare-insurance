package ru.astondevs.implservice.service.agregate.facade.agreements;

import java.util.List;
import java.util.UUID;
import java.util.concurrent.CompletableFuture;
import lombok.AllArgsConstructor;
import org.springframework.stereotype.Service;
import ru.astondevs.implservice.dto.TravelAgreementDto;
import ru.astondevs.implservice.feign.TravelClient;

/**
 * Реализация сервиса Travel
 *
 * @author Egor Chagorov
 */
@Service
@AllArgsConstructor
public class TravelAgreementsService implements ConcurrentAgreementsService<TravelAgreementDto> {

    private final TravelClient travelClient;

    @Override
    public CompletableFuture<List<TravelAgreementDto>> getAgreements(UUID individualId) {
        return CompletableFuture.supplyAsync(() -> travelClient.getTravelInsurancesByIndividualId(individualId));
    }
}
