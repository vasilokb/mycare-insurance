package constants.models;


import java.lang.reflect.Array;
import java.util.List;
import java.util.UUID;
import com.google.gson.annotations.SerializedName;
import lombok.Getter;

@Getter
public class GsonUser {
    @SerializedName("individualId")
    private final String individualId;
    @SerializedName("firstName")
    private final String firstName;
    @SerializedName("middleName")
    private final String middleName;
    @SerializedName("lastName")
    private final String lastName;
    @SerializedName("birthday")
    private final String birthday;
    @SerializedName("gender")
    private final String gender;
    @SerializedName("email")
    private final String email;
    @SerializedName("series")
    private final String series;
    @SerializedName("number")
    private final String number;
    @SerializedName("issuedBy")
    private final String issuedBy;
    @SerializedName("issueDate")
    private final String issueDate;
    @SerializedName("validUntil")
    private final String validUntil;
    @SerializedName("registrationDate")
    private final String registrationDate;
    @SerializedName("individualArchives")
    private final List<String> individualArchives;
    @SerializedName("isFeedbackAllowed")
    private final Boolean isFeedbackAllowed;


    private GsonUser(Create builder) {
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
        //Faker faker = new Faker(new Locale("ru_RU"));
        private String individualId = UUID.randomUUID().toString();/*new DataGenerator().generatePhoneNumber();*/
        private String firstName = "Григорий"; /*StringUtils.capitalize(faker.name().firstName());*/
        private String middleName = null;
        private String lastName = "Иванович";/*StringUtils.capitalize(faker.name().lastName());*/
        private String birthday = "Григорий"; /*StringUtils.capitalize(faker.name().firstName());*/
        private String email = "uniq_email@gmail.com";/*new DataGenerator().generateEmail();*/
        private String gender = "MALE";
        private String series = "2880877999";/*StringUtils.capitalize(faker.name().lastName());*/
        private String number = "+79998877999";/*new DataGenerator().generatePhoneNumber();*/
        private String issuedBy = null;
        private String issueDate = null;/*StringUtils.capitalize(faker.name().lastName());*/
        private String validUntil = null;
        private String registrationDate = null;/*StringUtils.capitalize(faker.name().lastName());*/
        private List<String> individualArchives = null;
        private Boolean isFeedbackAllowed = true;/*StringUtils.capitalize(faker.name().lastName());*/

        public Create setId(String individualId) {
            this.individualId = individualId;
            return this;
        }


        @Override
        public String toString() {
            return "Number=" + number
                    + ", Email=" + email
                    + ", FirstName=" + firstName
                    + ", MiddleName=" + middleName
                    + ", LastName=" + lastName
                    + ", Birthday=" + birthday
                    + ", Gender" + gender
                    + ", Series=" + series;
        }
    }
}