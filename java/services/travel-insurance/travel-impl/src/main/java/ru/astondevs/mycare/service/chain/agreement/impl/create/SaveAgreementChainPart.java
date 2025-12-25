package ru.astondevs.mycare.service.chain.agreement.impl.create;

import java.time.LocalDate;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.core.annotation.Order;
import org.springframework.stereotype.Component;
import ru.astondevs.mycare.model.entity.TravelAgreement;
import ru.astondevs.mycare.model.enums.PaymentStatus;
import ru.astondevs.mycare.repository.TravelAgreementRepository;
import ru.astondevs.mycare.service.chain.agreement.AgreementCreateChainPart;
import ru.astondevs.mycare.service.chain.dto.AgreementCreateProcessDto;

/**
 * Третья часть {@linkplain AgreementCreateChainPart цепочки} процессов, запись времени заключения
 * договора и его сохранение
 *
 * @author Nazar Darvesh
 */
@Component
@Slf4j
@Order(3)
@RequiredArgsConstructor
public class SaveAgreementChainPart implements AgreementCreateChainPart {

    private final TravelAgreementRepository repository;

    /**
     * Метод для обработки данных {@link AgreementCreateProcessDto previousData} и сохранения
     * договора
     *
     * @param previousData DTO, содержащий данные договора
     * @return {@link AgreementCreateProcessDto} с обновленными данными договора
     */
    @Override
    public AgreementCreateProcessDto process(AgreementCreateProcessDto previousData) {
        TravelAgreement travelAgreement = previousData.getTravelAgreement();
        travelAgreement.setDate(LocalDate.now());
        travelAgreement.setIsActive(true);
        travelAgreement.setPaymentStatus(PaymentStatus.PAID);

        TravelAgreement save = repository.save(travelAgreement);
        previousData.setTravelAgreement(save);
        return previousData;
    }
}
