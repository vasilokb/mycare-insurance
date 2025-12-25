package ru.astondevs.mycare.models.entity;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.EntityListeners;
import jakarta.persistence.EnumType;
import jakarta.persistence.Enumerated;
import jakarta.persistence.FetchType;
import jakarta.persistence.Id;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.ManyToOne;
import jakarta.persistence.Table;
import jakarta.persistence.Version;
import java.time.Instant;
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
import ru.astondevs.mycare.models.enums.ClientType;
import ru.astondevs.mycare.models.enums.InsuranceApplicationStatus;

/**
 * Сущность, представляющая заявление на страховой полис ДМС.
 * <p>
 * Хранит всю информацию о заявлении, включая его статус,
 * связь с программой страхования и идентификаторы связанных сторон.
 *
 * @author Ivan Sergienko
 * @version 2.0
 */
@Entity
@Table(name = "insurance_applications", schema = "dms_service")
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@EqualsAndHashCode(of = "insuranceApplicationId")
@EntityListeners(AuditingEntityListener.class)
@Builder
public class InsuranceApplication {

    /**
     * Уникальный идентификатор заявления (Primary Key).
     */
    @Id
    @Column(name = "insurance_application_id", nullable = false, updatable = false)
    @Builder.Default
    private UUID insuranceApplicationId = UUID.randomUUID();

    /**
     * Версия сущности для реализации оптимистической блокировки.
     */
    @Version
    @Column(name = "version")
    private Long version;

    /**
     * Связанная программа ДМС. Загружается лениво для оптимизации производительности.
     */
    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "dms_program_id", nullable = false)
    private DmsProgram dmsProgram;

    /**
     * Уникальный идентификатор сотрудника страховой компании, обработавшего заявление.
     */
    @Column(name = "employee_id", nullable = false)
    private UUID employeeId;

    /**
     * Уникальный идентификатор клиента.
     */
    @Column(name = "client_id", nullable = false)
    private UUID clientId;

    /**
     * Тип клиента (физическое лицо или представитель компании).
     * <p>
     * Хранится в БД в виде строки (EnumType.STRING) для обеспечения
     * обратной совместимости при добавлении новых типов.
     */
    @Enumerated(EnumType.STRING)
    @Column(name = "client_type", nullable = false)
    private ClientType clientType;

    /**
     * Уникальный номер заявления.
     */
    @Column(name = "number", nullable = false, length = 50, unique = true)
    private String insuranceApplicationNumber;

    /**
     * Текущий статус заявления.
     */
    @Enumerated(EnumType.STRING)
    @Column(name = "status", nullable = false)
    private InsuranceApplicationStatus insuranceApplicationStatus;

    /**
     * Комментарий к заявлению.
     */
    @Column(name = "comment", length = 400)
    private String comment;

    /**
     * Дата и время создания записи (в UTC).
     * <p>
     * Заполняется автоматически при первой вставке (persist)
     * с помощью {@link AuditingEntityListener}.
     * Поле не обновляемое.
     */
    @CreatedDate
    @Column(name = "created_at", nullable = false, updatable = false)
    private Instant createdAt;

    /**
     * Дата и время последнего обновления записи (в UTC).
     * <p>
     * Заполняется (и обновляется) автоматически при операциях
     * persist и merge с помощью {@link AuditingEntityListener}.
     */
    @LastModifiedDate
    @Column(name = "updated_at", nullable = false)
    private Instant updatedAt;
}
