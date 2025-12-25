package ru.astondevs.mycare.mapper.insurance

import org.mapstruct.Mapper
import ru.astondevs.mycare.dto.insurance.CargoInsuranceDto
import ru.astondevs.mycare.model.entity.Cargo

/**
 * Маппер для преобразования [CargoInsuranceDto] в объект [Cargo].
 *
 * @author Aleksandr Bratchin
 */
@Mapper(componentModel = "spring")
interface CargoMapper {

    /**
     * Преобразование CargoInsuranceDto в Cargo
     */
    fun toEntity(
        cargoInsuranceDto: CargoInsuranceDto
    ): Cargo
}
