package ru.astondevs.mycare.service.impl.chain.insurance.impl.claim;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.mockito.Mockito.verify;
import static org.mockito.Mockito.when;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;
import ru.astondevs.mycare.mapper.InsuranceClaimMapper;
import ru.astondevs.mycare.model.entity.InsuranceClaim;
import ru.astondevs.mycare.repository.InsuranceClaimRepository;
import ru.astondevs.mycare.service.impl.chain.claims.impl.MapAndSaveInsuranceClaimChainPart;
import ru.astondevs.mycare.service.impl.dto.InsuranceClaimCreateProcessDto;

@ExtendWith(MockitoExtension.class)
public class MapAndSaveInsuranceClaimChainPartTest {

    @Mock
    private InsuranceClaimRepository insuranceClaimRepository;

    @Mock
    private InsuranceClaimMapper insuranceClaimMapper;

    @InjectMocks
    private MapAndSaveInsuranceClaimChainPart mapAndSaveInsuranceClaimChainPart;

    @Test
    @DisplayName("Этот тест проверяет, правильно ли метод process() преобразует,"
                 + " сохраняет и обновляет объект InsuranceClaimCreateProcessDto "
                 + "с использованием маппера и репозитория.")
    void testProcess() {
        InsuranceClaimCreateProcessDto previousData = new InsuranceClaimCreateProcessDto();
        InsuranceClaim insuranceClaim = new InsuranceClaim();
        InsuranceClaim mappedInsuranceClaim = new InsuranceClaim();
        InsuranceClaimCreateProcessDto expectedData = new InsuranceClaimCreateProcessDto();

        when(insuranceClaimMapper.mapToEntityWithDefaults(
            previousData.getInsuranceClaim())).thenReturn(insuranceClaim);
        when(insuranceClaimRepository.save(insuranceClaim)).thenReturn(mappedInsuranceClaim);
        when(insuranceClaimMapper.mapToDto(mappedInsuranceClaim)).thenReturn(
            expectedData.getInsuranceClaim());

        InsuranceClaimCreateProcessDto result = mapAndSaveInsuranceClaimChainPart.process(
            previousData);

        assertEquals(expectedData.getInsuranceClaim(), result.getInsuranceClaim());

        verify(insuranceClaimRepository).save(insuranceClaim);
        verify(insuranceClaimMapper).mapToEntityWithDefaults(previousData.getInsuranceClaim());
        verify(insuranceClaimMapper).mapToDto(mappedInsuranceClaim);
    }

}
