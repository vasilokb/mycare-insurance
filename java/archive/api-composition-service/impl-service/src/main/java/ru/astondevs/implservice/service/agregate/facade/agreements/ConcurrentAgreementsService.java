package ru.astondevs.implservice.service.agregate.facade.agreements;

import java.util.List;
import java.util.UUID;
import java.util.concurrent.CompletableFuture;
import ru.astondevs.implservice.dto.CommonDto;

public interface ConcurrentAgreementsService<T extends CommonDto> {

    CompletableFuture<List<T>> getAgreements(UUID individualId);
}
