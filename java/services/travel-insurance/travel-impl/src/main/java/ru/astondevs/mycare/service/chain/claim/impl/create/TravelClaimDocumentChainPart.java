package ru.astondevs.mycare.service.chain.claim.impl.create;

import java.util.List;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.core.annotation.Order;
import org.springframework.stereotype.Component;
import ru.astondevs.mycare.dto.request.TravelClaimDocumentRequest;
import ru.astondevs.mycare.mapper.TravelClaimDocumentMapper;
import ru.astondevs.mycare.model.entity.TravelClaim;
import ru.astondevs.mycare.model.entity.TravelClaimDocument;
import ru.astondevs.mycare.repository.TravelClaimDocumentRepository;
import ru.astondevs.mycare.service.chain.claim.TravelClaimCreateChainPart;
import ru.astondevs.mycare.service.chain.dto.ClaimCreateProcessDto;

/**
 * Третья часть {@linkplain TravelClaimCreateChainPart цепочки} процессов, создание заявления на
 * страховую выплату
 *
 * @author Nazar Darvesh
 */
@Component
@Slf4j
@Order(3)
@RequiredArgsConstructor
public class TravelClaimDocumentChainPart implements TravelClaimCreateChainPart {

    private final TravelClaimDocumentRepository repository;
    private final TravelClaimDocumentMapper claimDocumentMapper;

    /**
     * Метод для обработки данных {@link ClaimCreateProcessDto previousData} и сохранения
     * TravelClaimDocument
     *
     * @param previousData DTO, содержащий данные заявления
     * @return {@link ClaimCreateProcessDto} с обновленными данными TravelClaimDocument
     */
    @Override
    public ClaimCreateProcessDto process(ClaimCreateProcessDto previousData) {
        List<TravelClaimDocumentRequest> documentsDto = previousData.getTravelClaimRequest()
            .documents();
        TravelClaim travelClaim = previousData.getTravelClaim();
        List<TravelClaimDocument> documents = claimDocumentMapper.toEntityList(documentsDto);
        for (TravelClaimDocument document : documents) {
            document.setTravelClaim(travelClaim);
        }

        repository.saveAll(documents);
        return previousData;
    }
}
