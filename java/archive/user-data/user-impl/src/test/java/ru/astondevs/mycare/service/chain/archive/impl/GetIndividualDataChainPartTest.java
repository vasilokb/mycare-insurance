package ru.astondevs.mycare.service.chain.archive.impl;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.mockito.ArgumentMatchers.any;
import static org.mockito.Mockito.verify;
import static org.mockito.Mockito.when;
import static ru.astondevs.mycare.util.TextConstants.INDIVIDUAL_NOT_FOUND;

import jakarta.persistence.EntityNotFoundException;
import java.util.UUID;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;
import ru.astondevs.mycare.model.entity.Individual;
import ru.astondevs.mycare.repository.IndividualRepository;
import ru.astondevs.mycare.service.chain.dto.PassportProcessDto;
import java.util.Optional;

/**
 * Модульные тесты для {@linkplain GetIndividualDataChainPart}
 *
 * @author Filipp Stavcev
 */
@ExtendWith(MockitoExtension.class)
public class GetIndividualDataChainPartTest {

    @Mock
    private IndividualRepository repository;

    @InjectMocks
    private GetIndividualDataChainPart chainPart;

    private PassportProcessDto processDto;
    private Individual individual;
    private UUID individualId;

    @BeforeEach
    public void setUp() {
        individual = new Individual();
        individualId = UUID.randomUUID();
        processDto = new PassportProcessDto();
        processDto.setIndividualId(individualId);
    }

    /**
     * Успешное получение физ.лица по id
     */
    @Test
    public void testProcessSuccess() {
        when(repository.findById(any(UUID.class))).thenReturn(Optional.of(individual));

        PassportProcessDto result = chainPart.process(processDto);

        verify(repository).findById(individualId);

        assertEquals(individual, result.getIndividual());
    }

    /**
     * Проверка обработки ситуации, когда физ.лицо не найдено
     */
    @Test
    public void testProcessIndividualNotFound() {
        when(repository.findById(any(UUID.class))).thenReturn(Optional.empty());

        EntityNotFoundException exception =
            assertThrows(EntityNotFoundException.class, () -> chainPart.process(processDto));

        verify(repository).findById(individualId);

        assertEquals(INDIVIDUAL_NOT_FOUND.get().concat(individualId.toString()), exception.getMessage());
    }
}
