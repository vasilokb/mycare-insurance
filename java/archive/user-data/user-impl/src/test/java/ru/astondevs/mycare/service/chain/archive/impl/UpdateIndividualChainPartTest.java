package ru.astondevs.mycare.service.chain.archive.impl;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.mockito.ArgumentMatchers.any;
import static org.mockito.Mockito.doAnswer;
import static org.mockito.Mockito.verify;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;
import ru.astondevs.mycare.dto.individual.archive.IndividualArchiveDto;
import ru.astondevs.mycare.mapper.individual.IndividualMapper;
import ru.astondevs.mycare.model.entity.Individual;
import ru.astondevs.mycare.repository.IndividualRepository;
import ru.astondevs.mycare.service.chain.dto.PassportProcessDto;

/**
 * Модульные тесты для {@linkplain UpdateIndividualChainPart}
 *
 * @author Filipp Stavcev
 */
@ExtendWith(MockitoExtension.class)
public class UpdateIndividualChainPartTest {

    private static final int ARG_ZERO = 0;
    private static final int ARG_ONE = 1;

    @Mock
    private IndividualMapper mapper;

    @Mock
    private IndividualRepository repository;

    @InjectMocks
    private UpdateIndividualChainPart chainPart;

    private PassportProcessDto processDto;
    private Individual individual;
    private IndividualArchiveDto individualArchiveDto;

    @BeforeEach
    public void setUp() {
        individual = new Individual();
        individualArchiveDto = new IndividualArchiveDto();
        processDto = new PassportProcessDto();
        processDto.setIndividual(individual);
        processDto.setIndividualArchiveDto(individualArchiveDto);
    }

    /**
     * Успешное обновление физ.лица из архива
     */
    @Test
    public void testProcessSuccess() {
        doAnswer(invocation -> {
            IndividualArchiveDto archiveDto = invocation.getArgument(ARG_ZERO);
            Individual individual = invocation.getArgument(ARG_ONE);
            individual.setFirstName(archiveDto.getFirstName());

            return null;
        })
            .when(mapper)
            .updateIndividualFromArchiveDto(any(IndividualArchiveDto.class), any(Individual.class));

        PassportProcessDto result = chainPart.process(processDto);

        verify(mapper).updateIndividualFromArchiveDto(individualArchiveDto, individual);
        verify(repository).save(individual);

        assertEquals(individualArchiveDto.getFirstName(), individual.getFirstName());
        assertEquals(result, processDto);
    }
}
