package ru.astondevs.mycare.service.impl;

import java.time.LocalDate;
import java.util.List;
import java.util.UUID;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import ru.astondevs.mycare.dto.AgreementDto;
import ru.astondevs.mycare.dto.request.AgreementRequestBody;
import ru.astondevs.mycare.dto.response.listOfPoliciesOfAnIndividualDto.PropertyAgreementResponseDto;
import ru.astondevs.mycare.exception.notfound.AgreementNotFoundException;
import ru.astondevs.mycare.exception.notfound.PropertyInsuranceNotFoundException;
import ru.astondevs.mycare.mapper.AgreementMapper;
import ru.astondevs.mycare.model.entity.Agreement;
import ru.astondevs.mycare.model.entity.PropertyInsurance;
import ru.astondevs.mycare.model.enums.InsuranceStatus;
import ru.astondevs.mycare.model.enums.PaymentStatus;
import ru.astondevs.mycare.repository.AgreementRepository;
import ru.astondevs.mycare.repository.PropertyInsuranceRepository;
import ru.astondevs.mycare.service.AgreementService;
import ru.astondevs.mycare.starterexceptionhandler.exception.NotFoundException;
import ru.astondevs.mycare.util.ConstantsUtil;

/**
 * Реализация сервиса для работы с {@linkplain Agreement}
 *
 * @author Pavel Zhykhar
 */
@Service
@RequiredArgsConstructor
public class AgreementServiceImpl implements AgreementService {

    private final PropertyInsuranceRepository propertyInsuranceRepository;
    private final AgreementRepository agreementRepository;
    private final AgreementMapper agreementMapper;


    /**
     * Поиск данных о {@link Agreement полис страхования} по id
     *
     * @param agreementId id в формате UUID
     * @return Объект Agreement, полис страхования
     * @throws NotFoundException Если полис страхования с указанным id не найдено
     */
    public AgreementDto getAgreementById(UUID agreementId) {
        return agreementRepository.findById(agreementId).map(agreementMapper::mapToDto)
            .orElseThrow(() -> new AgreementNotFoundException(ConstantsUtil.AGREEMENT_NOT_FOUND));
    }

    @Transactional
    public AgreementDto createAgreement(AgreementRequestBody requestBody) {
        PropertyInsurance propertyInsurance = propertyInsuranceRepository.findById(
                requestBody.getPropertyInsuranceId())
            .orElseThrow(() -> new PropertyInsuranceNotFoundException(
                ConstantsUtil.PROPERTY_INSURANCE_NOT_FOUND));

        Agreement agreement = new Agreement();
        agreement.setAgreementNumber(agreementRepository
            .getAgreementNumberByInsuranceId(propertyInsurance
                .getPropertyInsuranceId()));

        agreement.setPropertyInsuranceId(propertyInsurance);
        agreement.setActive(false);
        agreement.setDate(LocalDate.now());
        agreement.setPaymentStatus(PaymentStatus.PENDING);

        Agreement savedAgreement = agreementRepository.save(agreement);

        propertyInsurance.setInsuranceStatus(InsuranceStatus.APPROVED);
        propertyInsuranceRepository.save(propertyInsurance);

        return agreementMapper.mapToDto(savedAgreement);
    }

    @Transactional(readOnly = true)
    @Override
    public List<PropertyAgreementResponseDto> getPropertyAgreement(UUID individualId) {
        List<Agreement> agreements = agreementRepository
            .findByPropertyInsuranceId_IndividualId(individualId);

        if (agreements.isEmpty()) {
            throw new AgreementNotFoundException(ConstantsUtil.AGREEMENT_NOT_FOUND);
        }

        return agreements
            .stream()
            .map(agreementMapper::toIndividualIdResponse)
            .toList();
    }


}
