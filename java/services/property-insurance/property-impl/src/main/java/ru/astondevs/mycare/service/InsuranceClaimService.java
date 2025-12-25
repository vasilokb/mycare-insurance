package ru.astondevs.mycare.service;

import java.time.LocalDate;
import java.util.List;
import java.util.UUID;
import org.springframework.data.domain.Pageable;
import ru.astondevs.mycare.dto.InsuranceClaimDto;
import ru.astondevs.mycare.dto.request.ConsiderationOfTheInsuranceEventRequestDto;
import ru.astondevs.mycare.dto.request.InsuranceClaimRequest;
import ru.astondevs.mycare.dto.response.ClaimDetailsResponseDTO;
import ru.astondevs.mycare.dto.response.ConsiderationOfTheInsuranceEventResponseDto;
import ru.astondevs.mycare.dto.response.InsuranceClaimResponse;
import ru.astondevs.mycare.model.entity.InsuranceClaim;
import ru.astondevs.mycare.model.enums.InsuranceStatus;
import ru.astondevs.mycare.service.impl.chain.claims.InsuranceClaimCreateChainPart;
import ru.astondevs.mycare.service.impl.dto.InsuranceClaimCreateProcessDto;

public interface InsuranceClaimService {

    /**
     * Создает страховое заявление, используя предоставленный запрос. Метод преобразует данные из
     * {@link InsuranceClaimRequest} в {@link InsuranceClaimCreateProcessDto} и последовательно
     * обрабатывает его через цепочку частей {@link InsuranceClaimCreateChainPart}.
     *
     * @param request Объект {@link InsuranceClaimRequest}, содержащий данные для создания
     *                страхового заявления
     */
    InsuranceClaimDto create(InsuranceClaimRequest request);

    /**
     * Поиск данных о
     * {@link InsuranceClaim заявлениях на получение страховой выплаты (недвижимость физического
     * лица) - PrSr 5} по id
     *
     * @param individualId id в формате UUID
     * @return List<InsuranceClaimsDto.java>, заявления на получение страховой выплаты по
     * недвижимости физического лица
     */
    List<InsuranceClaimResponse> getClaimsByIndividualId(UUID individualId);

    List<InsuranceClaimResponse> findByFilters(InsuranceStatus status,
        LocalDate dateFrom, LocalDate dateTo, Pageable pageable);

    /**
     * Поиск подробных данных о
     * {@link InsuranceClaim заявлениях на получение страховой выплаты (недвижимость физического
     * лица) - PrSr 6} по claimId
     *
     * @param claimId id в формате UUID
     * @return подробная информация по заявлению со списком прилагающихся документов
     */
    ClaimDetailsResponseDTO getClaimDetails(UUID claimId);


    /**
     * Поиск подробных данных о
     * {@link InsuranceClaim PrSr 4 - (Ф/л) Рассмотрение страхового случая сотрудником компании
     * <p>
     *
     * @param claimId             id в формате UUID
     * @param propertyAgreementId id в формате UUID
     * @return Статус APPROVED или REJECTED с описание причины отказа
     */
    ConsiderationOfTheInsuranceEventResponseDto reviewClaim(UUID propertyAgreementId,
        UUID claimId,
        ConsiderationOfTheInsuranceEventRequestDto requestDto);

}
