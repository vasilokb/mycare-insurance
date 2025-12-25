package ru.astondevs.mycare.service.chain.address.impl.add;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.mockito.ArgumentMatchers.any;
import static org.mockito.Mockito.verify;
import static org.mockito.Mockito.when;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;
import ru.astondevs.mycare.model.entity.Address;
import ru.astondevs.mycare.model.entity.Individual;
import ru.astondevs.mycare.repository.AddressRepository;
import ru.astondevs.mycare.service.chain.dto.AddressCreateProcessDto;

/**
 * Модульные тесты для {@linkplain SaveAddressCreateEntityChainPart}
 *
 * @author Filipp Stavcev
 */
@ExtendWith(MockitoExtension.class)
public class SaveAddressCreateEntityChainPartTest {

    @Mock
    private AddressRepository repository;

    @InjectMocks
    private SaveAddressCreateEntityChainPart chainPart;

    private AddressCreateProcessDto processDto;
    private Address address;
    private Individual individual;

    @BeforeEach
    public void setUp() {
        address = new Address();
        individual = new Individual();
        processDto = new AddressCreateProcessDto();
        processDto.setAddress(address);
        processDto.setIndividual(individual);
    }

    /**
     * Успешное сохранение {@link Address адреса}
     */
    @Test
    public void testProcessSuccess() {
        when(repository.save(any(Address.class))).thenReturn(address);

        AddressCreateProcessDto result = chainPart.process(processDto);

        verify(repository).save(address);

        assertEquals(address, result.getAddress());
        assertEquals(individual, address.getIndividual());
    }
}
