package ru.astondevs.mycare.dto.client.response;

import java.util.UUID;
import lombok.Data;

@Data
public class UserRepresentationDto {
    private UUID id;
    private String username;
    private String email;
    private String firstName;
    private String lastName;
    private String phone;
    private String middleName;
    private String birthday;

}
