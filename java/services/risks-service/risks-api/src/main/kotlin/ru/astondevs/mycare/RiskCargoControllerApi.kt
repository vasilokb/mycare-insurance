package ru.astondevs.mycare

import io.swagger.v3.oas.annotations.tags.Tag
import jakarta.validation.Valid
import org.springframework.http.ResponseEntity
import org.springframework.web.bind.annotation.GetMapping
import org.springframework.web.bind.annotation.PathVariable
import org.springframework.web.bind.annotation.RequestMapping
import ru.astondevs.mycare.dto.insurance.CargoAgreementResponseDto
import java.util.UUID

/**
 * Предоставляет API для управления грузами
 *
 * @author Remizov Valerii
 */
@RequestMapping("/api/v1/risks-service/cargo")
@Tag(name = "RiskCargoControllerController", description = "контроллер для управления грузами")
interface RiskCargoControllerApi {
    /**
     * RkSr 6.17 - Просмотр подробной информации по страховому полису (груз)
     *
     * Предназначен для просмотра подробной информации по страховому полису
     */
    @GetMapping("/agreements/{riskAgreementId}")
    fun getCargoAgreement(@Valid @PathVariable riskAgreementId : UUID)
            : ResponseEntity<CargoAgreementResponseDto>
}