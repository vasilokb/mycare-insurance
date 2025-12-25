package constants.models;


import java.util.UUID;

//Актуализировать
public class User {
    private final String id;
    private final String phone;
    private final String password;
    private final String username;
    private final String email;
    private final String firstName;
    private final String middleName;
    private final String lastName;
    private final String birthday;
    private final Boolean email_notification;
    private final Boolean push_notification;

    private User(Create builder) {
        id = builder.id;
        phone = builder.phone;
        password = builder.password;
        username = builder.username;
        email = builder.email;
        firstName = builder.firstName;
        middleName = builder.middleName;
        lastName = builder.lastName;
        birthday = builder.birthday;
        email_notification = builder.email_notification;
        push_notification = builder.push_notification;
    }

    public String getId() {
        return id;
    }

    public String getPhone() {
        return phone;
    }

    public String getPassword() {
        return password;
    }

    public String getUsername() {
        return username;
    }

    public String getEmail() {
        return email;
    }

    public String getFirstName() {
        return firstName;
    }

    public String getMiddleName() {
        return middleName;
    }

    public String getLastName() {
        return lastName;
    }

    public String getBirthday() {
        return birthday;
    }

    public Boolean getEmail_notification() {
        return email_notification;
    }

    public Boolean getPush_notification() {
        return push_notification;
    }

    public static class Create {
        //Faker faker = new Faker(new Locale("ru_RU"));
        private String id = UUID.randomUUID().toString();/*new DataGenerator().generatePhoneNumber();*/
        private String phone = "+79998877999";/*new DataGenerator().generatePhoneNumber();*/
        private String password = "QWerty1234!*";/*new DataGenerator().generatePassword(0);*/
        private String username = "exist_user";/*new DataGenerator().generateUsername(0);*/
        private String email = "uniq_email@gmail.com";/*new DataGenerator().generateEmail();*/
        private String firstName = "Григорий"; /*StringUtils.capitalize(faker.name().firstName());*/
        private String middleName = null;
        private String lastName = "Иванович";/*StringUtils.capitalize(faker.name().lastName());*/
        private String birthday = "18.08.1992";
        private Boolean email_notification = true;
        private Boolean push_notification = false;

        public Create setId(String id) {
            this.id = id;
            return this;
        }
        public Create setPhone(String phone) {
            this.phone = phone;
            return this;
        }
        public Create setPassword(String password) {
            this.password = password;
            return this;
        }
        public Create setUsername(String username) {
            this.username = username;
            return this;
        }
        public Create setEmail(String email) {
            this.email = email;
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
        public Create setEmail_notification(Boolean email_notification) {
            this.email_notification = email_notification;
            return this;
        }
        public Create setPush_notification(Boolean push_notification) {
            this.push_notification = push_notification;
            return this;
        }

        public User build() {
            return new User(this);
        }
    }

    @Override
    public String toString() {
        return "Phone=" + phone
                + ", Password=" + password
                + ", Username=" + username
                + ", Email=" + email
                + ", FirstName=" + firstName
                + ", MiddleName=" + middleName
                + ", LastName=" + lastName
                + ", Birthday=" + birthday
                + ", Email notification=" + email_notification
                + ", Push notification=" + push_notification;
    }
}