package ru.astondevs.implservice.service.agregate.facade.clients;

import java.util.List;
import java.util.Map;
import java.util.Objects;
import java.util.UUID;
import java.util.concurrent.CompletableFuture;
import java.util.function.Function;
import java.util.stream.Collectors;
import lombok.AllArgsConstructor;
import org.springframework.stereotype.Service;
import ru.astondevs.implservice.dto.ClientDto;
import ru.astondevs.implservice.dto.TravelAgreementDto;
import ru.astondevs.implservice.dto.TravelInsuredPeopleDto;
import ru.astondevs.implservice.feign.TravelClient;
import ru.astondevs.implservice.feign.UserClient;

/**
 * Реализация сервиса Travel
 *
 * @author Egor Chagorov
 */
@Service
@AllArgsConstructor
public class TravelServiceClient implements ConcurrentClientService {

    /**
     * Сервис для получения договоров по идентификатору физического лица
     */
    private final TravelClient travelClient;

    /**
     * Сервис для получения клиентов по идентификаторам
     */
    private final UserClient userClient;

    public CompletableFuture<Map<UUID, ClientDto>> getClientsByAgreements(UUID individualId) {
        return CompletableFuture.supplyAsync(() -> {
            List<TravelAgreementDto> travelAgreementDtos = travelClient.getTravelInsurancesByIndividualId(individualId);
            List<UUID> clientIds = travelAgreementDtos.stream()
                    .flatMap(agreement -> agreement.getTravelInsuredPeople().stream())
                    .map(TravelInsuredPeopleDto::getClientId)
                    .distinct()
                    .toList();

            var clients = userClient.getClientsByIdIn(clientIds);

            return Objects.requireNonNull(clients.getBody()).stream()
                    .collect(Collectors.toMap(ClientDto::getClientId, Function.identity()));
        });
    }
}
