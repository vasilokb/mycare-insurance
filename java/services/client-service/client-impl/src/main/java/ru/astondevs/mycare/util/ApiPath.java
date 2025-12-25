package ru.astondevs.mycare.util;

public interface ApiPath {

    String API_V1 = "/api/v1";
    String CLIENT_SERVICE_BASE = API_V1 + "/client-service";
    String EMPLOYEE_SERVICE_BASE = API_V1 + "/employee-service";

    String KEYCLOAK_ID = "/by-keycloak/{keycloakId}";

    String CLIENTS = "/clients";
    String CLIENTS_USER_ID = "/clients/{clientId}";
    String PASSPORT_UPDATES = "/individuals-passport-updates";

    String INSURANCE_SPECIALIST_CC = "/insurance_specialist_cc";
    String AVAILABLE = "/available";
    String AVAILABLE_COMPANIES_CC = AVAILABLE + INSURANCE_SPECIALIST_CC;
    String ATTACH_COMPANIES = INSURANCE_SPECIALIST_CC + "/attach-companies";
    String DETACH_COMPANIES = INSURANCE_SPECIALIST_CC + "/detach-companies";

    String VIEW_DETAILED_INFORMATION = "/companies/{companyId}";

    String REPRESENTATIVE_PATH = CLIENT_SERVICE_BASE + "/representatives";
    String ATTACH_INDIVIDUALS = "/representatives/attach-client";

    String CLIENTS_EMPLOYEES = "/clients_employees";
    String INSURANCE_SPECIALIST_IC = "/insurance_specialist_ic";
    String DETACH_INDIVIDUALS = CLIENTS_EMPLOYEES + INSURANCE_SPECIALIST_IC + "/detach-clients";
    String ASSIGNED_INDIVIDUALS = CLIENTS_EMPLOYEES + INSURANCE_SPECIALIST_IC;
    String ATTACHED_CLIENTS = "/attached-clients/{clientId}";
}
