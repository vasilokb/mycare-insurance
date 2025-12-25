package ru.astondevs.mycare.constant.clients.keycloak;

public class KeycloakConstant {

    public static final String KEYCLOAK_YAML_NAME = "keycloak";

    public static final String HEADER_CONTENT_TYPE = "Content-type";
    public static final String HEADER_ACCEPT = "Accept";

    public static final String BODY_GRANT_TYPE = "grant_type";
    public static final String BODY_CLIENT_ID = "client_id";
    public static final String BODY_CLIENT_SECRET = "client_secret";
    public static final String BODY_REDIRECT_URI = "redirect_uri";
    public static final String BODY_CODE = "code";

    public static final String URL_GET_TOKEN = "/realms/app/protocol/openid-connect/token";
}
