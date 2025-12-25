package ru.astondevs.mycare.model.entity;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.ManyToOne;
import jakarta.persistence.Table;
import java.util.Objects;
import java.util.UUID;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;
import org.hibernate.annotations.JdbcTypeCode;
import org.hibernate.proxy.HibernateProxy;
import org.hibernate.type.SqlTypes;
import ru.astondevs.mycare.model.enums.NumberType;

@Getter
@Setter
@AllArgsConstructor
@NoArgsConstructor
@Builder
@Entity
@Table(name = "contact_numbers")
public class ContactNumber {

    @Id
    @GeneratedValue(strategy = GenerationType.UUID)
    @Column(name = "id")
    private UUID id;

    @ManyToOne
    @JoinColumn(name = "employee_id", referencedColumnName = "id", nullable = false)
    private Employee employee;

    @Column(name = "number_type", nullable = false)
    @JdbcTypeCode(SqlTypes.NAMED_ENUM)
    private NumberType numberType;

    @Column(name = "number", nullable = false, length = 20)
    private String number;

    @Column(name = "is_primary", columnDefinition = "BOOLEAN DEFAULT true")
    private boolean isPrimary = true;

    @Override
    public final boolean equals(Object o) {
        if (this == o) {
            return true;
        }
        if (o == null || getClass() != o.getClass()) {
            return false;
        }

        Class<?> oEffectiveClass = o instanceof HibernateProxy ?
            ((HibernateProxy) o).getHibernateLazyInitializer()
                .getPersistentClass()
            : o.getClass();
        Class<?> thisEffectiveClass = this instanceof HibernateProxy ?
            ((HibernateProxy) this).getHibernateLazyInitializer()
                .getPersistentClass()
            : this.getClass();

        if (thisEffectiveClass != oEffectiveClass) {
            return false;
        }

        ContactNumber contactNumber = (ContactNumber) o;
        return getId() != null && Objects.equals(getId(), contactNumber.getId());
    }

    @Override
    public final int hashCode() {
        return id != null ? id.hashCode() : 0;
    }
}
