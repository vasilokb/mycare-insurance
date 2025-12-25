package ru.astondevs.mycare.model.entity;

import java.util.Objects;
import java.util.UUID;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;
import org.springframework.data.annotation.Id;
import org.springframework.data.relational.core.mapping.Column;
import org.springframework.data.relational.core.mapping.Table;

@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Table("moderator")
public class Moderator {
    @Id
    @Column("insurance_specialist_id")
    private UUID insuranceSpecialistId;

    @Column("user_id")
    private UUID userId;

    @Override
    public boolean equals(Object o) {
        if (this == o) return true;
        if (!(o instanceof Moderator)) return false;
        Moderator that = (Moderator) o;
        return Objects.equals(insuranceSpecialistId, that.insuranceSpecialistId);
    }

    @Override
    public int hashCode() {
        return Objects.hash(insuranceSpecialistId);
    }

    @Override
    public String toString() {
        return "Moderator{id=" + insuranceSpecialistId + ", userId=" + userId + "}";
    }
}
