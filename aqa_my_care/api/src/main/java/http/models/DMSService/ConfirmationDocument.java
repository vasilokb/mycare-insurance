package http.models.DMSService;

import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
public class ConfirmationDocument {
    private String documentFileId;
    private String documentFileName;
    private String documentFileType;
    private String documentFileUrl;
}
