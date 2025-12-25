package dms_service.DMSSr5;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@NoArgsConstructor
@AllArgsConstructor
public class NewPaymentRequest {
    private String dmsAgreementId;
    private String companyId;
    private String status;
    private String paymentMethod;
    private String attachments;
    private double claimAmountDms;
}
