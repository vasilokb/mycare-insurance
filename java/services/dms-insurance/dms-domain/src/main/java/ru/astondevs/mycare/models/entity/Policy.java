package ru.astondevs.mycare.models.entity;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.EntityListeners;
import jakarta.persistence.EnumType;
import jakarta.persistence.Enumerated;
import jakarta.persistence.FetchType;
import jakarta.persistence.Id;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.OneToOne;
import jakarta.persistence.PrePersist;
import jakarta.persistence.Table;
import jakarta.persistence.Version;
import java.time.Instant;
import java.time.temporal.ChronoUnit;
import java.util.UUID;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.EqualsAndHashCode;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;
import org.springframework.data.annotation.CreatedDate;
import org.springframework.data.annotation.LastModifiedDate;
import org.springframework.data.jpa.domain.support.AuditingEntityListener;
import ru.astondevs.mycare.models.enums.PolicyStatus;

@Entity
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Table(name = "policies", schema = "dms_service")
@EqualsAndHashCode(of = "policyId")
@EntityListeners(AuditingEntityListener.class)
@Builder
public class Policy {

    /**
     * Уникальный идентификатор полиса
     */
    @Id
    @Column(name = "policy_id", nullable = false, updatable = false)
    @Builder.Default
    private UUID policyId = UUID.randomUUID();

    /**
     * Версия сущности для реализации оптимистической блокировки.
     */
    @Version
    @Column(name = "version")
    private Long version;

    /**
     * Контракт страхования
     */
    @OneToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "insurance_contract_id", nullable = false)
    private InsuranceContract insuranceContract;

    /**
     * Статус полиса
     */
    @Enumerated(EnumType.STRING)
    @Column(name = "status", nullable = false)
    private PolicyStatus status;

    /**
     * Дата начала действия полиса Дата и время создания записи (в UTC).
     * <p>
     * Заполняется автоматически при первой вставке (persist) с помощью
     * {@link AuditingEntityListener}. Поле не обновляемое.
     */
    @CreatedDate
    @Column(name = "start_date", nullable = false, updatable = false)
    private Instant startDate;

    /**
     * Дата окончания действия полиса
     */
    @Column(name = "end_date", nullable = false, updatable = false)
    private Instant endDate;

    /**
     * Номер полиса
     */
    @Column(name = "number", nullable = false, length = 50)
    private String number;

    /**
     * URL документа
     */
    @Column(name = "policy_url", nullable = false, length = 255)
    private String policyUrl;

    /**
     * Дата и время последнего обновления записи (в UTC).
     * <p>
     * Заполняется (и обновляется) автоматически при операциях persist и merge с помощью
     * {@link AuditingEntityListener}.
     */
    @LastModifiedDate
    @Column(name = "updated_at", nullable = false)
    private Instant updatedAt;

    @PrePersist
    private void calculateEndDate() {
        if (this.endDate == null && this.startDate != null) {
            this.endDate = this.startDate.plus(365, ChronoUnit.DAYS);
        }
    }
}