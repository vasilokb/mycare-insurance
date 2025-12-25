package ru.astondevs.mycare.mapper.insurance

import org.mapstruct.Mapper
import org.mapstruct.Mapping
import ru.astondevs.mycare.dto.insurance.ConstructionInstallationRequestDto
import ru.astondevs.mycare.dto.shared.ConstructionInstallationDto
import ru.astondevs.mycare.model.entity.ConstructionInstallation

/**
 * Маппер для преобразования [ConstructionInstallation] в объекты [ConstructionInstallationRequestDto].
 *
 * @author Aleksandr Bratchin
 */
@Mapper
interface ConstructionInstallationDtoMapper {

    /**
     * Преобразует дто [ConstructionInstallationRequestDto] в объект [ConstructionInstallation].
     *
     * @param constructionInstallation Дто, с данными для страхования строительно-монтажных работ.
     * @return Сущность [ConstructionInstallation].
     */
    @Mapping(source = "constructionRiskType", target = "riskTypeConstruction")
    fun toEntity(
        constructionInstallation: ConstructionInstallationRequestDto
    ): ConstructionInstallation

    /**
     * Преобразует объект [ConstructionInstallation] в дто [ConstructionInstallationDto].
     *
     * @param constructionInstallation сущность
     * @return Дто [ConstructionInstallationDto].
     */
    fun toDto(constructionInstallation: ConstructionInstallation): ConstructionInstallationDto
}
