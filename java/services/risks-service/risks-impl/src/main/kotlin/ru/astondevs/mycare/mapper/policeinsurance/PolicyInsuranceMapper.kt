package ru.astondevs.mycare.mapper.insurance

import org.mapstruct.Mapper
import ru.astondevs.mycare.dto.insurance.PolicyInsuranceDto
import ru.astondevs.mycare.model.entity.RiskInsurance

/**
 * Маппер для преобразования [PolicyInsuranceDto] в объекты [RiskInsurance].
 *
 * @author Aleksandr Vasilev
 */
@Mapper
interface PolicyInsuranceMapper {

    /**
     * Преобразует дто [PolicyInsuranceDto] в объект [RiskInsurance].
     *
     * @param policyInsuranceDto Дто, содержащее данные о страховом полисе.
     * @return Сущность [PolicyInsurance].
     */
    fun toEntity(policyInsuranceDto: PolicyInsuranceDto): RiskInsurance

    /**
     * Преобразует сущность [PolicyInsurance] в объект [PolicyInsuranceDto].
     *
     * @param policyInsurance Сущность, представляющая страховой полис.
     * @return Дто [PolicyInsuranceDto].
     */
    fun toDto(policyInsurance: RiskInsurance): PolicyInsuranceDto
}
