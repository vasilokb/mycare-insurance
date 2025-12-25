package ru.astondevs.mycare.service.impl;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertNotNull;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;
import static org.mockito.ArgumentMatchers.any;
import static org.mockito.ArgumentMatchers.anyString;
import static org.mockito.ArgumentMatchers.eq;
import static org.mockito.Mockito.verify;
import static org.mockito.Mockito.verifyNoInteractions;
import static org.mockito.Mockito.when;

import io.vavr.control.Either;
import java.util.Map;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.keycloak.representations.idm.UserRepresentation;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;
import org.springframework.data.redis.core.HashOperations;
import org.springframework.data.redis.core.RedisTemplate;
import ru.astondevs.mycare.dto.auth.request.AuthorizeRequestDto;
import ru.astondevs.mycare.dto.auth.request.Verify2faRequestDto;
import ru.astondevs.mycare.dto.auth.response.AuthorizeResponseDto;
import ru.astondevs.mycare.dto.auth.response.QrResponseDto;
import ru.astondevs.mycare.dto.auth.response.Submit2faResponseDto;
import ru.astondevs.mycare.dto.auth.response.Verify2faResponseDto;
import ru.astondevs.mycare.exception.auth.KeycloakUserNotFoundException;
import ru.astondevs.mycare.exception.general.EmployeeNotFoundException;
import ru.astondevs.mycare.service.employee.EmployeeService;
import ru.astondevs.mycare.service.KeycloakService;

@ExtendWith(MockitoExtension.class)
public class SecurityServiceImplTest {

    @Mock
    private EmployeeService employeeService;

    @Mock
    private KeycloakService keycloakService;

    @Mock
    private RedisTemplate<String, Object> redisTemplate;

    @Mock
    private HashOperations<String, Object, Object> hashOperations;

    @InjectMocks
    private SecurityServiceImpl securityService;

    @Test
    void authorizeUserGoogle_WhenEmployeeNotExists_ShouldThrowException() {
        AuthorizeRequestDto requestDto = new AuthorizeRequestDto("test@example.com", "password");
        when(employeeService.isEmployeeExistsByEmail(requestDto.email())).thenReturn(false);

        assertThrows(EmployeeNotFoundException.class, () ->
            securityService.authorizeUserGoogle(requestDto));

        verify(employeeService).isEmployeeExistsByEmail(requestDto.email());
        verifyNoInteractions(keycloakService, redisTemplate);
    }

    @Test
    void authorizeUserGoogle_WhenKeycloakUserNotFound_ShouldThrowException() {
        AuthorizeRequestDto requestDto = new AuthorizeRequestDto("test@example.com", "password");
        when(employeeService.isEmployeeExistsByEmail(requestDto.email())).thenReturn(true);
        when(keycloakService.findUserByUsername(requestDto.email())).thenReturn(null);

        assertThrows(KeycloakUserNotFoundException.class, () ->
            securityService.authorizeUserGoogle(requestDto));

        verify(employeeService).isEmployeeExistsByEmail(requestDto.email());
        verify(keycloakService).findUserByUsername(requestDto.email());
    }

    @Test
    void authorizeUserGoogle_When2FAEnabled_ShouldReturnSubmit2faResponse() {
        AuthorizeRequestDto requestDto = new AuthorizeRequestDto("test@example.com", "password");
        UserRepresentation keycloakUser = new UserRepresentation();
        keycloakUser.setId("user-id");
        keycloakUser.setEmail("test@example.com");

        when(employeeService.isEmployeeExistsByEmail(requestDto.email())).thenReturn(true);
        when(keycloakService.findUserByUsername(requestDto.email())).thenReturn(keycloakUser);
        when(keycloakService.is2FaEnable(keycloakUser.getId())).thenReturn(true);
        when(redisTemplate.opsForHash()).thenReturn(hashOperations);

        Either<Submit2faResponseDto, QrResponseDto> result = securityService.authorizeUserGoogle(requestDto);

        assertTrue(result.isLeft());
        assertNotNull(result.getLeft());

        verify(employeeService).isEmployeeExistsByEmail(requestDto.email());
        verify(keycloakService).findUserByUsername(requestDto.email());
        verify(keycloakService).is2FaEnable(keycloakUser.getId());
        verify(redisTemplate.opsForHash()).putAll(eq("clientData:clientData"), any(Map.class));
    }

    @Test
    void authorizeUserGoogle_When2FADisabled_ShouldReturnQrResponse() {
        AuthorizeRequestDto requestDto = new AuthorizeRequestDto("test@example.com", "password");
        UserRepresentation keycloakUser = new UserRepresentation();
        keycloakUser.setId("user-id");
        keycloakUser.setEmail("test@example.com");

        AuthorizeResponseDto authorizeResponse = new AuthorizeResponseDto();
        authorizeResponse.setJwtToken("token");
        QrResponseDto qrResponse = new QrResponseDto();
        qrResponse.setTotpSecretQRCode("qr-code-data");

        when(employeeService.isEmployeeExistsByEmail(requestDto.email())).thenReturn(true);
        when(keycloakService.findUserByUsername(requestDto.email())).thenReturn(keycloakUser);
        when(keycloakService.is2FaEnable(keycloakUser.getId())).thenReturn(false);
        when(keycloakService.authorize(requestDto.password(), keycloakUser)).thenReturn(authorizeResponse);
        when(keycloakService.getQrRequest(keycloakUser.getId(), authorizeResponse.getJwtToken())).thenReturn(qrResponse);
        when(redisTemplate.opsForHash()).thenReturn(hashOperations);

        Either<Submit2faResponseDto, QrResponseDto> result = securityService.authorizeUserGoogle(requestDto);

        assertTrue(result.isRight());
        QrResponseDto response = result.get();
        assertNotNull(response);
        assertEquals("user-id", response.getKeycloakId());
        assertEquals("token", response.getAccessToken());
        assertEquals("qr-code-data", response.getTotpSecretQRCode());

        verify(employeeService).isEmployeeExistsByEmail(requestDto.email());
        verify(keycloakService).findUserByUsername(requestDto.email());
        verify(keycloakService).is2FaEnable(keycloakUser.getId());
        verify(keycloakService).authorize(requestDto.password(), keycloakUser);
        verify(keycloakService).getQrRequest(keycloakUser.getId(), authorizeResponse.getJwtToken());
        verify(redisTemplate.opsForHash()).putAll(eq("clientData:clientData"), any(Map.class));
    }

    @Test
    void authorizeUserGoogle_ShouldSaveDataToRedis() {
        AuthorizeRequestDto requestDto = new AuthorizeRequestDto("test@example.com", "password");
        UserRepresentation keycloakUser = new UserRepresentation();
        keycloakUser.setId("user-id");
        keycloakUser.setEmail("test@example.com");

        when(employeeService.isEmployeeExistsByEmail(requestDto.email())).thenReturn(true);
        when(keycloakService.findUserByUsername(requestDto.email())).thenReturn(keycloakUser);
        when(keycloakService.is2FaEnable(keycloakUser.getId())).thenReturn(true);
        when(redisTemplate.opsForHash()).thenReturn(hashOperations);

        securityService.authorizeUserGoogle(requestDto);

        verify(redisTemplate.opsForHash()).putAll(eq("clientData:clientData"), any(Map.class));
    }

    @Test
    void authorizeUserGoogle_ShouldCallVerifyUser() {
        AuthorizeRequestDto requestDto = new AuthorizeRequestDto("test@example.com", "password");
        UserRepresentation keycloakUser = new UserRepresentation();
        keycloakUser.setId("user-id");
        keycloakUser.setEmail("test@example.com");

        when(employeeService.isEmployeeExistsByEmail(requestDto.email())).thenReturn(true);
        when(keycloakService.findUserByUsername(requestDto.email())).thenReturn(keycloakUser);
        when(keycloakService.is2FaEnable(keycloakUser.getId())).thenReturn(true);
        when(redisTemplate.opsForHash()).thenReturn(hashOperations);

        securityService.authorizeUserGoogle(requestDto);

        verify(keycloakService).findUserByUsername(requestDto.email());
    }

    @Test
    void verify2fa_ShouldRetrieveCredentialsFromRedisAndCallKeycloakService() {
        Verify2faRequestDto requestDto = new Verify2faRequestDto();
        requestDto.setTotp("123456");
        Verify2faResponseDto expectedResponse = new Verify2faResponseDto();
        expectedResponse.setAccessToken("token123");
        expectedResponse.setExpiresIn(3600);
        expectedResponse.setRefreshToken("refreshToken");

        String expectedEmail = "test@example.com";
        String expectedPassword = "testPassword";
        String hashKey = "clientData:clientData";

        when(redisTemplate.opsForHash()).thenReturn(hashOperations);
        when(hashOperations.get(hashKey, "email")).thenReturn(expectedEmail);
        when(hashOperations.get(hashKey, "password")).thenReturn(expectedPassword);
        when(keycloakService.verify2fa(requestDto, expectedEmail, expectedPassword))
            .thenReturn(expectedResponse);

        Verify2faResponseDto actualResponse = securityService.verify2fa(requestDto);

        assertNotNull(actualResponse);
        assertEquals(expectedResponse, actualResponse);

        verify(redisTemplate.opsForHash()).get(hashKey, "email");
        verify(redisTemplate.opsForHash()).get(hashKey, "password");
        verify(keycloakService).verify2fa(requestDto, expectedEmail, expectedPassword);
    }

    @Test
    void verify2fa_WhenRedisReturnsDifferentCredentials_ShouldPassThemToKeycloak() {
        Verify2faRequestDto requestDto = new Verify2faRequestDto();
        requestDto.setTotp("123456");
        Verify2faResponseDto expectedResponse = new Verify2faResponseDto();
        expectedResponse.setAccessToken("token123");
        expectedResponse.setExpiresIn(3600);
        expectedResponse.setRefreshToken("refreshToken");

        String redisEmail = "another@test.com";
        String redisPassword = "differentPassword";
        String hashKey = "clientData:clientData";

        when(redisTemplate.opsForHash()).thenReturn(hashOperations);
        when(hashOperations.get(hashKey, "email")).thenReturn(redisEmail);
        when(hashOperations.get(hashKey, "password")).thenReturn(redisPassword);
        when(keycloakService.verify2fa(requestDto, redisEmail, redisPassword))
            .thenReturn(expectedResponse);

        Verify2faResponseDto result = securityService.verify2fa(requestDto);

        assertNotNull(result);
        assertEquals("token123", result.getAccessToken());
        assertEquals("refreshToken", result.getRefreshToken());
        assertEquals(3600L, result.getExpiresIn());
        verify(keycloakService).verify2fa(requestDto, redisEmail, redisPassword);
    }

    @Test
    void verify2fa_WhenRedisValueIsNull_ShouldThrowNullPointerException() {
        Verify2faRequestDto requestDto = new Verify2faRequestDto();
        requestDto.setTotp("123456");
        String hashKey = "clientData:clientData";

        when(redisTemplate.opsForHash()).thenReturn(hashOperations);
        when(hashOperations.get(hashKey, "email")).thenReturn(null);

        assertThrows(NullPointerException.class, () -> securityService.verify2fa(requestDto));

        verify(redisTemplate.opsForHash()).get(hashKey, "email");
        verifyNoInteractions(keycloakService);
    }

    @Test
    void verify2fa_WhenKeycloakServiceThrowsException_ShouldPropagateIt() {
        Verify2faRequestDto requestDto = new Verify2faRequestDto();
        requestDto.setTotp("123456");
        String hashKey = "clientData:clientData";

        when(redisTemplate.opsForHash()).thenReturn(hashOperations);
        when(hashOperations.get(hashKey, "email")).thenReturn("test@example.com");
        when(hashOperations.get(hashKey, "password")).thenReturn("password123");
        when(keycloakService.verify2fa(any(), anyString(), anyString()))
            .thenThrow(new RuntimeException("Keycloak authentication failed"));

        assertThrows(RuntimeException.class, () -> securityService.verify2fa(requestDto));

        verify(keycloakService).verify2fa(any(), anyString(), anyString());
    }

    @Test
    void verify2fa_ShouldUseCorrectRedisKey() {
        Verify2faRequestDto requestDto = new Verify2faRequestDto();
        requestDto.setTotp("123456");
        String expectedHashKey = "clientData:clientData";

        when(redisTemplate.opsForHash()).thenReturn(hashOperations);
        when(hashOperations.get(expectedHashKey, "email")).thenReturn("email@test.com");
        when(hashOperations.get(expectedHashKey, "password")).thenReturn("pass123");
        when(keycloakService.verify2fa(any(), anyString(), anyString()))
            .thenReturn(new Verify2faResponseDto());

        securityService.verify2fa(requestDto);

        verify(hashOperations).get(expectedHashKey, "email");
        verify(hashOperations).get(expectedHashKey, "password");
    }
}
