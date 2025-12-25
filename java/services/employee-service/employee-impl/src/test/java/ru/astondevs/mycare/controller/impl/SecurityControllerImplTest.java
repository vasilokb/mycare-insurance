package ru.astondevs.mycare.controller.impl;

import static org.junit.jupiter.api.Assertions.assertDoesNotThrow;
import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertInstanceOf;
import static org.junit.jupiter.api.Assertions.assertNotNull;
import static org.junit.jupiter.api.Assertions.assertSame;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.mockito.ArgumentMatchers.any;
import static org.mockito.ArgumentMatchers.anyString;
import static org.mockito.ArgumentMatchers.eq;
import static org.mockito.ArgumentMatchers.isNull;
import static org.mockito.Mockito.verify;
import static org.mockito.Mockito.when;

import io.vavr.control.Either;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;
import org.springframework.http.ResponseEntity;
import ru.astondevs.mycare.dto.auth.request.AuthorizeRequestDto;
import ru.astondevs.mycare.dto.auth.request.Submit2faRequestDto;
import ru.astondevs.mycare.dto.auth.request.Verify2faRequestDto;
import ru.astondevs.mycare.dto.auth.response.QrResponseDto;
import ru.astondevs.mycare.dto.auth.response.Submit2faResponseDto;
import ru.astondevs.mycare.dto.auth.response.Verify2faResponseDto;
import ru.astondevs.mycare.service.SecurityService;

@ExtendWith(MockitoExtension.class)
public class SecurityControllerImplTest {
    @Mock
    private SecurityService securityService;

    @InjectMocks
    private SecurityControllerImpl securityController;

    @Test
    void authorizeLogin_WhenEitherContainsSubmit2faResponse_ShouldReturnOkWithSubmit2faResponse() {
        AuthorizeRequestDto requestDto = new AuthorizeRequestDto("test@example.com", "password");
        Submit2faResponseDto expectedResponse = new Submit2faResponseDto();

        Either<Submit2faResponseDto, QrResponseDto> eitherResult = Either.left(expectedResponse);

        when(securityService.authorizeUserGoogle(any(AuthorizeRequestDto.class)))
            .thenReturn(eitherResult);

        ResponseEntity<?> result = securityController.authorizeLogin(requestDto);

        assertNotNull(result);
        assertEquals(200, result.getStatusCode().value());
        assertInstanceOf(Submit2faResponseDto.class, result.getBody());
        assertEquals(expectedResponse, result.getBody());

        verify(securityService).authorizeUserGoogle(requestDto);
    }

    @Test
    void authorizeLogin_WhenEitherContainsQrResponse_ShouldReturnOkWithQrResponse() {
        AuthorizeRequestDto requestDto = new AuthorizeRequestDto("test@example.com", "password");
        QrResponseDto expectedResponse = new QrResponseDto();
        expectedResponse.setTotpSecretQRCode("qr-code-data");
        expectedResponse.setEncodedTotpSecret("secret-key");

        Either<Submit2faResponseDto, QrResponseDto> eitherResult = Either.right(expectedResponse);

        when(securityService.authorizeUserGoogle(any(AuthorizeRequestDto.class)))
            .thenReturn(eitherResult);

        ResponseEntity<?> result = securityController.authorizeLogin(requestDto);

        assertNotNull(result);
        assertEquals(200, result.getStatusCode().value());
        assertInstanceOf(QrResponseDto.class, result.getBody());
        QrResponseDto actualBody = (QrResponseDto) result.getBody();
        assertEquals("qr-code-data", actualBody.getTotpSecretQRCode());
        assertEquals("secret-key", actualBody.getEncodedTotpSecret());

        verify(securityService).authorizeUserGoogle(requestDto);
    }

    @Test
    void authorizeLogin_ShouldCallSecurityServiceWithCorrectParameters() {
        AuthorizeRequestDto requestDto = new AuthorizeRequestDto("user@test.com", "userPassword");
        Submit2faResponseDto expectedResponse = new Submit2faResponseDto();

        when(securityService.authorizeUserGoogle(eq(requestDto)))
            .thenReturn(Either.left(expectedResponse));

        ResponseEntity<?> result = securityController.authorizeLogin(requestDto);

        assertNotNull(result);
        verify(securityService).authorizeUserGoogle(requestDto);
    }

    @Test
    void authorizeLogin_WithDifferentEmailAndPassword_ShouldPassThemToSecurityService() {
        AuthorizeRequestDto requestDto = new AuthorizeRequestDto("different@email.com", "differentPassword");
        QrResponseDto expectedResponse = new QrResponseDto();

        when(securityService.authorizeUserGoogle(eq(requestDto)))
            .thenReturn(Either.right(expectedResponse));

        ResponseEntity<?> result = securityController.authorizeLogin(requestDto);

        assertNotNull(result);
        verify(securityService).authorizeUserGoogle(requestDto);
    }

    @Test
    void authorizeLogin_WhenSecurityServiceReturnsLeft_ShouldReturnSubmit2faResponse() {
        AuthorizeRequestDto requestDto = new AuthorizeRequestDto("left@test.com", "leftPassword");
        Submit2faResponseDto submitResponse = new Submit2faResponseDto();

        when(securityService.authorizeUserGoogle(any(AuthorizeRequestDto.class)))
            .thenReturn(Either.left(submitResponse));

        ResponseEntity<?> result = securityController.authorizeLogin(requestDto);

        assertNotNull(result);
        assertEquals(200, result.getStatusCode().value());
        assertEquals(submitResponse, result.getBody());
        assertInstanceOf(Submit2faResponseDto.class, result.getBody());
    }

    @Test
    void authorizeLogin_WhenSecurityServiceReturnsRight_ShouldReturnQrResponse() {
        AuthorizeRequestDto requestDto = new AuthorizeRequestDto("right@test.com", "rightPassword");
        QrResponseDto qrResponse = new QrResponseDto();
        qrResponse.setTotpSecretQRCode("test-qr");
        qrResponse.setKeycloakId("user-123");

        when(securityService.authorizeUserGoogle(any(AuthorizeRequestDto.class)))
            .thenReturn(Either.right(qrResponse));

        ResponseEntity<?> result = securityController.authorizeLogin(requestDto);

        assertNotNull(result);
        assertEquals(200, result.getStatusCode().value());
        assertInstanceOf(QrResponseDto.class, result.getBody());
        QrResponseDto actualBody = (QrResponseDto) result.getBody();
        assertEquals("test-qr", actualBody.getTotpSecretQRCode());
        assertEquals("user-123", actualBody.getKeycloakId());
    }

    @Test
    void authorizeSubmit_ShouldCallSecurityServiceWithCorrectParameters() {
        Submit2faRequestDto requestDto = new Submit2faRequestDto();
        requestDto.setTotpInitialCode("123456");
        requestDto.setEncodedTotpSecret("secret123");
        requestDto.setKeycloakId("user-123");

        String authHeader = "Bearer token-xyz";
        Submit2faResponseDto expectedResponse = new Submit2faResponseDto();

        when(securityService.submit2fa(eq(requestDto), eq(authHeader)))
            .thenReturn(expectedResponse);

        Submit2faResponseDto result = securityController.authorizeSubmit(requestDto, authHeader);

        assertNotNull(result);
        assertEquals(expectedResponse, result);
        verify(securityService).submit2fa(requestDto, authHeader);
    }

    @Test
    void authorizeSubmit_ShouldReturnResponseFromSecurityService() {
        Submit2faRequestDto requestDto = new Submit2faRequestDto();
        requestDto.setTotpInitialCode("654321");

        String authHeader = "Bearer token-abc";
        Submit2faResponseDto expectedResponse = new Submit2faResponseDto();

        when(securityService.submit2fa(any(Submit2faRequestDto.class), anyString()))
            .thenReturn(expectedResponse);

        Submit2faResponseDto result = securityController.authorizeSubmit(requestDto, authHeader);

        assertNotNull(result);
        assertEquals(expectedResponse, result);
    }

    @Test
    void authorizeSubmit_WithDifferentAuthHeader_ShouldPassCorrectHeader() {
        Submit2faRequestDto requestDto = new Submit2faRequestDto();
        String authHeader = "Bearer different-token-123";
        Submit2faResponseDto expectedResponse = new Submit2faResponseDto();

        when(securityService.submit2fa(any(Submit2faRequestDto.class), eq(authHeader)))
            .thenReturn(expectedResponse);

        Submit2faResponseDto result = securityController.authorizeSubmit(requestDto, authHeader);

        assertNotNull(result);
        verify(securityService).submit2fa(any(Submit2faRequestDto.class), eq(authHeader));
    }

    @Test
    void authorizeSubmit_WithDifferentRequestData_ShouldPassCorrectData() {
        Submit2faRequestDto requestDto = new Submit2faRequestDto();
        requestDto.setTotpInitialCode("999888");
        requestDto.setEncodedTotpSecret("different-secret");
        requestDto.setKeycloakId("user-456");

        String authHeader = "Bearer token";
        Submit2faResponseDto expectedResponse = new Submit2faResponseDto();

        when(securityService.submit2fa(eq(requestDto), anyString()))
            .thenReturn(expectedResponse);

        Submit2faResponseDto result = securityController.authorizeSubmit(requestDto, authHeader);

        assertNotNull(result);
        verify(securityService).submit2fa(requestDto, authHeader);
    }

    @Test
    void authorizeSubmit_WhenSecurityServiceThrowsException_ShouldPropagateException() {
        Submit2faRequestDto requestDto = new Submit2faRequestDto();
        String authHeader = "Bearer token-error";

        when(securityService.submit2fa(any(Submit2faRequestDto.class), anyString()))
            .thenThrow(new RuntimeException("Security service error"));

        assertThrows(RuntimeException.class, () -> {
            securityController.authorizeSubmit(requestDto, authHeader);
        });
    }

    @Test
    void authorizeSubmit_WithNullParameters_ShouldHandleGracefully() {
        Submit2faRequestDto requestDto = null;
        String authHeader = null;
        Submit2faResponseDto expectedResponse = new Submit2faResponseDto();

        when(securityService.submit2fa(isNull(), isNull()))
            .thenReturn(expectedResponse);

        assertDoesNotThrow(() -> {
            Submit2faResponseDto result = securityController.authorizeSubmit(requestDto, authHeader);
            assertNotNull(result);
        });
    }

    @Test
    void authorizeSubmit_WithEmptyAuthHeader_ShouldPassEmptyHeader() {
        Submit2faRequestDto requestDto = new Submit2faRequestDto();
        String authHeader = "";
        Submit2faResponseDto expectedResponse = new Submit2faResponseDto();

        when(securityService.submit2fa(any(Submit2faRequestDto.class), eq("")))
            .thenReturn(expectedResponse);

        Submit2faResponseDto result = securityController.authorizeSubmit(requestDto, authHeader);

        assertNotNull(result);
        verify(securityService).submit2fa(any(Submit2faRequestDto.class), eq(""));
    }

    @Test
    void authorizeVerify_ShouldCallSecurityServiceWithCorrectParameters() {
        Verify2faRequestDto requestDto = new Verify2faRequestDto();
        requestDto.setTotp("123456");

        Verify2faResponseDto expectedResponse = new Verify2faResponseDto();
        expectedResponse.setAccessToken("access-token-123");
        expectedResponse.setExpiresIn(300);
        expectedResponse.setRefreshToken("refresh-token-456");

        when(securityService.verify2fa(eq(requestDto)))
            .thenReturn(expectedResponse);

        Verify2faResponseDto result = securityController.authorizeVerify(requestDto);

        assertNotNull(result);
        assertEquals(expectedResponse, result);
        assertEquals("access-token-123", result.getAccessToken());
        assertEquals(300, result.getExpiresIn());
        assertEquals("refresh-token-456", result.getRefreshToken());
        verify(securityService).verify2fa(requestDto);
    }

    @Test
    void authorizeVerify_ShouldReturnResponseFromSecurityService() {
        Verify2faRequestDto requestDto = new Verify2faRequestDto();
        requestDto.setTotp("654321");

        Verify2faResponseDto expectedResponse = new Verify2faResponseDto();

        when(securityService.verify2fa(any(Verify2faRequestDto.class)))
            .thenReturn(expectedResponse);

        Verify2faResponseDto result = securityController.authorizeVerify(requestDto);

        assertNotNull(result);
        assertEquals(expectedResponse, result);
    }

    @Test
    void authorizeVerify_WithDifferentRequestData_ShouldPassCorrectData() {
        Verify2faRequestDto requestDto = new Verify2faRequestDto();
        requestDto.setTotp("999888");

        Verify2faResponseDto expectedResponse = new Verify2faResponseDto();

        when(securityService.verify2fa(eq(requestDto)))
            .thenReturn(expectedResponse);

        Verify2faResponseDto result = securityController.authorizeVerify(requestDto);

        assertNotNull(result);
        verify(securityService).verify2fa(requestDto);
    }

    @Test
    void authorizeVerify_WhenSecurityServiceThrowsException_ShouldPropagateException() {
        Verify2faRequestDto requestDto = new Verify2faRequestDto();

        when(securityService.verify2fa(any(Verify2faRequestDto.class)))
            .thenThrow(new RuntimeException("Security service error"));

        assertThrows(RuntimeException.class, () -> {
            securityController.authorizeVerify(requestDto);
        });
    }

    @Test
    void authorizeVerify_WithNullRequestDto_ShouldHandleGracefully() {
        Verify2faRequestDto requestDto = null;
        Verify2faResponseDto expectedResponse = new Verify2faResponseDto();

        when(securityService.verify2fa(isNull()))
            .thenReturn(expectedResponse);

        assertDoesNotThrow(() -> {
            Verify2faResponseDto result = securityController.authorizeVerify(requestDto);
            assertNotNull(result);
        });
    }

    @Test
    void authorizeVerify_WithEmptyTotp_ShouldPassEmptyValue() {
        Verify2faRequestDto requestDto = new Verify2faRequestDto();
        requestDto.setTotp("");

        Verify2faResponseDto expectedResponse = new Verify2faResponseDto();

        when(securityService.verify2fa(any(Verify2faRequestDto.class)))
            .thenReturn(expectedResponse);

        Verify2faResponseDto result = securityController.authorizeVerify(requestDto);

        assertNotNull(result);
        verify(securityService).verify2fa(any(Verify2faRequestDto.class));
    }

    @Test
    void authorizeVerify_ShouldReturnSameInstanceFromSecurityService() {
        Verify2faRequestDto requestDto = new Verify2faRequestDto();
        Verify2faResponseDto expectedResponse = new Verify2faResponseDto();
        expectedResponse.setAccessToken("token-123");

        when(securityService.verify2fa(any(Verify2faRequestDto.class)))
            .thenReturn(expectedResponse);

        Verify2faResponseDto result = securityController.authorizeVerify(requestDto);

        assertSame(expectedResponse, result);
        assertEquals("token-123", result.getAccessToken());
    }
}
