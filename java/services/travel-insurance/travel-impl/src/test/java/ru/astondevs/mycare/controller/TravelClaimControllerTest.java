package ru.astondevs.mycare.controller;

import static org.junit.jupiter.api.Assertions.assertSame;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.mockito.Mockito.times;
import static org.mockito.Mockito.verify;
import static org.mockito.Mockito.when;

import java.math.BigDecimal;
import java.time.LocalDate;
import java.time.LocalDateTime;
import java.util.Collections;
import java.util.List;
import java.util.UUID;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;
import ru.astondevs.mycare.dto.response.TravelClaimResponseDto;
import ru.astondevs.mycare.exception.ClaimNotFoundException;
import ru.astondevs.mycare.model.enums.InsuranceStatus;
import ru.astondevs.mycare.model.enums.InsuranceType;
import ru.astondevs.mycare.model.enums.PaymentStatus;
import ru.astondevs.mycare.service.TravelClaimService;

@ExtendWith(MockitoExtension.class)
class TravelClaimControllerTest {

    @Mock
    private TravelClaimService service;

    @InjectMocks
    private TravelClaimController travelClaimController;

    @Test
    @DisplayName("GET /claims/{individualId} → 200 OK, возвращает список DTO")
    void getAllClaimsById_ReturnsListDto() {
        UUID individualId = UUID.randomUUID();

        TravelClaimResponseDto dto1 = new TravelClaimResponseDto(
            UUID.randomUUID(),
            new BigDecimal("1000.00"),
            "Разбитый ноутбук",
            LocalDate.of(2024, 1, 15),
            LocalDateTime.of(2024, 1, 20, 14, 30),
            InsuranceStatus.PENDING,
            null,
            UUID.randomUUID(),
            UUID.randomUUID(),
            LocalDate.of(2023, 12, 1),
            true,
            PaymentStatus.PAID,
            "AGREEMENT-123",
            InsuranceType.BASIC,
            Collections.emptyList()
        );

        when(service.getAllClaimsById(individualId)).thenReturn(List.of(dto1));

        List<TravelClaimResponseDto> actual = travelClaimController.getAllClaimsById(individualId);

        assertSame(dto1, actual.get(0));

        verify(service, times(1)).getAllClaimsById(individualId);
    }

    @Test
    @DisplayName("GET /claims/{individualId} → 404 Not Found, если нет заявлений")
    void getAllClaimsById_NotFound() {
        UUID individualId = UUID.randomUUID();

        when(service.getAllClaimsById(individualId))
            .thenThrow(new ClaimNotFoundException("Claims not found"));


        assertThrows(ClaimNotFoundException.class,
            () -> travelClaimController.getAllClaimsById(individualId));
        verify(service, times(1)).getAllClaimsById(individualId);
    }
}
