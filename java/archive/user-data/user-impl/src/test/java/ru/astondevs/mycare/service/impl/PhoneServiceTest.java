package ru.astondevs.mycare.service.impl;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.mockito.ArgumentMatchers.any;
import static org.mockito.Mockito.doNothing;
import static org.mockito.Mockito.times;
import static org.mockito.Mockito.verify;
import static org.mockito.Mockito.when;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;
import ru.astondevs.mycare.dto.phone.PhoneAddDto;
import ru.astondevs.mycare.dto.phone.PhoneDto;
import ru.astondevs.mycare.dto.phone.PhoneIdDto;
import ru.astondevs.mycare.enums.PhoneType;
import ru.astondevs.mycare.repository.PhoneRepository;
import java.util.UUID;

/**
 * Модульные тесты для {@linkplain PhoneService}
 *
 * @author Filipp Stavcev
 */
@ExtendWith(MockitoExtension.class)
public class PhoneServiceTest {

    private static final int ONCE = 1;

    @Mock
    private PhoneRepository repository;

    @InjectMocks
    private PhoneService service;

    private UUID companyId;
    private PhoneDto phoneDto;
    private PhoneAddDto phoneAddDto;

    @BeforeEach
    public void setUp() {
        companyId = UUID.randomUUID();

        phoneDto = new PhoneDto(
            PhoneType.MOBILE,
            "string"
        );

        phoneAddDto = new PhoneAddDto(
            UUID.randomUUID(),
            PhoneType.MOBILE,
            "string"
        );
    }

    @Test
    public void testCreateSuccess() {
        doNothing().when(repository).createPhone(any(UUID.class), any(PhoneDto.class));

        service.create(companyId, phoneDto);

        verify(repository, times(ONCE)).createPhone(companyId, phoneDto);
    }

    @Test
    public void testCreatePhoneToClientSuccess() {
        UUID phoneId = UUID.randomUUID();

        when(repository.createPhoneToClient(any(PhoneAddDto.class))).thenReturn(phoneId);

        PhoneIdDto result = service.createPhoneToClient(phoneAddDto);

        verify(repository, times(ONCE)).createPhoneToClient(phoneAddDto);

        assertEquals(phoneId, result.getPhoneId());
    }
}
