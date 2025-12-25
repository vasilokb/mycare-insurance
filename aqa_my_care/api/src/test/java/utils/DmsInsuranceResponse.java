package utils;

import lombok.Data;
import java.util.List;

@Data
public class DmsInsuranceResponse {
    private String dmsInsuranceId;
    private String insuranceStatus;
    private Integer sumInsured;
    private String creationDate;
    private String startDate;
    private String endDate;
    private Boolean isDeleted;
    private String paymentFrequency;
    private int cost;
    private int paymentSum;
    private String rejectionReport;
    private DmsProgram dmsProgram;
    private DependentPerson dependentPersonId;
}
