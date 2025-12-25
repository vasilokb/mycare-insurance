package ru.astondevs.mycare.service.impl;

import static org.assertj.core.api.Assertions.assertThat;
import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.mockito.ArgumentMatchers.any;
import static org.mockito.Mockito.never;
import static org.mockito.Mockito.times;
import static org.mockito.Mockito.verify;
import static org.mockito.Mockito.verifyNoInteractions;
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
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;
import ru.astondevs.mycare.dto.response.CreateAgreementResponse;
import ru.astondevs.mycare.dto.response.TravelAgreementByIdDto;
import ru.astondevs.mycare.exception.AgreementNotFoundException;
import ru.astondevs.mycare.mapper.TravelAgreementMapper;
import ru.astondevs.mycare.model.entity.AviationProgram;
import ru.astondevs.mycare.model.entity.TravelAgreement;
import ru.astondevs.mycare.model.entity.TravelInsurance;
import ru.astondevs.mycare.model.enums.AircraftType;
import ru.astondevs.mycare.repository.TravelAgreementRepository;
import ru.astondevs.mycare.repository.TravelInsuranceRepository;
import ru.astondevs.mycare.service.chain.agreement.AgreementCreateChainPart;
import ru.astondevs.mycare.service.chain.agreement.impl.create.SaveAgreementChainPart;
import ru.astondevs.mycare.service.chain.agreement.impl.create.SetAgreementNumberChainPart;
import ru.astondevs.mycare.service.chain.agreement.impl.create.TravelInsuranceChainPart;
import ru.astondevs.mycare.util.ConstantUtil;
import ru.astondevs.mycare.util.ObjectMapperUtils;
import ru.astondevs.mycare.util.constants.ExceptionMessage;
import ru.astondevs.mycare.util.dto.response.CreateAgreementResponseUtil;
import ru.astondevs.mycare.util.model.TravelAgreementUtil;

@ExtendWith(MockitoExtension.class)
public class TravelAgreementServiceImplTest {

    @Mock
    private TravelAgreementRepository repository;

    @Mock
    private TravelInsuranceRepository travelInsuranceRepository;

    @Mock
    private TravelAgreementMapper travelAgreementMapper;

    @InjectMocks
    private TravelAgreementServiceImpl service;

    @Mock
    private List<AgreementCreateChainPart> agreementCreateChainParts;

    @Mock
    private Iterator<AgreementCreateChainPart> agreementCreateChainPartIterator;

    @InjectMocks
    private TravelInsuranceChainPart travelInsuranceChainPart;

    @InjectMocks
    private SetAgreementNumberChainPart setAgreementNumberChainPart;

    @InjectMocks
    private SaveAgreementChainPart saveAgreementChainPart;

    private TravelAgreement agreementExpected;
    private CreateAgreementResponse createAgreementResponseExpected;

    @BeforeEach
    void setUp() {
        agreementExpected = TravelAgreementUtil.getValid();
        createAgreementResponseExpected = CreateAgreementResponseUtil.getValidDto();
    }

    @Nested
    @DisplayName("Тесты создания договора")
    class CreateAgreementTests {

        @Test
        @DisplayName("Успешное создание договора через цепочку обработчиков")
        void createAgreement_Success() {
            AviationProgram aviationProgram = new AviationProgram();
            aviationProgram.setAircraftType(AircraftType.LA);
            TravelInsurance travelInsurance = new TravelInsurance();
            travelInsurance.setAviationProgram(aviationProgram);
            travelInsurance.setTravelInsuranceId(ConstantUtil.INSURANCE_ID);

            when(travelInsuranceRepository.findByIdWithoutFetchingRelations(any(UUID.class)))
                .thenReturn(Optional.of(travelInsurance));
            when(repository.existsById(ConstantUtil.INSURANCE_ID))
                .thenReturn(true);
            when(agreementCreateChainParts.iterator()).thenReturn(agreementCreateChainPartIterator);
            when(agreementCreateChainPartIterator.hasNext()).thenReturn(true, true, true, false);
            when(agreementCreateChainPartIterator.next())
                .thenReturn(travelInsuranceChainPart)
                .thenReturn(setAgreementNumberChainPart)
                .thenReturn(saveAgreementChainPart);
            when(repository.save(any())).thenReturn(agreementExpected);

            CreateAgreementResponse createAgreementResponseActual = service.create(
                ConstantUtil.INSURANCE_ID);

            verify(repository).save(any());
            assertEquals(createAgreementResponseExpected, createAgreementResponseActual);
            verify(travelInsuranceRepository).findByIdWithoutFetchingRelations(
                ConstantUtil.INSURANCE_ID);
        }

        @Test
        @DisplayName("Создание договора: страховка не найдена → исключение")
        void createAgreement_InsuranceNotFound_ThrowsException() {
            when(repository.existsById(ConstantUtil.INSURANCE_ID))
                .thenReturn(false);

            assertThrows(AgreementNotFoundException.class,
                () -> service.create(ConstantUtil.INSURANCE_ID));

            verify(repository).existsById(ConstantUtil.INSURANCE_ID);
            verifyNoInteractions(agreementCreateChainParts);
        }
    }

    @Nested
    @DisplayName("Тесты поиска договоров по ID пользователя")
    class FindAgreementByIdTests {

        @Test
        @DisplayName("Поиск полисов: пустой список → исключение NotFoundException")
        void findAgreementById_EmptyList_ThrowsNotFoundException() {

            UUID individualId = UUID.randomUUID();
            when(repository.findByTravelInsuranceIndividualId(individualId))
                .thenReturn(Collections.emptyList());

            AgreementNotFoundException exception = assertThrows(AgreementNotFoundException.class,
                () -> service.findAgreementById(individualId));

            assertEquals(
                ExceptionMessage.AGREEMENT_NOT_FOUND_BY_INDIVIDUAL_ID.getDescription()
                    .formatted(individualId),
                exception.getMessage()
            );
            verify(repository).findByTravelInsuranceIndividualId(individualId);
            verify(travelAgreementMapper, never()).toDto(any());
        }

        @Test
        @DisplayName("Поиск полисов: один полис → список с одним полисом")
        void returnsOneDto() {

            UUID individualId = UUID.randomUUID();
            TravelAgreement agreement = new TravelAgreement();
            TravelAgreementByIdDto dto = ObjectMapperUtils
                .getObject("travelAgreementForIndividualId.json",
                    TravelAgreementByIdDto.class);

            when(repository.findByTravelInsuranceIndividualId(individualId))
                .thenReturn(List.of(agreement));
            when(travelAgreementMapper.toDto(agreement)).thenReturn(dto);

            List<TravelAgreementByIdDto> result = service.findAgreementById(individualId);

            assertEquals(1, result.size());
            assertEquals(dto, result.get(0));
            verify(repository).findByTravelInsuranceIndividualId(individualId);
            verify(travelAgreementMapper).toDto(agreement);
        }

        @Test
        @DisplayName("Поиск договоров: несколько договоров → успешное возвращение списка DTO")
        void findAgreementById_MultipleAgreements_ReturnsDtoList() {
            UUID individualId = UUID.randomUUID();
            TravelAgreement agreement1 = new TravelAgreement();
            TravelAgreement agreement2 = new TravelAgreement();
            TravelAgreementByIdDto dto1 = ObjectMapperUtils
                .getObject("travelAgreementForIndividualId.json",
                    TravelAgreementByIdDto.class);
            TravelAgreementByIdDto dto2 = ObjectMapperUtils
                .getObject("travelAgreementForIndividualId.json",
                    TravelAgreementByIdDto.class);

            when(repository.findByTravelInsuranceIndividualId(individualId))
                .thenReturn(List.of(agreement1, agreement2));
            when(travelAgreementMapper.toDto(agreement1)).thenReturn(dto1);
            when(travelAgreementMapper.toDto(agreement2)).thenReturn(dto2);

            List<TravelAgreementByIdDto> result = service.findAgreementById(individualId);

            assertEquals(2, result.size());
            assertThat(result).containsExactly(dto1, dto2);
            verify(repository).findByTravelInsuranceIndividualId(individualId);
            verify(travelAgreementMapper, times(2)).toDto(any());
        }
    }
}
