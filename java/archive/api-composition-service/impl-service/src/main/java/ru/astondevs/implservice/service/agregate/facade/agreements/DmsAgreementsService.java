package ru.astondevs.implservice.service.agregate.facade.agreements;

import java.util.List;
import java.util.UUID;
import java.util.concurrent.CompletableFuture;
import lombok.AllArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Service;
import ru.astondevs.implservice.dto.DmsAgreementDto;
import ru.astondevs.implservice.feign.DmsClient;

/**
 * Реализация сервиса Dms
 *
 * @author Egor Chagorov
 */
@Service
@AllArgsConstructor
@Slf4j
public class DmsAgreementsService implements ConcurrentAgreementsService<DmsAgreementDto> {

    private final DmsClient dmsClient;

    @Override
    public CompletableFuture<List<DmsAgreementDto>> getAgreements(UUID individualId) {
        return CompletableFuture.supplyAsync(() -> dmsClient.getAgreementsByIndividualId(individualId));
    }
}
