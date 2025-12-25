package ru.astondevs.mycare.service.chain.agreement.create;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.mockito.Mockito.mock;
import static org.mockito.Mockito.when;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.MockitoAnnotations;
import ru.astondevs.mycare.model.entity.AviationProgram;
import ru.astondevs.mycare.model.entity.TravelAgreement;
import ru.astondevs.mycare.model.entity.TravelInsurance;
import ru.astondevs.mycare.model.entity.TravelProgram;
import ru.astondevs.mycare.model.enums.AircraftType;
import ru.astondevs.mycare.model.enums.InsuranceType;
import ru.astondevs.mycare.repository.TravelAgreementRepository;
import ru.astondevs.mycare.service.chain.agreement.impl.create.SetAgreementNumberChainPart;
import ru.astondevs.mycare.service.chain.dto.AgreementCreateProcessDto;

/**
 * Тесты для второй части цепочки создания договора на страхование {@link SetAgreementNumberChainPart}.
 * <p>
 * Этот класс содержит тесты для проверки функциональности метода
 * {@link SetAgreementNumberChainPart#process(AgreementCreateProcessDto)}.
 * В тестах проверяется корректность присвоения номера договора в зависимости
 * от наличия {@link AviationProgram} или {@link TravelProgram} в {@link TravelInsurance}.
 * </p>
 *
 * @author Nazar Darvesh
 */
public class SetAgreementNumberChainPartTest {

    @Mock
    private TravelAgreementRepository repository;

    @InjectMocks
    private SetAgreementNumberChainPart setAgreementNumberChainPart;

    private AgreementCreateProcessDto previousData;
    private TravelInsurance travelInsurance;

    @BeforeEach
    void setUp() {
        MockitoAnnotations.openMocks(this);
        TravelAgreement travelAgreement = new TravelAgreement();
        travelInsurance = mock(TravelInsurance.class);
        travelAgreement.setTravelInsurance(travelInsurance);
        previousData = AgreementCreateProcessDto.builder()
            .travelAgreement(travelAgreement)
            .build();
    }

    /**
     * Тестирует метод {@link SetAgreementNumberChainPart#process(AgreementCreateProcessDto)}.
     * <p>
     * Проверяет установку номера договора, когда существует {@link AviationProgram}.
     * </p>
     */
    @Test
    void process_ShouldSetAgreementNumber_WhenAviationProgramExists() {
        AviationProgram aviationProgram = mock(AviationProgram.class);
        AircraftType aircraftType = mock(AircraftType.class);

        when(travelInsurance.getAviationProgram()).thenReturn(aviationProgram);
        when(aviationProgram.getAircraftType()).thenReturn(aircraftType);
        when(aircraftType.getAgreementNumber()).thenReturn(4);

        String expectedAgreementNumber = "TRL-424110007";
        when(repository.generateAgreementNumber(4)).thenReturn(expectedAgreementNumber);

        AgreementCreateProcessDto result = setAgreementNumberChainPart.process(previousData);

        assertEquals(expectedAgreementNumber, result.getTravelAgreement().getAgreementNumber());
    }

    /**
     * Тестирует метод {@link SetAgreementNumberChainPart#process(AgreementCreateProcessDto)}.
     * <p>
     * Проверяет установку номера договора, когда существует {@link TravelProgram}.
     * </p>
     */
    @Test
    void process_ShouldSetAgreementNumber_WhenTravelProgramExists() {
        TravelProgram travelProgram = mock(TravelProgram.class);
        InsuranceType travelProgramType = mock(InsuranceType.class);

        when(travelInsurance.getTravelProgram()).thenReturn(travelProgram);
        when(travelProgram.getTravelProgramType()).thenReturn(travelProgramType);
        when(travelProgramType.getAgreementNumber()).thenReturn(1);

        String expectedAgreementNumber = "TRL-124110006";
        when(repository.generateAgreementNumber(1)).thenReturn(expectedAgreementNumber);

        AgreementCreateProcessDto result = setAgreementNumberChainPart.process(previousData);

        assertEquals(expectedAgreementNumber, result.getTravelAgreement().getAgreementNumber());
    }
}
