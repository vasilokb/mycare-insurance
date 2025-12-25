package http.models.TravelService;

import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
public class AviationInsurance {

    private String travelInsuranceId;
    private String operatorName;
    private String registrationNumber;
    private String message;
    private Integer status;
    private Integer sumInsurance;
}