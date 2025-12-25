package ru.astondevs.mycare.service.impl;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.mockito.Mockito.verify;
import static org.mockito.Mockito.when;

import java.time.LocalDate;
import java.util.UUID;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;
import ru.astondevs.mycare.dto.authority.AuthorityUpdateDto;
import ru.astondevs.mycare.enums.AuthorityDocumentType;
import ru.astondevs.mycare.exception.NotUpdatedException;
import ru.astondevs.mycare.repository.AuthorityRepository;
import ru.astondevs.mycare.util.TextConstants;

/**
 * Модульные тесты для {@linkplain AuthorityServiceImpl}
 *
 * @author Filipp Stavcev
 */
@ExtendWith(MockitoExtension.class)
public class AuthorityServiceImplTest {

    private static final int UPDATED = 1;
    private static final int NOT_UPDATED = 0;

    @Mock
    private AuthorityRepository repository;

    @InjectMocks
    private AuthorityServiceImpl service;

    private UUID companyId;
    private AuthorityUpdateDto authorityUpdateDto;

    @BeforeEach
    public void setUp() {
        companyId = UUID.randomUUID();
        authorityUpdateDto = new AuthorityUpdateDto(
            AuthorityDocumentType.CHARTER,
            "12345",
            LocalDate.now(),
            LocalDate.now()
        );
    }

    /**
     * Тест для проверки успешного обновления полномочий
     * <p>
     * Выполняет следующие шаги:
     * <ul>
     *   <li>Создает случайный UUID для companyId</li>
     *   <li>Создает объект {@link AuthorityUpdateDto} с тестовыми данными</li>
     *   <li>Настраивает mock-объект {@link AuthorityRepository} для возврата 1
     *   при вызове метода updateAuthority</li>
     *   <li>Вызывает метод {@link AuthorityServiceImpl#updateAuthority(UUID, AuthorityUpdateDto)} и
     *   проверяет результат</li>
     *   <li>Проверяет, что метод репозитория {@link AuthorityRepository#updateAuthority(UUID, AuthorityUpdateDto)}
     *   был вызван один раз с ожидаемыми параметрами</li>
     * </ul>
     * </p>
     */
    @Test
    void testUpdateAuthoritySuccessfulUpdate() {
        when(repository.updateAuthority(companyId, authorityUpdateDto)).thenReturn(UPDATED);

        service.updateAuthority(companyId, authorityUpdateDto);

        verify(repository).updateAuthority(companyId, authorityUpdateDto);
    }

    /**
     * Тест для проверки неудачного обновления полномочий
     * <p>
     * Выполняет следующие шаги:
     * <ul>
     *   <li>Создает случайный UUID для companyId</li>
     *   <li>Создает объект {@link AuthorityUpdateDto} с тестовыми данными</li>
     *   <li>Настраивает mock-объект {@link AuthorityRepository} для возврата
     *   0 при вызове метода updateAuthority</li>
     *   <li>Вызывает метод {@link AuthorityServiceImpl#updateAuthority(UUID, AuthorityUpdateDto)} и
     *   проверяет, что выбрасывается исключение {@link NotUpdatedException}</li>
     *   <li>Проверяет, что метод репозитория {@link AuthorityRepository#updateAuthority(UUID, AuthorityUpdateDto)}
     *   был вызван один раз с ожидаемыми параметрами</li>
     *   <li>Проверяет, что сообщение исключения соответствует ожидаемому
     *   значению из {@link TextConstants#AUTHORITY_NOT_UPDATED}</li>
     * </ul>
     * </p>
     */
    @Test
    void testUpdateAuthorityFailureUpdate() {
        when(repository.updateAuthority(companyId, authorityUpdateDto)).thenReturn(NOT_UPDATED);

        NotUpdatedException exception = assertThrows(
            NotUpdatedException.class, () -> service.updateAuthority(companyId, authorityUpdateDto));

        verify(repository).updateAuthority(companyId, authorityUpdateDto);
        assertEquals(TextConstants.AUTHORITY_NOT_UPDATED.get(), exception.getMessage());
    }
}
