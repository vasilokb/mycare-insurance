package ru.astondevs.mycare.model.entity;

import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.util.UUID;

@Entity
@Data
@NoArgsConstructor
@AllArgsConstructor
public class Moderator {
    /**
     * ID модератора
     */
    @Id
    @GeneratedValue(strategy = GenerationType.UUID)
    UUID insuranceSpecialistId;

    /**
     * ID юзера из таблицы user_service.users
     */
    UUID userId;
}
