package ru.astondevs.mycare.model.entity;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.ManyToOne;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;
import org.hibernate.annotations.JdbcTypeCode;
import org.hibernate.type.SqlTypes;
import ru.astondevs.mycare.model.enums.DocumentType;
import java.time.LocalDateTime;
import java.util.UUID;

/**
 * Документы, подтверждающие повреждения или потери
 *
 * @author Victor Vityushov
 */
@Entity
@Getter
@Setter
@Builder
@AllArgsConstructor
@NoArgsConstructor
public class AutoClaimDocument {

    /**
     * Id документа
     */
    @Id
    @GeneratedValue(strategy = GenerationType.UUID)
    private UUID documentId;

    /**
     * Id заявления
     */
    @ManyToOne
    @JoinColumn(name = "claim_id")
    private AutoInsuranceClaim claim;

    /**
     * Тип документа
     */
    @Column(nullable = false)
    @JdbcTypeCode(SqlTypes.NAMED_ENUM)
    private DocumentType documentType;

    /**
     * Название документа
     */
    @Column(nullable = false)
    private String documentName;

    /**
     * URL документа
     */
    @Column(nullable = false)
    private String documentUrl;

    /**
     * Дата и время загрузки документа
     */
    @Column(insertable = false, nullable = false)
    private LocalDateTime uploadDate;
}
