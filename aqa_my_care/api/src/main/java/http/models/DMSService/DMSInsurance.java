package http.models.DMSService;

import com.fasterxml.jackson.annotation.JsonProperty;
import enums.InsuranceStatus;
import enums.PaymentFrequency;
import lombok.Getter;
import lombok.Setter;
import lombok.experimental.Accessors;

import java.time.LocalDate;
import java.time.LocalDateTime;

@Getter
@Setter
public class DMSInsurance {
    //todo
    private String dmsInsuranceId;
    private InsuranceStatus insuranceStatus;
    private double sumInsured;
    private String creationDate;
    private String startDate;
    private String endDate;
    @JsonProperty("isDeleted")
    private boolean isDeleted;
    private PaymentFrequency paymentFrequency;
    private double cost;
    private double paymentSum;
    private String rejectionReport;
    private DmsProgram dmsProgram;
private DMSDependentPerson dependentPersonId;

}
