package http.models.AutoService;

import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
public class AutoClaimDocument {

    private String documentType;
    private String documentName;
    private String uploadDate;
    private String documentId;
}