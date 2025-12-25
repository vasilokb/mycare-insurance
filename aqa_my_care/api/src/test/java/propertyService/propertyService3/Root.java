package propertyService.propertyService3;

import java.util.ArrayList;

public class Root {
    public String propertyInsuranceId;
    public int claimAmount;
    public String descriptionOfDamage;
    public String dateOfIncident;
    public ArrayList<Document> documents;

    public Root(String propertyInsuranceId, int claimAmount, String descriptionOfDamage, String dateOfIncident, ArrayList<Document> documents) {
        this.propertyInsuranceId = propertyInsuranceId;
        this.claimAmount = claimAmount;
        this.descriptionOfDamage = descriptionOfDamage;
        this.dateOfIncident = dateOfIncident;
        this.documents = documents;
    }
}
