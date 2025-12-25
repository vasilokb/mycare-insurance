package http.models.PropService;

import enums.InsuranceStatus;
import enums.PaymentFrequency;
import lombok.Getter;

@Getter
public class PropertyInsuranceByIndividualId {
    String propertyInsuranceId;
    String addressId;
    InsuranceStatus insuranceStatus;
    String individualId;
    String parentInsuranceId;
    double sumInsured;
    boolean risksTheft;
    boolean risksFire;
    boolean risksFlooding;
    boolean risksDisasters;
    String creationDate;
    String startDate;
    String endDate;
    PaymentFrequency paymentFrequency;
    double cost;
    double paymentSum;
    String rejectionReport;
}
