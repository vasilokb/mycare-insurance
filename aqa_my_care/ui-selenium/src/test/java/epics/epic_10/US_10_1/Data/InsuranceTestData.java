package epics.epic_10.US_10_1.Data;
import lombok.Getter;
import lombok.Setter;
import lombok.ToString;
import java.math.BigDecimal;

@Getter
@Setter
@ToString
public class InsuranceTestData {

    private String productionDate;
    private String registrationLocation;
    private String insuranceType;
    private String insuranceProgram;
    private String paymentFrequency;
    private BigDecimal expectedSum;

    public void setExpectedSum(String sum) {
        String sanitizedSum = sum.replaceAll("[^0-9\\.\\,]", "").replace(",", ".");
        this.expectedSum = BigDecimal.valueOf(Double.parseDouble(sanitizedSum));
    }
}