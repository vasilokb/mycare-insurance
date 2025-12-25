package propertyService.propertyService8;

import java.util.ArrayList;

public class Root {
    public String propertyAgreementId;
    public String claimAmount;
    public String descriptionOfDamage;
    public String dateOfIncident;
    public ArrayList<Document> documents;

    public Root(String propertyAgreementId, String claimAmount, String descriptionOfDamage, String dateOfIncident, ArrayList<Document> documents) {
        this.propertyAgreementId = propertyAgreementId;
        this.claimAmount = claimAmount;
        this.descriptionOfDamage = descriptionOfDamage;
        this.dateOfIncident = dateOfIncident;
        this.documents = documents;
    }
}
