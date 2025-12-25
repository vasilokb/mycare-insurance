package ru.astondevs.mycare.model.entity;

import jakarta.persistence.CascadeType;
import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.OneToOne;
import jakarta.persistence.Table;
import java.time.LocalDate;
import java.util.UUID;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@AllArgsConstructor
@NoArgsConstructor
@Entity
@Builder
@Table(name = "passports")
public class Passport {

    @Id
    @GeneratedValue(strategy = GenerationType.UUID)
    @Column(name = "id")
    private UUID id;

    @Column(name = "series", nullable = false, length = 4)
    private String series;

    @Column(name = "number", nullable = false, length = 8)
    private String number;

    @Column(name = "validity_date", nullable = false)
    private LocalDate validityDate;

    @Column(name = "department", nullable = false, length = 124)
    private String department;

    @Column(name = "issue_date", nullable = false)
    private LocalDate issueDate;

    @OneToOne(mappedBy = "passport", cascade = CascadeType.ALL)
    private User user;
}
