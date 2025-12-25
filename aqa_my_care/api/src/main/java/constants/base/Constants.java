package constants.base;

import lombok.Getter;

public class Constants {
    @Getter
    public enum BaseConstants {
        BASE_URI_TEST("http://172.17.1.83/"),
        BASE_URI_DEV("http://172.17.1.36"),
        BASE_URI_PROD("http://172.17.1.61"),
        BASE_URI_INFO("http://172.17.1.36"),
        BASE_URI_PROPERTY("http://172.17.1.36");


        private final String value;

        BaseConstants(String value) {
            this.value = value;
        }
    }

    @Getter
    public enum UserServiceConstants {
        USER_REGISTRATION_DEV("http://172.17.1.36:7003/api/v1/user-service/individuals"),
        USER_INFORMATION_DEV("http://172.17.1.36:7003/api/v1/user-service/"),
        USER_INFORMATION_TEST("http://172.17.1.83:7003/api/v1/user-service/"),
        USER_REGISTRATION_TEST("http://172.17.1.83:7003/api/v1/user-service/individuals"),
        USER_INDIVIDUALS("/api/v1/user-service/individuals"),
        USER_COMPANY("/api/v1/user-service/phones"),
        USER_REGISTRATION_INDIVIDUAL("http://172.17.1.36:7011/api/v1/user-service/registration/individual"),
        USER_SERVICE_USERS("http://172.17.1.36:7011/api/v1/user-service/users/"),
        AUTHORITY("api/v1/user-service/authoritys/"),
        PASSPORT_UPDATES("/api/v1/user-service/individuals-passport-updates"),
        PASSPORT("/api/v1/user-service/passport"),
        USER_CLIENT_CHANGE_OF_COMPANY_ADDRESS_DETAILS("http://172.17.1.36:7011/api/v1/companies/");


        private final String value;

        UserServiceConstants(String value) {
            this.value = value;
        }
    }

    @Getter
    public enum DMSServiceConstants {
        DMS_AGREEMENT_DEV("http://172.17.1.36:7004/api/v1/dms-service/agreement/"),
        DMS_SERVICE_RECEIVING_A_LIST_OF_APPLICATIONS_FOR_PAYMENTS("http://172.17.1.36:7004/api/v1/dms-service/claims"),
        DMS_INSURANCE_DEV("http://172.17.1.36:7004/api/v1/dms-service/insurance"),
        DMS_POLICY("http://172.17.1.36:7004/api/v1/dms-service/243e6d6e-9689-4ab5-a8d9-0e3d8440bd08/renew");

        private final String value;

        DMSServiceConstants(String value) {
            this.value = value;
        }
    }

    @Getter
    public enum PortsConstants {
        PORT_USER_DATA(":7003"),
        PORT_USER_DATA_NEW(":7011"),
        PORT_TRAVEL_SERVICE(":7006"),
        PORT_AUTO_SERVICE(":7007"),
        PORT_INFO_SERVICE(":7012"),
        PORT_PROPERTY_SERVICE(":7005");

        private final String value;

        PortsConstants(String value) {
            this.value = value;
        }
    }

    @Getter
    public enum TravelServiceConstants {
        TRAVEL_AGREEMENT_DEV("http://172.17.1.36:7006/api/v1/travel-service/travel-agreement/");

        private final String value;

        TravelServiceConstants(String value) {
            this.value = value;
        }
    }

    @Getter
    public enum AviationInsuranceConstants {
        AVIATION_INSURANCE_DEV("http://172.17.1.36:7006/api/v1/travel-service/aviation-insurance");

        private final String value;

        AviationInsuranceConstants(String value) {
            this.value = value;
        }
    }

    @Getter
    public enum InfoService{
        INFO_SERVICE_OFFICES("/api/v1/info-service-new/offices/by-city"),
        INFO_SERVICE_NEWS("/api/v1/info-service-new/news/"),
        INFO_SERVICE_FAQS("/api/v1/info-service-new/faqs?");

        private final String value;

        InfoService(String value){this.value = value;}

    }

    @Getter
    public enum DevDataBaseConstants {
        DEV_DB("jdbc:postgresql://172.17.1.36:5432/mycrdb");

        private final String value;

        DevDataBaseConstants(String value) {
            this.value = value;
        }
    }

    @Getter
    public enum PropertyServiceConstants{
        PROPERTY_SERVICE_POLICIES("/api/v1/property-service/agreement");

        private final String value;
        PropertyServiceConstants(String value) {this.value = value;}
    }
}