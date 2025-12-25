package ru.astondevs.mycare.dto.auth.response;

import com.fasterxml.jackson.annotation.JsonProperty;
import io.swagger.v3.oas.annotations.media.Schema;
import java.util.List;
import lombok.Builder;
import lombok.Data;

@Data
@Builder
@Schema(description = "Информация о пользователе из Keycloak")
public class UserInfoResponseDto {

    @Schema(description = "Идентификатор пользователя (sub в Keycloak)",
        example = "d2f8c3a1-1234-4a56-b789-9876543210ab")
    @JsonProperty("sub")
    private String id;

    @Schema(description = "Флаг подтверждения email",
        example = "true")
    @JsonProperty("email_verified")
    private boolean isVerified;

    @Schema(description = "Список ролей пользователя",
        example = "[\"USER\", \"ADMIN\"]")
    @JsonProperty("roles")
    private List<String> roles;

    @Schema(description = "Полное имя пользователя",
        example = "Иван Петров")
    @JsonProperty("name")
    private String name;

    @Schema(description = "Имя пользователя (username в Keycloak)",
        example = "ivan.petrov")
    @JsonProperty("preferred_username")
    private String username;

    @Schema(description = "Имя пользователя",
        example = "Иван")
    @JsonProperty("given_name")
    private String firstName;

    @Schema(description = "Фамилия пользователя",
        example = "Петров")
    @JsonProperty("family_name")
    private String lastName;

    @Schema(description = "Email пользователя",
        example = "ivan.petrov@example.com")
    @JsonProperty("email")
    private String email;
}
