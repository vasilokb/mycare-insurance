package ru.astondevs.mycare.service.impl;

import java.time.LocalDateTime;
import java.util.List;
import java.util.UUID;

import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import ru.astondevs.mycare.dto.request.AviationInsuranceRequest;
import ru.astondevs.mycare.dto.request.TravelInsuranceRequest;
import ru.astondevs.mycare.dto.request.TravelInsuranceToRenewDto;
import ru.astondevs.mycare.dto.response.InsuranceResponse;
import ru.astondevs.mycare.dto.response.InsuranceByIndividualIdResponse;
import ru.astondevs.mycare.exception.AgreementNotFoundException;
import ru.astondevs.mycare.exception.InsuranceNotFoundException;
import ru.astondevs.mycare.mapper.TravelInsuranceMapper;
import ru.astondevs.mycare.model.entity.TravelInsurance;
import ru.astondevs.mycare.model.enums.InsuranceStatus;
import ru.astondevs.mycare.repository.TravelAgreementRepository;
import ru.astondevs.mycare.repository.TravelInsuranceRepository;
import ru.astondevs.mycare.service.TravelInsuranceService;
import ru.astondevs.mycare.service.chain.dto.InsuranceCreateProcessDto;
import ru.astondevs.mycare.service.chain.insurance.InsuranceCreateChainPart;
import ru.astondevs.mycare.util.constants.ExceptionMessage;

/**
 * Реализация сервиса для {@linkplain TravelInsurance заявок на страхование в путешествии}
 *
 * @author Nazar Darveh
 */
    @Service
    @RequiredArgsConstructor
    public class TravelInsuranceServiceImpl implements TravelInsuranceService {

        private final List<InsuranceCreateChainPart> createChainParts;
        private final TravelInsuranceRepository insuranceRepository;
        private final TravelAgreementRepository agreementRepository;
        private final TravelInsuranceMapper mapper;

        /**
         * Метод для добавления новой заявки на страхование путешествия.
         *
         * @param travelInsuranceRequest DTO из реквеста, содержащая данные о заявке.
         */
        @Transactional
        public InsuranceResponse create(TravelInsuranceRequest travelInsuranceRequest) {
            InsuranceCreateProcessDto createProcessDto = InsuranceCreateProcessDto.builder()
                    .travelInsuranceRequest(travelInsuranceRequest)
                    .build();
            for (var chainPart : createChainParts) {
                chainPart.process(createProcessDto);
            }
            return new InsuranceResponse(
                    createProcessDto.getTravelInsuranceDto().getTravelInsuranceId()
            );
        }

        /**
         * Получение списка заявок на страхование путешествия по id пользователя
         *
         * @param individualId id пользователя
         * @return список заявок
         */
        @Transactional(readOnly = true)
        public List<InsuranceByIndividualIdResponse> getInsuranceByIndividualId(UUID individualId) {
            List<TravelInsurance> insuranceList = insuranceRepository.findInsuranceByIndividualId(individualId);
            if (insuranceList.isEmpty()) {
                throw new InsuranceNotFoundException(
                        ExceptionMessage.INSURANCE_NOT_FOUND_BY_INDIVIDUAL_ID.getDescription().formatted(individualId));
            }

            return insuranceList
                    .stream()
                    .map(mapper::toIndividualIdResponse)
                    .toList();
        }

        /**
         * Метод для добавления новой заявки на страхование авиации.
         *
         * @param aviationInsuranceRequest DTO из реквеста, содержащая данные о заявке.
         */
        @Transactional
        public InsuranceResponse create(AviationInsuranceRequest aviationInsuranceRequest) {
            TravelInsurance travelInsurance = mapper.toEntity(aviationInsuranceRequest);
            travelInsurance = insuranceRepository.save(travelInsurance);
            return new InsuranceResponse(travelInsurance.getTravelInsuranceId());
        }

        /**
         * Продление договора страхования путём создания новой заявки на основе договора
         *
         * @param travelAgreementId   id договора страхования
         * @param insuranceToRenewDto данные для изменения в новом заявлении
         * @return Dto созданного заявления
         */

        @Transactional()
        public InsuranceResponse renew(UUID travelAgreementId, TravelInsuranceToRenewDto insuranceToRenewDto) {

            TravelInsurance travelInsurance = agreementRepository.findById(travelAgreementId)
                    .orElseThrow(() -> new AgreementNotFoundException(
                            ExceptionMessage.AGREEMENT_NOT_FOUND.getDescription().formatted(travelAgreementId)))
                    .getTravelInsurance();

            TravelInsurance build = new TravelInsurance(null , travelInsurance.getIndividualId(),
                    LocalDateTime.now(), InsuranceStatus.PENDING, null, insuranceToRenewDto.startDate(),
                    insuranceToRenewDto.endDate(), false, insuranceToRenewDto.sumInsured(),
                    travelInsurance.getTravelProgram(), insuranceToRenewDto.cost(),
                    travelInsurance.getInstalment(), travelInsurance.getAviationProgram());

            return new InsuranceResponse(insuranceRepository
                    .save(build)
                    .getTravelInsuranceId());
        }
    }
