package ru.astondevs.mycare.service.impl;

import java.util.List;
import java.util.UUID;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Propagation;
import org.springframework.transaction.annotation.Transactional;
import ru.astondevs.mycare.dto.response.CreateAgreementResponse;
import ru.astondevs.mycare.dto.response.TravelAgreementByIdDto;
import ru.astondevs.mycare.exception.AgreementNotFoundException;
import ru.astondevs.mycare.mapper.TravelAgreementMapper;
import ru.astondevs.mycare.model.entity.TravelAgreement;
import ru.astondevs.mycare.repository.TravelAgreementRepository;
import ru.astondevs.mycare.service.TravelAgreementService;
import ru.astondevs.mycare.service.chain.agreement.AgreementCreateChainPart;
import ru.astondevs.mycare.service.chain.dto.AgreementCreateProcessDto;
import ru.astondevs.mycare.util.constants.ExceptionMessage;

/**
 * Реализация сервиса для {@linkplain TravelAgreement} договоров на страхование
 *
 * @author Nazar Darveh
 */
@Service
@RequiredArgsConstructor
public class TravelAgreementServiceImpl implements TravelAgreementService {

    private final List<AgreementCreateChainPart> createChainParts;
    private final TravelAgreementRepository repository;
    private final TravelAgreementMapper travelAgreementMapper;

    /**
     * Метод для создания договора на страхование путешествия
     *
     * @param travelInsuranceId id заявки на страхование
     */
    @Transactional(propagation = Propagation.REQUIRES_NEW)
    public CreateAgreementResponse create(UUID travelInsuranceId) {
        if (!repository.existsById(travelInsuranceId)) {
            throw new AgreementNotFoundException(
                ExceptionMessage.AGREEMENT_NOT_FOUND.getDescription().formatted(travelInsuranceId));
        }

        AgreementCreateProcessDto createProcessDto = new AgreementCreateProcessDto();
        createProcessDto.setTravelInsuranceId(travelInsuranceId);
        for (var chainPart : createChainParts) {
            chainPart.process(createProcessDto);
        }
        return new CreateAgreementResponse(createProcessDto.getTravelAgreement().getTravelAgreementId());
    }

    /**
     * Метод для создания списка полисов страхования из travel-service по Id пользователя
     *
     * @param individualId id заявки на страхование
     */
    @Transactional(readOnly = true)
    public List<TravelAgreementByIdDto> findAgreementById (UUID individualId){

        List<TravelAgreement> agreementById = repository.findByTravelInsuranceIndividualId(individualId);
        if(agreementById.isEmpty()){
            throw new AgreementNotFoundException(
                ExceptionMessage.AGREEMENT_NOT_FOUND_BY_INDIVIDUAL_ID.getDescription().formatted(individualId));
        }
        return agreementById.stream().map(travelAgreementMapper::toDto).toList();
    }
}