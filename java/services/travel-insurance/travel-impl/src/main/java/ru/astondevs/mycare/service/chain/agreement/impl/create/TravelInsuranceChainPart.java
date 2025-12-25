package ru.astondevs.mycare.service.chain.agreement.impl.create;

import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.core.annotation.Order;
import org.springframework.stereotype.Component;
import ru.astondevs.mycare.model.entity.TravelAgreement;
import ru.astondevs.mycare.model.entity.TravelInsurance;
import ru.astondevs.mycare.repository.TravelInsuranceRepository;
import ru.astondevs.mycare.service.chain.agreement.AgreementCreateChainPart;
import ru.astondevs.mycare.service.chain.dto.AgreementCreateProcessDto;

/**
 * Первая часть {@linkplain AgreementCreateChainPart цепочки} процессов, получение информации о
 * программе страхования и начало создания номера договора
 *
 * @author Nazar Darvesh
 */
@Component
@Slf4j
@Order(1)
@RequiredArgsConstructor
public class TravelInsuranceChainPart implements AgreementCreateChainPart {

    private final TravelInsuranceRepository repository;

    /**
     * Метод для обработки данных {@link TravelInsurance travelInsurance} и получения
     * TravelProgramType
     *
     * @param previousData DTO, содержащий данные договора
     * @return {@link AgreementCreateProcessDto} с обновленными данными договора
     */
    @Override
    public AgreementCreateProcessDto process(AgreementCreateProcessDto previousData) {
        TravelAgreement travelAgreement = new TravelAgreement();
        TravelInsurance travelInsurance = repository
            .findByIdWithoutFetchingRelations(previousData.getTravelInsuranceId())
            .orElseThrow(() -> new IllegalArgumentException("Travel insurance not found"));

        travelAgreement.setTravelInsurance(travelInsurance);

        previousData.setTravelAgreement(travelAgreement);
        return previousData;
    }
}
