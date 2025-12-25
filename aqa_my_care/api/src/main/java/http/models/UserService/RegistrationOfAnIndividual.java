package http.models.UserService;

import lombok.Getter;
import lombok.Setter;

@Getter
@Setter

public class RegistrationOfAnIndividual {

    private String email;
    private String password;
    private String firstName;
    private String lastName;
    private String middleName;
    private String phone;
    private String birthDate;
    private String gender;
    private String message;
    private Integer status;
}
