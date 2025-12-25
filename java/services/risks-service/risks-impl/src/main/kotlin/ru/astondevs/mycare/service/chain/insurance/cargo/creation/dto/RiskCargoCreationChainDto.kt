package ru.astondevs.mycare.service.chain.claim.dto

import ru.astondevs.mycare.dto.insurance.CargoInsuranceCreateDto
import ru.astondevs.mycare.model.entity.Cargo
import ru.astondevs.mycare.model.entity.RiskInsurance


/**
 * DTO для передачи данных по цепочке процессов создания заявления на груз
 *
 * @author Artyom Karpuk
 */
class RiskCargoCreationChainDto (
    var requestDto: CargoInsuranceCreateDto? = null,
    var insurance: RiskInsurance? = null,
    var cargo: Cargo? = null,
)