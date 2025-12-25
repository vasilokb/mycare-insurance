package ru.astondevs.mycare.model.entity

import jakarta.persistence.Column
import jakarta.persistence.Entity
import jakarta.persistence.GeneratedValue
import jakarta.persistence.GenerationType
import jakarta.persistence.Id
import org.hibernate.annotations.JdbcTypeCode
import org.hibernate.type.SqlTypes
import ru.astondevs.mycare.model.enums.PropertyType
import ru.astondevs.mycare.model.enums.Usage
import ru.astondevs.mycare.model.enums.WallMaterial
import java.util.UUID

/**
 * Property разновидность недвижимости для квартир
 *
 * @author Vladislav Averin
 */
@Entity
class Property (
    @Id
    @GeneratedValue(strategy = GenerationType.UUID)
    var propertyId: UUID? = null,

    @Column(nullable = false)
    var square: Int? = null,

    @Column(nullable = false)
    var costOfProperty: Int? = null,

    @Column(nullable = false)
    var costOfFinishing: Int? = null,

    @Column(nullable = false)
    var yearBuild: Int? = null,

    /**
     * Тип помещения
     */
    @Column(nullable = false)
    @JdbcTypeCode(SqlTypes.NAMED_ENUM)
    var propertyType: PropertyType? = null,

    @Column(nullable = false)
    @JdbcTypeCode(SqlTypes.NAMED_ENUM)
    var wallMaterial: WallMaterial? = null,

    @Column(nullable = false)
    @JdbcTypeCode(SqlTypes.NAMED_ENUM)
    var usage: Usage? = null,

    @Column(nullable = false)
    var thirdLiability: Boolean? = null,
    )
