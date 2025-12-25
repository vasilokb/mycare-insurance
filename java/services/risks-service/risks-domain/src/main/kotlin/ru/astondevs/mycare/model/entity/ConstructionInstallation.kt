package ru.astondevs.mycare.model.entity

import jakarta.persistence.Column
import jakarta.persistence.Entity
import jakarta.persistence.GeneratedValue
import jakarta.persistence.GenerationType
import jakarta.persistence.Id
import jakarta.persistence.JoinColumn
import jakarta.persistence.OneToOne
import java.math.BigDecimal
import java.util.UUID
import org.hibernate.annotations.JdbcTypeCode
import org.hibernate.type.SqlTypes
import ru.astondevs.mycare.model.enums.ConstructionRegion
import ru.astondevs.mycare.model.enums.ConstructionType
import ru.astondevs.mycare.model.enums.RiskTypeConstruction

/**
 * Сущность страхования строительно-монтажных работ
 *
 * @author Azimov Ruslan
 */
@Entity
class ConstructionInstallation(

    /**
     * Id страхования строительно-монтажных работ
     */
    @Id
    @GeneratedValue(strategy = GenerationType.UUID)
    var constructionId: UUID?,

    /**
     * Заявка на страхование
     */
    @OneToOne
    @JoinColumn(name = "risk_insurance_id", nullable = false)
    var riskInsurance: RiskInsurance,

    /**
     * Тип строительно-монтажных работ
     */
    @JdbcTypeCode(SqlTypes.NAMED_ENUM)
    @Column(name = "construction_type", nullable = false)
    var constructionType: ConstructionType,

    /**
     * Площадь строительно-монтажных работ
     */
    @Column(name = "construction_square", nullable = false)
    var constructionSquare: BigDecimal,

    /**
     * Стоимость строительно-монтажных работ
     */
    @Column(name = "construction_cost", nullable = false)
    var constructionCost: BigDecimal,

    /**
     * Регион строительно-монтажных работ
     */
    @JdbcTypeCode(SqlTypes.NAMED_ENUM)
    @Column(name = "construction_region", nullable = false)
    var constructionRegion: ConstructionRegion,

    /**
     * Тип риска строительно-монтажных работ
     */
    @JdbcTypeCode(SqlTypes.NAMED_ENUM)
    @Column(name = "risk_type_construction", nullable = false)
    var riskTypeConstruction: RiskTypeConstruction
)
