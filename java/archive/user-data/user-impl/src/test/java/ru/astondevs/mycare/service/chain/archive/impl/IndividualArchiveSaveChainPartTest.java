package ru.astondevs.mycare.service.chain.archive.impl;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.mockito.ArgumentMatchers.any;
import static org.mockito.Mockito.verify;
import static org.mockito.Mockito.when;

import java.time.Instant;
import java.util.UUID;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;
import ru.astondevs.mycare.mapper.individual.IndividualMapper;
import ru.astondevs.mycare.model.entity.Individual;
import ru.astondevs.mycare.model.entity.IndividualArchive;
import ru.astondevs.mycare.repository.IndividualArchiveRepository;
import ru.astondevs.mycare.service.chain.dto.PassportProcessDto;

/**
 * Модульные тесты для {@linkplain IndividualArchiveSaveChainPart}
 *
 * @author Filipp Stavcev
 */
@ExtendWith(MockitoExtension.class)
class IndividualArchiveSaveChainPartTest {

    @Mock
    private IndividualMapper mapper;

    @Mock
    private IndividualArchiveRepository repository;

    @InjectMocks
    private IndividualArchiveSaveChainPart chainPart;

    private PassportProcessDto processDto;
    private Individual individual;
    private IndividualArchive individualArchive;

    @BeforeEach
    public void setUp() {
        individual = new Individual();
        individual.setIndividualId(UUID.randomUUID());
        processDto = new PassportProcessDto();
        processDto.setIndividual(individual);
        individualArchive = new IndividualArchive();
        individualArchive.setIndividual(individual);
    }

    /**
     * Успешное сохранение физ.лица в архив
     */
    @Test
    public void testProcessSuccess() {
        when(mapper.toIndividualArchive(any(Individual.class))).thenReturn(individualArchive);

        PassportProcessDto result = chainPart.process(processDto);

        verify(mapper).toIndividualArchive(individual);
        verify(repository).save(individualArchive);

        assertEquals(individual, individualArchive.getIndividual());
        assertEquals(result, processDto);
        assertEquals(Instant.now().getEpochSecond(),
            individualArchive.getDeactivationDate().getEpochSecond(), 1);
    }
}
