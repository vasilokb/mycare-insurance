package ru.astondevs.mycare.service.impl;

import jakarta.transaction.Transactional;
import java.text.MessageFormat;
import java.util.List;
import java.util.UUID;
import lombok.RequiredArgsConstructor;
import org.apache.commons.collections4.CollectionUtils;
import org.springframework.stereotype.Service;
import ru.astondevs.mycare.dto.request.AgreementRenewingRequestDto;
import ru.astondevs.mycare.dto.response.AgreementCreationResponseDto;
import ru.astondevs.mycare.dto.response.AutoAgreementInfoResponseDto;
import ru.astondevs.mycare.dto.response.InsuranceCreationResponseDto;
import ru.astondevs.mycare.exception.AgreementNotFoundException;
import ru.astondevs.mycare.mapper.AutoAgreementMapper;
import ru.astondevs.mycare.model.entity.AutoAgreement;
import ru.astondevs.mycare.repository.AutoAgreementRepository;
import ru.astondevs.mycare.service.AutoAgreementService;
import ru.astondevs.mycare.service.chain.agreement.creation.AgreementCreateChainPart;
import ru.astondevs.mycare.service.chain.agreement.creation.dto.AutoAgreementCreatedProcessDto;
import ru.astondevs.mycare.service.chain.agreement.renewing.AgreementRenewingChainPart;
import ru.astondevs.mycare.service.chain.agreement.renewing.dto.AgreementRenewingProcessDto;
import ru.astondevs.mycare.util.ExceptionMessage;

/**
 * Реализация интерфейса {@linkplain AutoAgreementService}. Предоставляет методы для работы с
 * договорами автострахования
 *
 * @author Mikhail Snikhovskii
 */
@Service
@RequiredArgsConstructor
public class AutoAgreementServiceImpl implements AutoAgreementService {

    private final List<AgreementCreateChainPart> createChainPart;
    private final List<AgreementRenewingChainPart> renewingChainParts;
    private final AutoAgreementRepository autoAgreementRepository;
    private final AutoAgreementMapper autoAgreementMapper;

    /**
     * Выполняет создание договора на страхование автомобиля
     *
     * @param autoInsuranceId id заявления на страхование
     * @return AgreementCreationResponseDto DTO, содержащий ID созданного договора
     */
    @Transactional
    public AgreementCreationResponseDto create(UUID autoInsuranceId) {
        AutoAgreementCreatedProcessDto createProcessDto = new AutoAgreementCreatedProcessDto();
        createProcessDto.setAutoInsuranceId(autoInsuranceId);

        for (var chainPart : createChainPart) {
            chainPart.process(createProcessDto);
        }
        return new AgreementCreationResponseDto(
            createProcessDto.getAutoAgreement().getAutoAgreementId());
    }

    /**
     * Выполняет продление договора страхования автомобиля
     *
     * @param agreementId Идентификатор договора, действие которого требуется продлить
     * @param requestDto  DTO, хранящее в себе информацию из тела запроса на создание заявления о
     *                    получении страховой выплаты.
     * @return InsuranceCreationResponseDto DTO, содержащий Идентификатор созданного заявления на
     * продление договора автострахования
     */
    @Transactional
    public InsuranceCreationResponseDto renew(UUID agreementId,
        AgreementRenewingRequestDto requestDto) {

        AgreementRenewingProcessDto processDto = AgreementRenewingProcessDto.builder()
            .agreementId(agreementId)
            .requestDto(requestDto)
            .build();

        for (AgreementRenewingChainPart chainPart : renewingChainParts) {
            chainPart.process(processDto);
        }
        return new InsuranceCreationResponseDto(
            processDto.getRenewalInsurance().getAutoInsuranceId());
    }

    /**
     * Метод для возврата коллекции договоров автострахования по идентификатору пользователя
     *
     * @param individualId идентификатор пользователя
     * @return коллекция List<AutoAgreementInfoResponseDto>, содержащая список договоров
     * автострахования пользователя
     */
    @Transactional
    public List<AutoAgreementInfoResponseDto> getAgreementByIndividualId(UUID individualId) {
        List<AutoAgreement> agreements = autoAgreementRepository.findByIndividualId(individualId);
        if (CollectionUtils.isEmpty(agreements)) {
            throw new AgreementNotFoundException(
                MessageFormat.format(
                    ExceptionMessage.AGREEMENT_NOT_FOUND_BY_INDIVIDUAL_ID, individualId
                )
            );
        }
        return autoAgreementMapper.toDtoList(agreements);
    }
}
