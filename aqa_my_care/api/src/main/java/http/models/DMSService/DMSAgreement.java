package http.models.DMSService;

import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
public class DMSAgreement {
    private String dmsAgreementId;
    private String dmsAgreementNumber;
    private String message;
    private Integer status;
}
