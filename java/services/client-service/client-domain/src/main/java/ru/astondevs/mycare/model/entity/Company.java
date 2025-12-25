package ru.astondevs.mycare.model.entity;

import jakarta.persistence.CascadeType;
import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.OneToMany;
import jakarta.persistence.Table;
import java.time.LocalDate;
import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.List;
import java.util.UUID;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;
import org.hibernate.annotations.CreationTimestamp;
import org.hibernate.annotations.UpdateTimestamp;

/**
 * Юридическое лицо — компания, зарегистрированная в системе.
 * <p>
 * Хранит данные о компании, включая ИНН, ОГРН, адреса и связи с представителями. Расширяет базовую
 * сущность {@link Client}.
 *
 * @author Mikhail Snikhovskii
 * @since 1.0
 */
@Entity
@Table(name = "companies", schema = "client_service")
@Getter
@Setter
@AllArgsConstructor
@NoArgsConstructor
@Builder
public class Company {

    /**
     * Уникальный идентификатор компании.
     */
    @Id
    @GeneratedValue(strategy = GenerationType.UUID)
    @Column(name = "id")
    private UUID id;

    /**
     * Полное наименование компании.
     */
    @Column(name = "full_name", nullable = false)
    private String fullName;

    /**
     * Краткое наименование компании.
     */
    @Column(name = "short_name", nullable = false)
    private String shortName;

    /**
     * ИНН компании.
     */
    @Column(name = "inn", unique = true, nullable = false, length = 12)
    private String inn;

    /**
     * ОГРН компании.
     */
    @Column(name = "ogrn", nullable = false, length = 15)
    private String ogrn;

    /**
     * Дата выдачи ОГРН.
     */
    @Column(name = "ogrn_date", nullable = false)
    private LocalDate ogrnDate;

    /**
     * КПП компании.
     */
    @Column(name = "kpp", nullable = false, length = 9)
    private String kpp;

    /**
     * Дата и время создания записи.
     */
    @CreationTimestamp
    @Column(name = "created_at", nullable = false)
    private LocalDateTime createdAt;

    /**
     * Дата и время последнего обновления записи.
     */
    @UpdateTimestamp
    @Column(name = "updated_at", nullable = false)
    private LocalDateTime updatedAt;

    /**
     * Список адресов компании.
     */
    @OneToMany(mappedBy = "company", cascade = CascadeType.ALL, orphanRemoval = true)
    private List<CompanyAddress> companyAddresses = new ArrayList<>();
}