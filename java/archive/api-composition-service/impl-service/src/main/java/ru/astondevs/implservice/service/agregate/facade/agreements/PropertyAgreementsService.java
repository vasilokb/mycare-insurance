package ru.astondevs.implservice.service.agregate.facade.agreements;

import java.util.List;
import java.util.UUID;
import java.util.concurrent.CompletableFuture;
import lombok.AllArgsConstructor;
import org.springframework.stereotype.Service;
import ru.astondevs.implservice.dto.PropertyAgreementDto;
import ru.astondevs.implservice.feign.PropertyClient;

/**
 * Реализация сервиса Property
 *
 * @author Egor Chagorov
 */
@Service
@AllArgsConstructor
public class PropertyAgreementsService implements ConcurrentAgreementsService<PropertyAgreementDto> {

    private final PropertyClient propertyClient;

    @Override
    public CompletableFuture<List<PropertyAgreementDto>> getAgreements(UUID individualId) {
        return CompletableFuture.supplyAsync(() -> propertyClient.getAgreementsByIndividualId(individualId));
    }
}
