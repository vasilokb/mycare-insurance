package ru.astondevs.mycare.service.impl;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertNotNull;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.mockito.ArgumentMatchers.any;
import static org.mockito.Mockito.mock;
import static org.mockito.Mockito.never;
import static org.mockito.Mockito.times;
import static org.mockito.Mockito.verify;
import static org.mockito.Mockito.when;

import java.util.Collections;
import java.util.Iterator;
import java.util.List;
import java.util.Optional;
import java.util.UUID;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Nested;
import org.junit.jupiter.api.Test;
import org.mockito.ArgumentCaptor;
import org.mockito.Captor;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.MockitoAnnotations;
import ru.astondevs.mycare.dto.TravelInsuranceDto;
import ru.astondevs.mycare.dto.TravelProgramDto;
import ru.astondevs.mycare.dto.request.AviationInsuranceRequest;
import ru.astondevs.mycare.dto.request.TravelInsuranceRequest;
import ru.astondevs.mycare.dto.request.TravelInsuranceToRenewDto;
import ru.astondevs.mycare.dto.response.InsuranceByIndividualIdResponse;
import ru.astondevs.mycare.dto.response.InsuranceResponse;
import ru.astondevs.mycare.exception.AgreementNotFoundException;
import ru.astondevs.mycare.exception.InsuranceNotFoundException;
import ru.astondevs.mycare.mapper.OptionsMapper;
import ru.astondevs.mycare.mapper.TravelInsuranceMapper;
import ru.astondevs.mycare.mapper.TravelProgramMapper;
import ru.astondevs.mycare.model.entity.TravelAgreement;
import ru.astondevs.mycare.model.entity.TravelInsurance;
import ru.astondevs.mycare.model.enums.InsuranceStatus;
import ru.astondevs.mycare.repository.OptionsRepository;
import ru.astondevs.mycare.repository.TravelAgreementRepository;
import ru.astondevs.mycare.repository.TravelInsuranceRepository;
import ru.astondevs.mycare.repository.TravelProgramRepository;
import ru.astondevs.mycare.service.chain.insurance.InsuranceCreateChainPart;
import ru.astondevs.mycare.service.chain.insurance.impl.create.CreateOptionsChainPart;
import ru.astondevs.mycare.service.chain.insurance.impl.create.CreateTravelInsuranceChainPart;
import ru.astondevs.mycare.service.chain.insurance.impl.create.CreateTravelProgramChainPart;
import ru.astondevs.mycare.util.ConstantUtil;
import ru.astondevs.mycare.util.constants.ExceptionMessage;
import ru.astondevs.mycare.util.dto.TravelInsuranceToRenewUtil;
import ru.astondevs.mycare.util.dto.request.TravelInsuranceRequestUtil;
import ru.astondevs.mycare.util.dto.response.InsuranceResponseUtil;
import ru.astondevs.mycare.util.model.TravelInsuranceUtil;


public class TravelInsuranceServiceImplTest {

    @Mock
    private TravelInsuranceRepository insuranceRepository;

    @Mock
    private TravelAgreementRepository agreementRepository;

    @Mock
    private OptionsRepository optionsRepository;

    @Mock
    private TravelProgramRepository travelProgramRepository;

    @Mock
    private TravelInsuranceMapper mapper;

    @Mock
    private OptionsMapper optionsMapper;

    @Mock
    private TravelProgramMapper travelProgramMapper;

    @InjectMocks
    private TravelInsuranceServiceImpl travelInsuranceService;

    @Captor
    private ArgumentCaptor<TravelInsurance> insuranceCaptor;

    @Mock
    private List<InsuranceCreateChainPart> insuranceCreateChainParts;

    @Mock
    private Iterator<InsuranceCreateChainPart> travelClaimCreateChainPartIterator;

    @InjectMocks
    private CreateOptionsChainPart createOptionsChainPart;

    @InjectMocks
    private CreateTravelProgramChainPart createTravelProgramChainPart;

    @InjectMocks
    private CreateTravelInsuranceChainPart createTravelInsuranceChainPart;

    private UUID individualId;
    private UUID agreementId;

    private TravelInsurance insuranceExpected;
    private TravelInsuranceRequest travelInsuranceRequestExpected;
    private InsuranceResponse insuranceResponseExpected;

    @BeforeEach
    void setUp() {
        individualId = ConstantUtil.INDIVIDUAL_ID;
        agreementId = ConstantUtil.AGREEMENT_ID;
        MockitoAnnotations.openMocks(this);

        insuranceExpected = TravelInsuranceUtil.getValid();
        insuranceResponseExpected = InsuranceResponseUtil.getValidDto();
        travelInsuranceRequestExpected = TravelInsuranceRequestUtil.getValidDto();
    }

    @Nested
    @DisplayName("Тесты на создание страховки путешествия (create TravelInsuranceRequest)")
    class CreateTravelInsuranceTests {

        @Test
        @DisplayName("Должен успешно создать страховку путешествия")
        void testCreate() {
            TravelInsuranceDto travelInsuranceDto = new TravelInsuranceDto();
            travelInsuranceDto.setTravelInsuranceId(ConstantUtil.INSURANCE_ID);

            when(insuranceCreateChainParts.iterator()).thenReturn(
                travelClaimCreateChainPartIterator);
            when(travelClaimCreateChainPartIterator.hasNext()).thenReturn(true, true, true, false);
            when(travelClaimCreateChainPartIterator.next())
                .thenReturn(createOptionsChainPart)
                .thenReturn(createTravelProgramChainPart)
                .thenReturn(createTravelInsuranceChainPart);
            when(travelProgramMapper.toTravelProgramDto(any(TravelInsuranceRequest.class)))
                .thenReturn(new TravelProgramDto());
            when(mapper.toTravelInsuranceDto(insuranceExpected)).thenReturn(travelInsuranceDto);
            when(mapper.toTravelInsuranceDto(travelInsuranceRequestExpected))
                .thenReturn(travelInsuranceDto);
            when(insuranceRepository.save(any())).thenReturn(insuranceExpected);

            InsuranceResponse insuranceResponseActual = travelInsuranceService.create(
                travelInsuranceRequestExpected);

            verify(insuranceRepository).save(any());
            assertEquals(insuranceResponseExpected, insuranceResponseActual);
            verify(mapper).toTravelInsuranceDto(travelInsuranceRequestExpected);
            verify(travelProgramMapper).toTravelProgramDto(travelInsuranceRequestExpected);
        }
    }

    @Nested
    @DisplayName("Тесты на получение страховок по ID пользователя (getInsuranceByIndividualId)")
    class GetInsuranceByIndividualIdTests {

        @Test
        @DisplayName("Должен вернуть список страховок при их наличии")
        void getInsuranceByIndividualId_ShouldReturnList_WhenInsuranceFound() {
            TravelInsurance insurance = mock(TravelInsurance.class);
            InsuranceByIndividualIdResponse response = mock(InsuranceByIndividualIdResponse.class);

            when(insuranceRepository.findInsuranceByIndividualId(individualId))
                .thenReturn(Collections.singletonList(insurance));
            when(mapper.toIndividualIdResponse(insurance)).thenReturn(response);

            List<InsuranceByIndividualIdResponse> result = travelInsuranceService
                .getInsuranceByIndividualId(individualId);

            assertNotNull(result);
            assertEquals(1, result.size());
            assertEquals(response, result.get(0));
            verify(insuranceRepository).findInsuranceByIndividualId(individualId);
            verify(mapper).toIndividualIdResponse(insurance);
        }

        @Test
        @DisplayName("Должен выбросить InsuranceNotFoundException если страховки не найдены")
        void getInsuranceByIndividualId_ShouldThrowNotFoundException_WhenInsuranceNotFound() {
            when(insuranceRepository.findInsuranceByIndividualId(individualId)).thenReturn(
                Collections.emptyList());

            InsuranceNotFoundException exception = assertThrows(
                InsuranceNotFoundException.class,
                () -> travelInsuranceService.getInsuranceByIndividualId(individualId)
            );
            assertEquals(ExceptionMessage.INSURANCE_NOT_FOUND_BY_INDIVIDUAL_ID.
                getDescription().formatted(individualId), exception.getMessage());
            verify(insuranceRepository).findInsuranceByIndividualId(individualId);
        }

        @Test
        @DisplayName("Должен вернуть несколько страховок при их наличии")
        void getInsuranceByIndividualId_ShouldReturnMultipleInsurances_WhenFound() {
            TravelInsurance insurance1 = mock(TravelInsurance.class);
            TravelInsurance insurance2 = mock(TravelInsurance.class);
            InsuranceByIndividualIdResponse response1 = mock(InsuranceByIndividualIdResponse.class);
            InsuranceByIndividualIdResponse response2 = mock(InsuranceByIndividualIdResponse.class);

            when(insuranceRepository.findInsuranceByIndividualId(individualId))
                .thenReturn(List.of(insurance1, insurance2));
            when(mapper.toIndividualIdResponse(insurance1)).thenReturn(response1);
            when(mapper.toIndividualIdResponse(insurance2)).thenReturn(response2);

            List<InsuranceByIndividualIdResponse> result = travelInsuranceService
                .getInsuranceByIndividualId(individualId);

            assertNotNull(result);
            assertEquals(2, result.size());
            verify(insuranceRepository).findInsuranceByIndividualId(individualId);
            verify(mapper, times(2)).toIndividualIdResponse(any(TravelInsurance.class));
        }
    }

    @Nested
    @DisplayName("Тесты на создание авиационной страховки (create AviationInsuranceRequest)")
    class CreateAviationInsuranceTests {

        @Test
        @DisplayName("Должен успешно создать авиационную страховку")
        void createAviation_ShouldReturnInsuranceId_WhenCreatedSuccessfully() {
            UUID insuranceId = ConstantUtil.INSURANCE_ID;
            AviationInsuranceRequest request = mock(AviationInsuranceRequest.class);
            TravelInsurance travelInsurance = mock(TravelInsurance.class);

            when(mapper.toEntity(request)).thenReturn(travelInsurance);
            when(insuranceRepository.save(travelInsurance)).thenReturn(travelInsurance);
            when(travelInsurance.getTravelInsuranceId()).thenReturn(insuranceId);

            UUID result = travelInsuranceService.create(request).travelInsuranceId();

            assertNotNull(result);
            assertEquals(insuranceId, result);
            verify(mapper, times(1)).toEntity(request);
            verify(insuranceRepository, times(1)).save(travelInsurance);
        }

        @Test
        @DisplayName("Должен корректно обработать сохранение авиационной страховки")
        void createAviation_ShouldHandleSaveCorrectly() {
            AviationInsuranceRequest request = mock(AviationInsuranceRequest.class);
            TravelInsurance travelInsurance = new TravelInsurance();
            travelInsurance.setTravelInsuranceId(ConstantUtil.INSURANCE_ID);

            when(mapper.toEntity(request)).thenReturn(travelInsurance);
            when(insuranceRepository.save(travelInsurance)).thenReturn(travelInsurance);

            InsuranceResponse result = travelInsuranceService.create(request);

            assertNotNull(result);
            assertEquals(ConstantUtil.INSURANCE_ID, result.travelInsuranceId());
            verify(insuranceRepository).save(travelInsurance);
        }
    }

    @Nested
    @DisplayName("Тесты на продление страховки (renew)")
    class RenewInsuranceTests {

        @Test
        @DisplayName("Должен успешно продлить страховку на основе существующего договора")
        void testRenewInsuranceAgreement() {
            TravelInsuranceToRenewDto dto = TravelInsuranceToRenewUtil.createInsuranceDto();
            TravelInsurance existingInsurance = TravelInsuranceToRenewUtil.createInsurance();

            TravelAgreement mockAgreement = mock(TravelAgreement.class);
            when(mockAgreement.getTravelInsurance()).thenReturn(existingInsurance);
            when(agreementRepository.findById(agreementId)).thenReturn(Optional.of(mockAgreement));
            when(insuranceRepository.save(any(TravelInsurance.class)))
                .thenAnswer(invocation -> {
                    TravelInsurance travelInsurance = invocation.getArgument(0);
                    travelInsurance.setTravelInsuranceId(agreementId);
                    return travelInsurance;
                });

            InsuranceResponse renew = travelInsuranceService.renew(agreementId, dto);

            verify(agreementRepository, times(1)).findById(agreementId);
            verify(insuranceRepository, times(1)).save(insuranceCaptor.capture());

            TravelInsurance savedTravelInsurance = insuranceCaptor.getValue();

            assertNotNull(renew);
            assertNotNull(renew.travelInsuranceId());
            assertNotNull(savedTravelInsurance.getTravelInsuranceId());
            assertEquals(existingInsurance.getIndividualId(),
                savedTravelInsurance.getIndividualId());
            assertEquals(dto.startDate(), savedTravelInsurance.getStartDate());
            assertEquals(dto.endDate(), savedTravelInsurance.getEndDate());
            assertEquals(dto.sumInsured(), savedTravelInsurance.getSumInsured());
            assertEquals(dto.cost(), savedTravelInsurance.getCost());
            assertEquals(existingInsurance.getTravelProgram(),
                savedTravelInsurance.getTravelProgram());
            assertEquals(existingInsurance.getInstalment(), savedTravelInsurance.getInstalment());
            assertEquals(existingInsurance.getAviationProgram(),
                savedTravelInsurance.getAviationProgram());
            assertEquals(InsuranceStatus.PENDING, savedTravelInsurance.getInsuranceStatus());
        }

        @Test
        @DisplayName("Должен выбросить AgreementNotFoundException если договор не найден")
        void testRenewInsuranceAgreementNotFound() {
            TravelInsuranceToRenewDto dto = TravelInsuranceToRenewUtil.createInsuranceDto();

            when(agreementRepository.findById(agreementId)).thenReturn(Optional.empty());

            assertThrows(AgreementNotFoundException.class,
                () -> travelInsuranceService.renew(agreementId, dto));

            verify(insuranceRepository, never()).save(any(TravelInsurance.class));
        }
    }
}
