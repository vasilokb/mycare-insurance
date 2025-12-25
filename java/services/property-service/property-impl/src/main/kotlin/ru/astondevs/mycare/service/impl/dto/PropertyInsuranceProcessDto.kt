package ru.astondevs.mycare.service.impl.dto

import ru.astondevs.mycare.dto.PropertyInsuranceDto
import java.util.UUID


data class PropertyInsuranceProcessDto (
    val individualId: UUID?,
    val insuranceProcessDtoList: List<PropertyInsuranceDto>?,
)
