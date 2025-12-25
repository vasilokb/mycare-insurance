package ru.astondevs.mycare.service.impl;

import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.assertThatThrownBy;
import static org.mockito.ArgumentMatchers.any;
import static org.mockito.Mockito.verify;
import static org.mockito.Mockito.when;
import static ru.astondevs.mycare.util.TextConstants.INDIVIDUAL_NOT_FOUND;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;
import ru.astondevs.mycare.dto.id.IndividualIdDto;
import ru.astondevs.mycare.dto.individual.IndividualDto;
import ru.astondevs.mycare.exception.NotFoundException;
import ru.astondevs.mycare.mapper.individual.IndividualMapper;
import ru.astondevs.mycare.model.entity.Individual;
import ru.astondevs.mycare.repository.IndividualRepository;
import java.time.LocalDateTime;
import java.util.Optional;
import java.util.UUID;

/**
 * Модульные тесты для {@linkplain IndividualServiceImpl}
 *
 * @author Filipp Stavcev
 */
@ExtendWith(MockitoExtension.class)
public class IndividualServiceImplTest {

    @Mock
    private IndividualRepository repository;

    @Mock
    private IndividualMapper mapper;

    @InjectMocks
    private IndividualServiceImpl service;

    private UUID individualId;
    private Individual individual;
    private IndividualDto individualDto;

    @BeforeEach
    void setUp() {
        individualId = UUID.randomUUID();
        individual = new Individual();
        individual.setIndividualId(individualId);
        individual.setRegistrationDate(LocalDateTime.now());
        individual.setFeedbackAllowed(true);
        individualDto = new IndividualDto();
    }

    /**
     * Тестирует метод {@link IndividualServiceImpl#findById(UUID)} в случае, если физ.лицо найдено
     * <p>
     * Проверяет, что метод успешно находит физ.лицо по id
     * </p>
     */
    @Test
    void testFindByIdIndividualFound() {
        when(repository.findById(individualId)).thenReturn(Optional.of(individual));

        Individual foundIndividual = service.findById(individualId);

        assertThat(foundIndividual).isEqualTo(individual);

        verify(repository).findById(individualId);
    }

    /**
     * Тестирует метод {@link IndividualServiceImpl#add(IndividualDto)} для успешного добавления
     * физ.лица
     * <p>
     * Проверяет, что метод успешно добавляет новое физ.лицо
     * </p>
     */
    @Test
    void testAdd() {
        when(mapper.toEntity(individualDto)).thenReturn(individual);
        when(repository.save(any(Individual.class))).thenReturn(individual);

        IndividualIdDto result = service.add(individualDto);

        assertThat(result.getIndividualId()).isEqualTo(individualId);

        verify(mapper).toEntity(individualDto);
        verify(repository).save(individual);
    }

    /**
     * Тестирует метод {@link IndividualServiceImpl#create(IndividualDto)} для успешного добавления
     * физ.лица
     * <p>
     * Проверяет, что метод успешно добавляет новое физ.лицо
     * </p>
     */
    @Test
    void testCreate() {
        when(mapper.toEntity(individualDto)).thenReturn(individual);
        when(repository.save(any(Individual.class))).thenReturn(individual);

        IndividualIdDto result = service.create(individualDto);

        assertThat(result.getIndividualId()).isEqualTo(individualId);

        verify(mapper).toEntity(individualDto);
        verify(repository).save(individual);
    }

    /**
     * Тестирует метод {@link IndividualServiceImpl#get(UUID)} в случае, если физ.лицо найдено
     * <p>
     * Проверяет, что метод успешно находит физ.лицо по id и возвращает его DTO
     * </p>
     */
    @Test
    void testGetIndividualFound() {
        when(repository.findById(individualId)).thenReturn(Optional.of(individual));
        when(mapper.toIndividualDto(individual)).thenReturn(individualDto);

        IndividualDto result = service.get(individualId);

        assertThat(result).isEqualTo(individualDto);

        verify(repository).findById(individualId);
        verify(mapper).toIndividualDto(individual);
    }

    /**
     * Тестирует метод {@link IndividualServiceImpl#get(UUID)} в случае, если физ.лицо не найдено
     * <p>
     * Проверяет, что метод выбрасывает исключение {@link NotFoundException}, если
     * физ.лицо с указанным id не найдено
     * </p>
     */
    @Test
    void testGetIndividualNotFound() {
        when(repository.findById(individualId)).thenReturn(Optional.empty());

        assertThatThrownBy(() -> service.get(individualId))
            .isInstanceOf(NotFoundException.class)
            .hasMessageContaining(INDIVIDUAL_NOT_FOUND.get());

        verify(repository).findById(individualId);
    }
}
