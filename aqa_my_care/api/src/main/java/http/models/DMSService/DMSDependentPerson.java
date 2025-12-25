package http.models.DMSService;

import enums.Gender;
import lombok.Getter;
import lombok.Setter;

import java.time.LocalDate;
import java.util.List;

@Getter
@Setter
public class DMSDependentPerson {
    private String dependentPersonId;
    private String firstName;
    private String lastName;
    private String middleName;
    private Gender gender;
    private String birthDate;
    private String addressReg;
    private String email;
    private String phone;
    private String identityDocumentType;
    private String identityDocumentSeries;
    private String identityDocumentNumber;
    private String identityDocumentIssueDate;
    private String identityDocumentIssuedBy;
    private List<ConfirmationDocument> confirmationDocuments;
}
