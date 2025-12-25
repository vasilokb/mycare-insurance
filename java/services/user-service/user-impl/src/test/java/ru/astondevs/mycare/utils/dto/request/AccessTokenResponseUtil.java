package ru.astondevs.mycare.utils.dto.request;

import lombok.experimental.UtilityClass;
import org.keycloak.representations.AccessTokenResponse;
import ru.astondevs.mycare.utils.ConstUtil;

@UtilityClass
public class AccessTokenResponseUtil {
    public AccessTokenResponse getAccessTokenResponse() {
        AccessTokenResponse accessTokenResponse = new AccessTokenResponse();
        accessTokenResponse.setExpiresIn(3600);
        accessTokenResponse.setTokenType("Bearer");
        accessTokenResponse.setToken(ConstUtil.JWT_TOKEN);
        return accessTokenResponse;
    }
}
