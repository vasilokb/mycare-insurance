package ru.astondevs.mycare.service.chain.address.impl.add;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.mockito.ArgumentMatchers.any;
import static org.mockito.Mockito.when;

import java.util.Optional;
import java.util.UUID;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;
import ru.astondevs.mycare.model.entity.Individual;
import ru.astondevs.mycare.repository.IndividualRepository;
import ru.astondevs.mycare.service.chain.dto.AddressCreateProcessDto;

/**
 * Модульные тесты для {@linkplain GetIndividualForAddressCreateChainPart}
 *
 * @author Filipp Stavcev
 */
@ExtendWith(MockitoExtension.class)
public class GetIndividualForAddressCreateChainPartTest {

    @Mock
    private IndividualRepository repository;

    @InjectMocks
    private GetIndividualForAddressCreateChainPart chainPart;

    private AddressCreateProcessDto processDto;
    private Individual individual;

    @BeforeEach
    public void setUp() {
        UUID addressId = UUID.randomUUID();
        processDto = new AddressCreateProcessDto();
        processDto.setAddressId(addressId);
        individual = new Individual();
        individual.setIndividualId(addressId);
    }

    /**
     * Успешное получение физ.лица по id
     */
    @Test
    public void testProcessSuccess() {
        when(repository.findById(any(UUID.class))).thenReturn(Optional.of(individual));

        AddressCreateProcessDto result = chainPart.process(processDto);

        assertEquals(individual, result.getIndividual());
    }
}
