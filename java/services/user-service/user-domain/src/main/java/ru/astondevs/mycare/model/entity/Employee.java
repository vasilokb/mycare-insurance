package ru.astondevs.mycare.model.entity;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.PrimaryKeyJoinColumn;
import jakarta.persistence.Table;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.EqualsAndHashCode;
import lombok.NoArgsConstructor;
import lombok.experimental.SuperBuilder;

/**
 * Сотрудник страховой компании.
 * <p>
 * Расширяет сущность {@link Individual}.
 *
 * @author Mikhail Snikhovskii
 */
@Data
@EqualsAndHashCode(callSuper = true)
@AllArgsConstructor
@NoArgsConstructor
@Entity
@Table(name = "employees")
@PrimaryKeyJoinColumn(name = "user_id")
@SuperBuilder
public class Employee extends Individual {

    @Column(name = "department", nullable = false, length = 40)
    private String department;

    @Column(name = "position", nullable = false, length = 40)
    private String position;
}
