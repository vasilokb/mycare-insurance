package ru.astondevs.mycare.service.chain.claim.impl.create;

import java.util.UUID;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.core.annotation.Order;
import org.springframework.stereotype.Component;
import ru.astondevs.mycare.model.entity.TravelAgreement;
import ru.astondevs.mycare.repository.TravelAgreementRepository;
import ru.astondevs.mycare.service.chain.claim.TravelClaimCreateChainPart;
import ru.astondevs.mycare.service.chain.dto.ClaimCreateProcessDto;
import ru.astondevs.mycare.starterexceptionhandler.exception.NotFoundException;

/**
 * Первая часть {@linkplain TravelClaimCreateChainPart цепочки} процессов, создание заявления на
 * страховую выплату
 *
 * @author Nazar Darvesh
 */
@Component
@Slf4j
@Order(1)
@RequiredArgsConstructor
public class TravelAgreementChainPart implements TravelClaimCreateChainPart {

    private final TravelAgreementRepository agreementRepository;

    /**
     * Метод для обработки данных {@link ClaimCreateProcessDto previousData} и получения договора
     * страхования
     *
     * @param previousData DTO, содержащий данные заявления
     * @return {@link ClaimCreateProcessDto} с обновленными данными TravelClaim
     */
    @Override
    public ClaimCreateProcessDto process(ClaimCreateProcessDto previousData) {
        UUID agreementId = previousData.getTravelClaimRequest().travelAgreementId();
        TravelAgreement agreement = agreementRepository.findById(agreementId)
            .orElseThrow(() -> new NotFoundException("Договор с id " + agreementId + "не найден"));

        previousData.setAgreement(agreement);
        return previousData;
    }
}
