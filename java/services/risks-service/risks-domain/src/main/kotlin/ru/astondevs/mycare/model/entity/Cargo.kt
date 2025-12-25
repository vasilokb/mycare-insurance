package ru.astondevs.mycare.model.entity

import jakarta.persistence.Column
import jakarta.persistence.Entity
import jakarta.persistence.FetchType
import jakarta.persistence.GeneratedValue
import jakarta.persistence.GenerationType
import jakarta.persistence.Id
import jakarta.persistence.JoinColumn
import jakarta.persistence.OneToOne
import java.math.BigDecimal
import java.util.UUID
import org.hibernate.annotations.JdbcTypeCode
import org.hibernate.type.SqlTypes
import ru.astondevs.mycare.model.enums.CargoPeriod
import ru.astondevs.mycare.model.enums.CargoType
import ru.astondevs.mycare.model.enums.DeliveryRegion
import ru.astondevs.mycare.model.enums.TransportType

/**
 * Сущность застрахованного груза
 *
 * @author Azimov Ruslan
 */
@Entity
class Cargo(

    /**
     * Id груза
     */
    @Id
    @GeneratedValue(strategy = GenerationType.UUID)
    var cargoId: UUID?,

    /**
     * Заявка на страхование
     */
    @OneToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "risk_insurance_id", nullable = false)
    var riskInsurance: RiskInsurance,

    /**
     * Тип груза
     */
    @JdbcTypeCode(SqlTypes.NAMED_ENUM)
    @Column(name = "cargo_type", nullable = false)
    var cargoType: CargoType,

    /**
     * Регион доставки
     */
    @JdbcTypeCode(SqlTypes.NAMED_ENUM)
    @Column(name = "delivery_region", nullable = false)
    var deliveryRegion: DeliveryRegion,

    /**
     * Цена груза
     */
    @Column(name = "cargo_cost", nullable = false)
    var cargoCost: BigDecimal,

    /**
     * Тип транспорта
     */
    @JdbcTypeCode(SqlTypes.NAMED_ENUM)
    @Column(name = "transport_type", nullable = false)
    var transportType: TransportType,

    /**
     * Периодичность грузоперевозок
     */
    @JdbcTypeCode(SqlTypes.NAMED_ENUM)
    @Column(name = "cargo_period", nullable = false)
    var cargoPeriod: CargoPeriod,
)
