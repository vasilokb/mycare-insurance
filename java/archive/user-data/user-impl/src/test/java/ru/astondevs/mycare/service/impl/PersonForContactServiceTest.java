package ru.astondevs.mycare.service.impl;

import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.mockito.ArgumentMatchers.any;
import static org.mockito.Mockito.doNothing;
import static org.mockito.Mockito.times;
import static org.mockito.Mockito.when;
import static org.mockito.Mockito.verify;

import jakarta.persistence.EntityNotFoundException;
import java.time.LocalDate;
import java.time.LocalDateTime;
import java.util.UUID;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;
import ru.astondevs.mycare.dto.person.PersonForContactUpdateDto;
import ru.astondevs.mycare.repository.PersonForContactRepository;

/**
 * Модульные тесты для {@linkplain PersonForContactService}
 *
 * @author Filipp Stavcev
 */
@ExtendWith(MockitoExtension.class)
public class PersonForContactServiceTest {

    private static final int UPDATE_FAILED = 0;
    private static final int UPDATED = 1;
    private static final int ONCE = 1;

    @Mock
    private PersonForContactRepository repository;

    @InjectMocks
    private PersonForContactService service;

    private UUID companyId;
    private PersonForContactUpdateDto dto;

    @BeforeEach
    public void setUp() {
        companyId = UUID.randomUUID();
        dto = new PersonForContactUpdateDto(
            "string",
            "string",
            "string",
            "string",
            LocalDateTime.now(),
            true,
            false,
            "string",
            "string",
            "string",
            LocalDate.now(),
            LocalDate.now().plusYears(5),
            LocalDate.of(1990, 1, 1)
        );
    }

    /**
     * Тестирует метод {@link PersonForContactService#updatePersonForContact(UUID, PersonForContactUpdateDto)}
     * для успешного обновления PFC
     * <p>
     * Этот тест проверяет, что метод успешно обновляет PFC
     * </p>
     */
    @Test
    public void testUpdatePersonForContactSuccess() {
        when(repository.updatePersonForContact(any(UUID.class), any(PersonForContactUpdateDto.class)))
            .thenReturn(UPDATED);

        service.updatePersonForContact(companyId, dto);

        verify(repository, times(ONCE)).updatePersonForContact(companyId, dto);
    }

    /**
     * Тестирует метод {@link PersonForContactService#updatePersonForContact(UUID, PersonForContactUpdateDto)}
     * в случае, если PFC не найден
     * <p>
     * Этот тест проверяет, что метод выбрасывает исключение {@link EntityNotFoundException},
     * если обновление контакта не удалось (репозиторий вернул 0)
     * </p>
     */
    @Test
    public void testUpdatePersonForContactNotFound() {
        when(repository.updatePersonForContact(any(UUID.class), any(PersonForContactUpdateDto.class)))
            .thenReturn(UPDATE_FAILED);

        assertThrows(EntityNotFoundException.class, () -> service.updatePersonForContact(companyId, dto));

        verify(repository, times(ONCE)).updatePersonForContact(companyId, dto);
    }

    /**
     * Тестирует метод {@link PersonForContactService#create(UUID, PersonForContactUpdateDto)}
     * для успешного создания PFC
     * <p>
     * Этот тест проверяет, что метод успешно создает новый PFC
     * </p>
     */
    @Test
    public void testCreatePersonForContact() {
        doNothing().when(repository).createPersonForContact(any(UUID.class),
            any(PersonForContactUpdateDto.class));

        service.create(companyId, dto);

        verify(repository, times(ONCE)).createPersonForContact(companyId, dto);
    }
}
