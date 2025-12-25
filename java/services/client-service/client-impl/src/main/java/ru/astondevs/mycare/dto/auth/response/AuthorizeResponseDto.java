package ru.astondevs.mycare.dto.auth.response;

import com.fasterxml.jackson.annotation.JsonIgnore;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Getter;
import lombok.RequiredArgsConstructor;
import lombok.Setter;
import ru.astondevs.mycare.dto.client.response.BaseClientDto;

@RequiredArgsConstructor
@AllArgsConstructor
@Getter
@Setter
@Builder
public class AuthorizeResponseDto {
    private BaseClientDto client;
    private String clientRole;
    private String jwtToken;
    private long tokenLifetime;
    @JsonIgnore
    private String refreshToken;
}
