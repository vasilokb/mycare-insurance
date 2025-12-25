package ru.astondevs.mycare.model.entity;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import java.util.UUID;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;
import org.hibernate.annotations.JdbcTypeCode;
import org.hibernate.type.SqlTypes;
import ru.astondevs.mycare.model.enums.PropertyType;
import ru.astondevs.mycare.model.enums.Usage;
import ru.astondevs.mycare.model.enums.WallMaterial;

/**
 * Property разновидность недвижимости для квартир
 *
 * @author Egor Chagorov
 */
@Entity
@AllArgsConstructor
@NoArgsConstructor
@Getter
@Setter
public class Property {

    @Id
    @GeneratedValue(strategy = GenerationType.UUID)
    private UUID propertyId;

    @Column(nullable = false)
    private Integer square;

    @Column(nullable = false)
    private Integer costOfProperty;

    @Column(nullable = false)
    private Integer costOfFinishing;

    @Column(nullable = false)
    private Integer yearBuild;

    /**
     * Тип помещения
     */
    @Column(nullable = false)
    @JdbcTypeCode(SqlTypes.NAMED_ENUM)
    private PropertyType propertyType;

    @Column(nullable = false)
    @JdbcTypeCode(SqlTypes.NAMED_ENUM)
    private WallMaterial wallMaterial;

    @Column(nullable = false)
    @JdbcTypeCode(SqlTypes.NAMED_ENUM)
    private Usage usage;

    @Column(nullable = false)
    private Boolean thirdLiability;
}
