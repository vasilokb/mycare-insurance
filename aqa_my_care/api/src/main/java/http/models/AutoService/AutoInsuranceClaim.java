package http.models.AutoService;

import lombok.Getter;
import lombok.Setter;

import java.util.ArrayList;

@Getter
@Setter
public class AutoInsuranceClaim {

    private Double claimAmount;
    private String autoAgreementNumber;
    private String dataOfAccident;
    private String dataOfClaim;
    private String claimStatus;
    private String reasonForRejection;
    private String descriptionOfDamage;
    private ArrayList<AutoClaimDocument> documents;
    private String message;
    private Integer status;
}