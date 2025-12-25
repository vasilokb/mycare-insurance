package ru.astondevs.mycare.dto.auth.response;

import com.fasterxml.jackson.annotation.JsonIgnore;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Getter;
import lombok.RequiredArgsConstructor;
import lombok.Setter;
import ru.astondevs.mycare.dto.employee.response.BaseEmployeeDto;

@RequiredArgsConstructor
@AllArgsConstructor
@Getter
@Setter
@Builder
public class AuthorizeResponseDto {

    private BaseEmployeeDto user;

    private String userRole;

    private String jwtToken;

    private long tokenLifetime;

    @JsonIgnore
    private String refreshToken;
}
