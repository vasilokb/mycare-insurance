package ru.astondevs.mycare.service.chain.agreement.impl.create;

import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.core.annotation.Order;
import org.springframework.stereotype.Component;
import ru.astondevs.mycare.model.entity.TravelAgreement;
import ru.astondevs.mycare.repository.TravelAgreementRepository;
import ru.astondevs.mycare.service.chain.agreement.AgreementCreateChainPart;
import ru.astondevs.mycare.service.chain.dto.AgreementCreateProcessDto;

/**
 * Вторая часть {@linkplain AgreementCreateChainPart цепочки} процессов, присвоение полного номера
 * договора страхования
 *
 * @author Nazar Darvesh
 */
@Component
@Slf4j
@Order(2)
@RequiredArgsConstructor
public class SetAgreementNumberChainPart implements AgreementCreateChainPart {

    private final TravelAgreementRepository repository;

    /**
     * Метод для обработки данных {@link AgreementCreateProcessDto previousData} и присвоения
     * полного номера договора
     *
     * @param previousData DTO, содержащий данные договора
     * @return {@link AgreementCreateProcessDto} с обновленными данными договора
     */
    @Override
    public AgreementCreateProcessDto process(AgreementCreateProcessDto previousData) {
        String agreementNumber;
        if (previousData.getTravelAgreement().getTravelInsurance().getTravelProgram() == null){
            agreementNumber = repository.generateAgreementNumber(
                previousData.getTravelAgreement()
                    .getTravelInsurance()
                    .getAviationProgram()
                    .getAircraftType()
                    .getAgreementNumber()
            );
        } else {
            agreementNumber = repository.generateAgreementNumber(
                previousData.getTravelAgreement()
                    .getTravelInsurance()
                    .getTravelProgram()
                    .getTravelProgramType()
                    .getAgreementNumber()
            );
        }

        TravelAgreement travelAgreement = previousData.getTravelAgreement();
        travelAgreement.setAgreementNumber(agreementNumber);
        previousData.setTravelAgreement(travelAgreement);
        return previousData;
    }
}
