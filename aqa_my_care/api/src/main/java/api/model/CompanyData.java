package api.model;

import lombok.Getter;
import java.util.Date;

@Getter
class CompanyData {

    private class Address {
        private String type;
        private String country;
        private String region;
        private String district;
        private String city;
        private String street;
        private String houseNumber;
        private String buildNumber;
        private String apartNumber;
        private String office;
    }

    private class Authority {
        private String type;
        private String startDate;
        private String expirationDate;
        private String number;
    }

    private class PersonForContact {
        private String firstName;
        private String lastName;
        private String middleName;
        private String position;
        private String series;
        private String number;
        private String issuedBy;
        private String issueDate;
        private String validUntil;
        private String birthday;
        private Date registrationDate;
        private boolean signingAllowed;
        private boolean blocked;
    }

    private class Phone {
        private String type;
        private String phone;
    }

    private class Root {
        private String companyId;
        private String fullName;
        private String shortName;
        private String inn;
        private String ogrn;
        private String kpp;
        private String bank;
        private String paymentAccount;
        private String email;
        private Date registrationDate;
        private PersonForContact personForContact;
        private Authority authority;
        private Address address;
        private Phone phone;
        private boolean isFeedbackAllowed;
    }
}
