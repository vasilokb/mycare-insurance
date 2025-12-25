package risksService.RkSr6_6;

import db.DataBaseConnection;
import db.DataFromSQL;

import java.sql.Connection;

public class deleteClass {
    public static void deleteClaimStatus(String claimId) {
        Connection connection = DataBaseConnection.getInstance().getConnection();

        String delTravelClaimDocumentID = "DELETE FROM risk_service.claim_document WHERE claim_id = '" + claimId + "'";
        String delTravelClaimDocumentIDRes = DataFromSQL.getDataAsString(delTravelClaimDocumentID);

        String delTravelClaimID = "DELETE FROM risk_service.risk_insurance_claim WHERE claim_id = '" + claimId + "'";
        String delTravelClaimIDRes = DataFromSQL.getDataAsString(delTravelClaimID);
    }
}
