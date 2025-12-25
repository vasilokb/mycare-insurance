package ru.astondevs.mycare.dto.auth.response;

import com.fasterxml.jackson.annotation.JsonProperty;
import java.util.List;
import lombok.Builder;
import lombok.Data;

@Data
@Builder
public class ClientInfoResponseDto {
    @JsonProperty("sub")
    private String id;
    @JsonProperty("email_verified")
    private boolean isVerified;
    @JsonProperty("roles")
    private List<String> roles;
    @JsonProperty("name")
    private String name;
    @JsonProperty("preferred_username")
    private String username;
    @JsonProperty("given_name")
    private String firstName;
    @JsonProperty("family_name")
    private String lastName;
    @JsonProperty("email")
    private String email;
}
