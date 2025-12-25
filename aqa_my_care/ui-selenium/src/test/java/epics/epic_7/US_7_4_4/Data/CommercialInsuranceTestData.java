package epics.epic_7.US_7_4_4.Data;

import lombok.Getter;
import lombok.Setter;
import lombok.ToString;
import java.math.BigDecimal;

@Getter
@Setter
@ToString
public class CommercialInsuranceTestData {

    private String location;
    private String commercialPropertyType;
    private String buildingSquare;
    private boolean floodingRisk;
    private boolean fireRisk;
    private boolean movableProperty;
    private String movablePropertySum;
    private String paymentFrequency;
    private BigDecimal expectedSum;

}