package ru.astondevs.mycare.controller

import io.swagger.v3.oas.annotations.Operation
import jakarta.validation.Valid
import org.springframework.http.HttpStatus
import org.springframework.http.ResponseEntity
import org.springframework.web.bind.annotation.GetMapping
import org.springframework.web.bind.annotation.PathVariable
import org.springframework.web.bind.annotation.RestController
import ru.astondevs.mycare.RiskCargoControllerApi
import ru.astondevs.mycare.dto.insurance.CargoAgreementResponseDto
import ru.astondevs.mycare.service.RiskAgreementService
import java.util.UUID

@RestController
class RiskCargoController (
    private val riskAgreementService: RiskAgreementService
    ): RiskCargoControllerApi {
    @GetMapping("/agreements/{riskAgreementId}")
    @Operation(
        summary = "RkSr 6.17 - Просмотр подробной информации по страховому полису (груз)",
        description = "Предназначен для просмотра подробной информации по страховому полису")
    override fun getCargoAgreement(@Valid @PathVariable riskAgreementId : UUID)
            : ResponseEntity<CargoAgreementResponseDto> = ResponseEntity.status(HttpStatus.OK)
        .body(riskAgreementService.getCargoAgreement(riskAgreementId))
}