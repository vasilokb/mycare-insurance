package ru.astondevs.mycare.model.dto;

import jakarta.validation.constraints.NotNull;
import java.util.UUID;
import lombok.Data;

@Data
public class ModeratorDTO {
    @NotNull
    private UUID insuranceSpecialistId;

    @NotNull
    private UUID userId;
}
