package api.model;

import lombok.Getter;
import lombok.Setter;
import java.util.ArrayList;
import java.util.UUID;

@Getter
@Setter
public class Individual {

    public String individualId;
    public String firstName;
    public String lastName;
    public String middleName;
    public String birthday;
    public String gender;
    public String email;
    public String series;
    public String number;
    public String issuedBy;
    public String issueDate;
    public String validUntil;
    public String registrationDate;
    public ArrayList<String> individualArchives;
    public String isFeedbackAllowed;

    private Individual(Create builder) {
        individualId = builder.individualId;
        firstName = builder.firstName;
        middleName = builder.middleName;
        lastName = builder.lastName;
        birthday = builder.birthday;
        email = builder.email;
        gender = builder.gender;
        series = builder.series;
        number = builder.number;
        issuedBy = builder.issuedBy;
        issueDate = builder.issueDate;
        validUntil = builder.validUntil;
        registrationDate = builder.registrationDate;
        individualArchives = builder.individualArchives;
        isFeedbackAllowed = builder.isFeedbackAllowed;
    }



    public static class Create {
        private String individualId = UUID.randomUUID().toString();/*new DataGenerator().generatePhoneNumber();*/
        private String firstName = "Григорий"; /*StringUtils.capitalize(faker.name().firstName());*/
        private String middleName = null;
        private String lastName = "Иванович";/*StringUtils.capitalize(faker.name().lastName());*/
        private String birthday = null;
        private String gender = "+male";/*new DataGenerator().generatePhoneNumber();*/
        private String series = "QWerty1234!*";/*new DataGenerator().generatePassword(0);*/
        private String number = "+79998877999";/*new DataGenerator().generateUsername(0);*/
        private String email = "uniq_email@gmail.com";/*new DataGenerator().generateEmail();*/
        private String issuedBy = "9998877999";/*new DataGenerator().generatePhoneNumber();*/
        private String issueDate = null;/*new DataGenerator().generatePassword(0);*/
        private String validUntil = null;/*new DataGenerator().generateUsername(0);*/
        private String registrationDate = null;/*new DataGenerator().generateEmail();*/
        private ArrayList<String> individualArchives = null;
        private String isFeedbackAllowed = "false";

        public Create setIndividualId(String individualId) {
            this.individualId = individualId;
            return this;
        }

        public Create setFirstName(String firstName) {
            this.firstName = firstName;
            return this;
        }

        public Create setMiddleName(String middleName) {
            this.middleName = middleName;
            return this;
        }

        public Create setLastName(String lastName) {
            this.lastName = lastName;
            return this;
        }

        public Create setBirthday(String birthday) {
            this.birthday = birthday;
            return this;
        }

        public Create setGender(String gender) {
            this.gender = gender;
            return this;
        }

        public Create setSeries(String series) {
            this.series = series;
            return this;
        }

        public Create setNumber(String number) {
            this.number = number;
            return this;
        }

        public Create setEmail(String email) {
            this.email = email;
            return this;
        }

        public Create setIssuedBy(String issuedBy) {
            this.issuedBy = issuedBy;
            return this;
        }

        public Create setIssueDate(String issueDate) {
            this.issueDate = issueDate;
            return this;
        }

        public Create setValidUntil(String validUntil) {
            this.validUntil = validUntil;
            return this;
        }

        public Create setRegistrationDate(String registrationDate) {
            this.registrationDate = registrationDate;
            return this;
        }

        public Create setIndividualArchives(ArrayList<String> individualArchives) {
            this.individualArchives = individualArchives;
            return this;
        }

        public Individual build() {
            return new Individual(this);
        }
    }

    @Override
    public String toString() {
        return "Individual id=" + individualId
                + ", Post date=" + registrationDate
                + ", Email=" + email
                + ", FirstName=" + firstName
                + ", MiddleName=" + middleName
                + ", LastName=" + lastName
                + ", Birthday=" + birthday
                + ", Gender=" + gender
                + ", Number=" + number
                + ", Series=" + series
                + ", Issued by=" + issuedBy
                + ", Issue date=" + issueDate
                + ", Valid until=" + validUntil
                + ", Post date=" + registrationDate
                + ", Individual archives=" + individualArchives
                + ", Is feed back allowed=" + isFeedbackAllowed;
    }
}