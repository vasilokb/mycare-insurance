package ru.astondevs.mycare.service.chain.claim.impl.create;

import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.core.annotation.Order;
import org.springframework.stereotype.Component;
import ru.astondevs.mycare.dto.request.TravelClaimRequest;
import ru.astondevs.mycare.mapper.TravelClaimMapper;
import ru.astondevs.mycare.model.entity.TravelClaim;
import ru.astondevs.mycare.repository.TravelClaimRepository;
import ru.astondevs.mycare.service.chain.claim.TravelClaimCreateChainPart;
import ru.astondevs.mycare.service.chain.dto.ClaimCreateProcessDto;

/**
 * Вторая часть {@linkplain TravelClaimCreateChainPart цепочки} процессов, создание заявления на
 * страховую выплату
 *
 * @author Nazar Darvesh
 */
@Component
@Slf4j
@Order(2)
@RequiredArgsConstructor
public class TravelClaimChainPart implements TravelClaimCreateChainPart {

    private final TravelClaimRepository claimRepository;
    private final TravelClaimMapper claimMapper;

    /**
     * Метод для обработки данных {@link TravelClaimRequest travelClaimRequest} и сохранения
     * TravelClaim
     *
     * @param previousData DTO, содержащий данные заявления
     * @return {@link ClaimCreateProcessDto} с обновленными данными TravelClaim
     */
    @Override
    public ClaimCreateProcessDto process(ClaimCreateProcessDto previousData) {
        TravelClaim claim = claimMapper.requestToClaim(previousData.getTravelClaimRequest());
        claim.setTravelAgreement(previousData.getAgreement());

        claim = claimRepository.save(claim);
        previousData.setTravelClaim(claim);
        return previousData;
    }
}
