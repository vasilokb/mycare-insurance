package ru.astondevs.mycare.dto.auth.response;

import java.util.UUID;
import lombok.Data;

@Data
public class RoleRepresentationDto {
    private UUID id;
    private String name;
}
