package ru.astondevs.mycare.model.entity;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.ManyToOne;
import jakarta.validation.constraints.NotBlank;
import java.time.LocalDateTime;
import java.util.UUID;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;
import org.hibernate.annotations.JdbcTypeCode;
import org.hibernate.type.SqlTypes;
import ru.astondevs.mycare.model.enums.DocumentType;

/**
 * Документы, подтверждающие повреждения или потери
 *
 * @author Ruslan Radevich
 */
@Entity
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
public class AviationClaimDocument {

    /**
     * id документа
     */
    @Id
    @GeneratedValue(strategy = GenerationType.UUID)
    private UUID aviationClaimDocumentId;

    /**
     * id заявления
     */
    @ManyToOne
    @JoinColumn(name = "aviation_claim_id", nullable = false)
    private AviationClaim aviationClaim;

    /**
     * Тип документа
     */
    @Column(nullable = false)
    @JdbcTypeCode(SqlTypes.NAMED_ENUM)
    private DocumentType documentType;

    /**
     * URL документа
     */
    @Column(nullable = false)
    @NotBlank(message = "Поле не может быть пустым")
    private String documentUrl;

    /**
     * Дата и время загрузки
     */
    @Column(nullable = false)
    private LocalDateTime uploadDate;

    /**
     * Название документа
     */
    @Column(nullable = false)
    @NotBlank(message = "Поле не может быть пустым")
    private String documentName;
}
