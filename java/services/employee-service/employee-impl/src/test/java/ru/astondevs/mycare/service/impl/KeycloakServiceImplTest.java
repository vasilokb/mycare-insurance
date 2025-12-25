package ru.astondevs.mycare.service.impl;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertInstanceOf;
import static org.junit.jupiter.api.Assertions.assertNotNull;
import static org.junit.jupiter.api.Assertions.assertNotSame;
import static org.junit.jupiter.api.Assertions.assertNull;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;
import static org.mockito.ArgumentMatchers.any;
import static org.mockito.ArgumentMatchers.anyString;
import static org.mockito.ArgumentMatchers.argThat;
import static org.mockito.ArgumentMatchers.eq;
import static org.mockito.ArgumentMatchers.notNull;
import static org.mockito.Mockito.lenient;
import static org.mockito.Mockito.mock;
import static org.mockito.Mockito.verify;
import static org.mockito.Mockito.when;

import java.util.Map;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.keycloak.representations.AccessTokenResponse;
import org.mockito.ArgumentCaptor;
import org.mockito.Captor;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;
import org.springframework.http.HttpEntity;
import org.springframework.http.HttpHeaders;
import org.springframework.http.HttpMethod;
import org.springframework.http.HttpStatus;
import org.springframework.http.MediaType;
import org.springframework.http.ResponseEntity;
import org.springframework.test.util.ReflectionTestUtils;
import org.springframework.util.MultiValueMap;
import org.springframework.web.client.HttpClientErrorException;
import org.springframework.web.client.HttpStatusCodeException;
import org.springframework.web.client.RestTemplate;
import ru.astondevs.mycare.config.KeycloakConfig;
import ru.astondevs.mycare.dto.auth.request.Submit2faRequestDto;
import ru.astondevs.mycare.dto.auth.request.Verify2faRequestDto;
import ru.astondevs.mycare.dto.auth.response.QrResponseDto;
import ru.astondevs.mycare.dto.auth.response.Submit2faResponseDto;
import ru.astondevs.mycare.dto.auth.response.Verify2faResponseDto;
import ru.astondevs.mycare.exception.auth.KeycloakAccessTokenException;
import ru.astondevs.mycare.exception.auth.KeycloakGetQrException;
import ru.astondevs.mycare.exception.auth.KeycloakSubmit2FaException;
import ru.astondevs.mycare.util.ConstantsUtil;


@ExtendWith(MockitoExtension.class)
public class KeycloakServiceImplTest {

    @Mock
    private RestTemplate restTemplate;

    @Mock
    private KeycloakConfig keycloakConfig;

    @InjectMocks
    private KeycloakServiceImpl keycloakService;

    @Captor
    private ArgumentCaptor<HttpEntity<MultiValueMap<String, String>>> httpEntityCaptor;

    @Captor
    private ArgumentCaptor<HttpEntity<Map<String, String>>> submit2faHttpEntityCaptor;

    @Captor
    private ArgumentCaptor<String> urlCaptor;

    private final String base2FaUrl = "http://keycloak:7000/auth/2fa/";

    private final String tokenUrl = "http://keycloak:8080/auth/realms/master/protocol/openid-connect/token";

    private final String clientSecret = "secret123";

    private final String clientId = "mycare-client";

    @BeforeEach
    void setUp() {
        lenient().when(keycloakConfig.getTokenUrl()).thenReturn(tokenUrl);
        lenient().when(keycloakConfig.getClientId()).thenReturn(clientId);
        lenient().when(keycloakConfig.getClientSecret()).thenReturn(clientSecret);
        ReflectionTestUtils.setField(keycloakService, "base2FaUrl", base2FaUrl);
    }

    @Test
    void getQrRequest_ShouldMakeCorrectApiCall() {
        String keycloakUserId = "user-123";
        String accessToken = "bearer-token-xyz";
        String expectedUrl = base2FaUrl + keycloakUserId + "/generate-2fa";

        QrResponseDto expectedResponse = new QrResponseDto();
        expectedResponse.setTotpSecretQRCode("qr-code-data");
        expectedResponse.setEncodedTotpSecret("secret-key");

        when(restTemplate.exchange(
            eq(expectedUrl),
            eq(HttpMethod.GET),
            any(HttpEntity.class),
            eq(QrResponseDto.class)
        )).thenReturn(ResponseEntity.ok(expectedResponse));

        QrResponseDto result = keycloakService.getQrRequest(keycloakUserId, accessToken);

        assertNotNull(result);
        assertEquals("qr-code-data", result.getTotpSecretQRCode());
        assertEquals("secret-key", result.getEncodedTotpSecret());
    }

    @Test
    void getQrRequest_WhenHttpClientErrorExceptionThrown_ShouldThrowCustomException() {
        String keycloakUserId = "user-789";
        String accessToken = "token-xyz";
        String expectedUrl = base2FaUrl + keycloakUserId + "/generate-2fa";

        HttpClientErrorException exception = new HttpClientErrorException(
            HttpStatus.BAD_REQUEST,
            "Bad Request",
            HttpHeaders.EMPTY,
            "Error response".getBytes(),
            null
        );

        when(restTemplate.exchange(
            eq(expectedUrl),
            eq(HttpMethod.GET),
            any(HttpEntity.class),
            eq(QrResponseDto.class)
        )).thenThrow(exception);

        KeycloakGetQrException thrown = assertThrows(KeycloakGetQrException.class,
            () -> keycloakService.getQrRequest(keycloakUserId, accessToken));

        assertEquals(ConstantsUtil.GET_QR_CODE_ERROR, thrown.getMessage());
    }

    @Test
    void getQrRequest_ShouldCreateEmptyBody() {
        String keycloakUserId = "user-999";
        String accessToken = "token-999";
        String expectedUrl = base2FaUrl + keycloakUserId + "/generate-2fa";

        QrResponseDto expectedResponse = new QrResponseDto();

        lenient().when(restTemplate.exchange(
            eq(expectedUrl),
            eq(HttpMethod.GET),
            argThat((HttpEntity<?> entity) -> {
                @SuppressWarnings("unchecked")
                MultiValueMap<String, String> body = (MultiValueMap<String, String>) entity.getBody();
                return body != null && body.isEmpty();
            }),
            eq(QrResponseDto.class)
        )).thenReturn(ResponseEntity.ok(expectedResponse));

        QrResponseDto result = keycloakService.getQrRequest(keycloakUserId, accessToken);

        assertNotNull(result);
    }

    @Test
    void getQrRequest_WhenRestTemplateReturnsNullBody_ShouldReturnNull() {
        String keycloakUserId = "user-000";
        String accessToken = "token-000";
        String expectedUrl = base2FaUrl + keycloakUserId + "/generate-2fa";

        when(restTemplate.exchange(
            eq(expectedUrl),
            eq(HttpMethod.GET),
            any(HttpEntity.class),
            eq(QrResponseDto.class)
        )).thenReturn(new ResponseEntity<>(HttpStatus.OK));

        QrResponseDto result = keycloakService.getQrRequest(keycloakUserId, accessToken);

        assertNull(result);
    }

    @Test
    void getQrRequest_ShouldBuildCorrectUrlAndHeaders() {
        String keycloakUserId = "user-simple";
        String accessToken = "token-simple";
        String expectedUrl = base2FaUrl + keycloakUserId + "/generate-2fa";

        QrResponseDto expectedResponse = new QrResponseDto();
        expectedResponse.setTotpSecretQRCode("simple-qr");

        when(restTemplate.exchange(
            eq(expectedUrl),
            eq(HttpMethod.GET),
            any(HttpEntity.class),
            eq(QrResponseDto.class)
        )).thenReturn(ResponseEntity.ok(expectedResponse));

        QrResponseDto result = keycloakService.getQrRequest(keycloakUserId, accessToken);

        assertNotNull(result);
        assertEquals("simple-qr", result.getTotpSecretQRCode());

        verify(restTemplate).exchange(
            eq(expectedUrl),
            eq(HttpMethod.GET),
            notNull(),
            eq(QrResponseDto.class)
        );
    }

    @Test
    void submit2fa_ShouldMakeCorrectApiCall() {

        Submit2faRequestDto requestDto = new Submit2faRequestDto();
        requestDto.setTotpInitialCode("123456");
        requestDto.setEncodedTotpSecret("secret123");
        requestDto.setKeycloakId("user-123");

        String authHeader = "Bearer token-xyz";
        String expectedUrl = base2FaUrl + "user-123/submit-2fa";

        when(restTemplate.exchange(
            eq(expectedUrl),
            eq(HttpMethod.POST),
            any(HttpEntity.class),
            eq(String.class)
        )).thenReturn(ResponseEntity.ok("Success"));

        Submit2faResponseDto result = keycloakService.submit2fa(requestDto, authHeader);

        assertNotNull(result);
        assertInstanceOf(Submit2faResponseDto.class, result);

        verify(restTemplate).exchange(
            eq(expectedUrl),
            eq(HttpMethod.POST),
            submit2faHttpEntityCaptor.capture(),
            eq(String.class)
        );

        HttpEntity<Map<String, String>> capturedEntity = submit2faHttpEntityCaptor.getValue();
        HttpHeaders headers = capturedEntity.getHeaders();

        assertEquals("Bearer token-xyz", headers.getFirst(HttpHeaders.AUTHORIZATION));
        assertEquals(MediaType.APPLICATION_JSON, headers.getContentType());
        assertTrue(headers.getAccept().contains(MediaType.APPLICATION_JSON));

        Map<String, String> body = capturedEntity.getBody();
        assertNotNull(body);
        assertEquals("123456", body.get(ConstantsUtil.OTP_INIT_CODE));
        assertEquals("secret123", body.get(ConstantsUtil.ENCODED_OTP_SECRET));
        assertEquals("true", body.get(ConstantsUtil.OVERWRITE));
        assertEquals("myCare", body.get(ConstantsUtil.DEVICE_NAME));
    }

    @Test
    void submit2fa_ShouldExtractTokenFromAuthHeader() {
        Submit2faRequestDto requestDto = new Submit2faRequestDto();
        requestDto.setKeycloakId("user-456");

        String authHeader = "Bearer different-token";

        keycloakService.submit2fa(requestDto, authHeader);

        verify(restTemplate).exchange(
            anyString(),
            eq(HttpMethod.POST),
            httpEntityCaptor.capture(),
            eq(String.class)
        );

        HttpEntity<MultiValueMap<String, String>> capturedEntity = httpEntityCaptor.getValue();
        HttpHeaders headers = capturedEntity.getHeaders();

        assertEquals("Bearer different-token", headers.getFirst(HttpHeaders.AUTHORIZATION));
    }

    @Test
    void submit2fa_WhenHttpStatusCodeExceptionThrown_ShouldThrowCustomException() {
        Submit2faRequestDto requestDto = new Submit2faRequestDto();
        requestDto.setKeycloakId("user-789");

        String authHeader = "Bearer token-abc";

        HttpStatusCodeException exception = mock(HttpStatusCodeException.class);
        when(exception.getStatusCode()).thenReturn(HttpStatus.BAD_REQUEST);
        when(exception.getResponseBodyAsString()).thenReturn("Error response");

        when(restTemplate.exchange(
            anyString(),
            eq(HttpMethod.POST),
            any(HttpEntity.class),
            eq(String.class)
        )).thenThrow(exception);

        KeycloakSubmit2FaException thrown = assertThrows(KeycloakSubmit2FaException.class, () -> {
            keycloakService.submit2fa(requestDto, authHeader);
        });

        assertEquals(ConstantsUtil.SUBMIT_2FA_ERROR, thrown.getMessage());

        verify(exception).getStatusCode();
        verify(exception).getResponseBodyAsString();
    }

    @Test
    void submit2fa_ShouldBuildCorrectUrlWithKeycloakId() {
        Submit2faRequestDto requestDto = new Submit2faRequestDto();
        requestDto.setKeycloakId("special-user-id-123");

        String authHeader = "Bearer token";
        String expectedUrl = base2FaUrl + "special-user-id-123/submit-2fa";

        keycloakService.submit2fa(requestDto, authHeader);

        verify(restTemplate).exchange(
            eq(expectedUrl),
            eq(HttpMethod.POST),
            any(HttpEntity.class),
            eq(String.class)
        );
    }

    @Test
    void submit2fa_ShouldAlwaysReturnNewResponseDto() {
        Submit2faRequestDto requestDto = new Submit2faRequestDto();
        requestDto.setKeycloakId("user-return");
        String authHeader = "Bearer token";

        Submit2faResponseDto result1 = keycloakService.submit2fa(requestDto, authHeader);
        Submit2faResponseDto result2 = keycloakService.submit2fa(requestDto, authHeader);

        assertNotNull(result1);
        assertNotNull(result2);
        assertNotSame(result1, result2);
    }

    @Test
    void submit2fa_ShouldSetCorrectContentTypeAndAcceptHeaders() {
        Submit2faRequestDto requestDto = new Submit2faRequestDto();
        requestDto.setKeycloakId("user-headers");
        String authHeader = "Bearer token";

        keycloakService.submit2fa(requestDto, authHeader);

        verify(restTemplate).exchange(
            anyString(),
            eq(HttpMethod.POST),
            httpEntityCaptor.capture(),
            eq(String.class)
        );

        HttpHeaders headers = httpEntityCaptor.getValue().getHeaders();
        assertEquals(MediaType.APPLICATION_JSON, headers.getContentType());
        assertTrue(headers.getAccept().contains(MediaType.APPLICATION_JSON));
    }

    @Test
    void verify2fa_ShouldMakeCorrectApiCallAndReturnResponse() {
        Verify2faRequestDto requestDto = new Verify2faRequestDto();
        requestDto.setTotp("123456");

        String email = "test@example.com";
        String password = "password123";

        AccessTokenResponse mockResponse = new AccessTokenResponse();
        mockResponse.setToken("access-token-123");
        mockResponse.setExpiresIn(300);
        mockResponse.setRefreshToken("refresh-token-456");

        ResponseEntity<AccessTokenResponse> responseEntity = ResponseEntity.ok(mockResponse);

        when(restTemplate.exchange(
            eq(tokenUrl),
            eq(HttpMethod.POST),
            any(HttpEntity.class),
            eq(AccessTokenResponse.class)
        )).thenReturn(responseEntity);

        Verify2faResponseDto result = keycloakService.verify2fa(requestDto, email, password);

        assertNotNull(result);
        assertEquals("access-token-123", result.getAccessToken());
        assertEquals(300, result.getExpiresIn());
        assertEquals("refresh-token-456", result.getRefreshToken());

        verify(restTemplate).exchange(
            urlCaptor.capture(),
            eq(HttpMethod.POST),
            httpEntityCaptor.capture(),
            eq(AccessTokenResponse.class)
        );

        assertEquals(tokenUrl, urlCaptor.getValue());

        HttpEntity<MultiValueMap<String, String>> capturedEntity = httpEntityCaptor.getValue();
        assertEquals(MediaType.APPLICATION_FORM_URLENCODED,
            capturedEntity.getHeaders().getContentType());

        MultiValueMap<String, String> body = capturedEntity.getBody();
        assertNotNull(body);
        assertEquals(ConstantsUtil.GRANT_TYPE_PASSWORD,
            body.getFirst(ConstantsUtil.GRANT_TYPE_FORM));
        assertEquals(clientId, body.getFirst(ConstantsUtil.CLIENT_ID_FORM));
        assertEquals(email, body.getFirst(ConstantsUtil.CLIENT_USERNAME_FORM));
        assertEquals(password, body.getFirst(ConstantsUtil.CLIENT_PASSWORD_FORM));
        assertEquals(clientSecret, body.getFirst(ConstantsUtil.CLIENT_SECRET_FORM));
        assertEquals("123456", body.getFirst("totp"));
    }

    @Test
    void verify2fa_WhenHttpStatusCodeExceptionThrown_ShouldThrowCustomException() {
        Verify2faRequestDto requestDto = new Verify2faRequestDto();
        requestDto.setTotp("654321");

        String email = "error@example.com";
        String password = "password456";

        HttpStatusCodeException exception = mock(HttpStatusCodeException.class);
        when(exception.getStatusCode()).thenReturn(HttpStatus.BAD_REQUEST);
        when(exception.getResponseBodyAsString()).thenReturn("Invalid OTP");

        when(restTemplate.exchange(
            eq(tokenUrl),
            eq(HttpMethod.POST),
            any(HttpEntity.class),
            eq(AccessTokenResponse.class)
        )).thenThrow(exception);

        KeycloakAccessTokenException thrown = assertThrows(KeycloakAccessTokenException.class,
            () -> {
                keycloakService.verify2fa(requestDto, email, password);
            });

        assertEquals(ConstantsUtil.GET_ACCESS_TOKEN_ERROR, thrown.getMessage());

        verify(exception).getStatusCode();
        verify(exception).getResponseBodyAsString();
    }

    @Test
    void verify2fa_ShouldSetCorrectFormUrlEncodedContentType() {
        Verify2faRequestDto requestDto = new Verify2faRequestDto();
        requestDto.setTotp("111222");

        String email = "content@test.com";
        String password = "pass123";

        AccessTokenResponse mockResponse = new AccessTokenResponse();
        ResponseEntity<AccessTokenResponse> responseEntity = ResponseEntity.ok(mockResponse);

        when(restTemplate.exchange(
            eq(tokenUrl),
            eq(HttpMethod.POST),
            any(HttpEntity.class),
            eq(AccessTokenResponse.class)
        )).thenReturn(responseEntity);

        keycloakService.verify2fa(requestDto, email, password);

        verify(restTemplate).exchange(
            eq(tokenUrl),
            eq(HttpMethod.POST),
            httpEntityCaptor.capture(),
            eq(AccessTokenResponse.class)
        );

        HttpEntity<MultiValueMap<String, String>> capturedEntity = httpEntityCaptor.getValue();
        assertEquals(MediaType.APPLICATION_FORM_URLENCODED,
            capturedEntity.getHeaders().getContentType());
    }

    @Test
    void verify2fa_WithDifferentCredentials_ShouldPassCorrectData() {
        Verify2faRequestDto requestDto = new Verify2faRequestDto();
        requestDto.setTotp("999888");

        String email = "different@user.com";
        String password = "differentPassword";

        AccessTokenResponse mockResponse = new AccessTokenResponse();
        ResponseEntity<AccessTokenResponse> responseEntity = ResponseEntity.ok(mockResponse);

        when(restTemplate.exchange(
            eq(tokenUrl),
            eq(HttpMethod.POST),
            any(HttpEntity.class),
            eq(AccessTokenResponse.class)
        )).thenReturn(responseEntity);

        keycloakService.verify2fa(requestDto, email, password);

        verify(restTemplate).exchange(
            eq(tokenUrl),
            eq(HttpMethod.POST),
            httpEntityCaptor.capture(),
            eq(AccessTokenResponse.class)
        );

        MultiValueMap<String, String> body = httpEntityCaptor.getValue().getBody();
        assertNotNull(body);
        assertEquals(email, body.getFirst(ConstantsUtil.CLIENT_USERNAME_FORM));
        assertEquals(password, body.getFirst(ConstantsUtil.CLIENT_PASSWORD_FORM));
        assertEquals("999888", body.getFirst("totp"));
    }

    @Test
    void verify2fa_ShouldUseKeycloakConfigValues() {
        Verify2faRequestDto requestDto = new Verify2faRequestDto();
        requestDto.setTotp("000111");

        String email = "config@test.com";
        String password = "configPass";

        AccessTokenResponse mockResponse = new AccessTokenResponse();
        ResponseEntity<AccessTokenResponse> responseEntity = ResponseEntity.ok(mockResponse);

        when(restTemplate.exchange(
            eq(tokenUrl),
            eq(HttpMethod.POST),
            any(HttpEntity.class),
            eq(AccessTokenResponse.class)
        )).thenReturn(responseEntity);

        keycloakService.verify2fa(requestDto, email, password);

        verify(restTemplate).exchange(
            eq(tokenUrl),
            eq(HttpMethod.POST),
            httpEntityCaptor.capture(),
            eq(AccessTokenResponse.class)
        );

        MultiValueMap<String, String> body = httpEntityCaptor.getValue().getBody();
        assertNotNull(body);
        assertEquals(clientId, body.getFirst(ConstantsUtil.CLIENT_ID_FORM));
        assertEquals(clientSecret, body.getFirst(ConstantsUtil.CLIENT_SECRET_FORM));
        assertEquals(ConstantsUtil.GRANT_TYPE_PASSWORD,
            body.getFirst(ConstantsUtil.GRANT_TYPE_FORM));
    }

    @Test
    void verify2fa_ShouldReturnNewResponseDtoWithCorrectData() {
        Verify2faRequestDto requestDto = new Verify2faRequestDto();
        requestDto.setTotp("555444");

        String email = "response@test.com";
        String password = "responsePass";

        AccessTokenResponse mockResponse = new AccessTokenResponse();
        mockResponse.setToken("new-access-token");
        mockResponse.setExpiresIn(600);
        mockResponse.setRefreshToken("new-refresh-token");
        mockResponse.setTokenType("Bearer");
        mockResponse.setScope("openid");

        ResponseEntity<AccessTokenResponse> responseEntity = ResponseEntity.ok(mockResponse);

        when(restTemplate.exchange(
            eq(tokenUrl),
            eq(HttpMethod.POST),
            any(HttpEntity.class),
            eq(AccessTokenResponse.class)
        )).thenReturn(responseEntity);

        Verify2faResponseDto result = keycloakService.verify2fa(requestDto, email, password);

        assertNotNull(result);
        assertEquals("new-access-token", result.getAccessToken());
        assertEquals(600, result.getExpiresIn());
        assertEquals("new-refresh-token", result.getRefreshToken());
    }
}
