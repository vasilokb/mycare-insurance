package utils;

import lombok.Data;
import java.util.List;

@Data
public class DependentPerson {
    private String dependentPersonId;
    private String firstName;
    private String lastName;
    private String middleName;
    private String gender;
    private String birthDate;
    private String addressReg;
    private String email;
    private String phone;
    private String identityDocumentType;
    private String identityDocumentSeries;
    private int identityDocumentNumber;
    private String identityDocumentIssueDate;
    private String identityDocumentIssuedBy;
    private List<Document> confirmationDocuments;
}
