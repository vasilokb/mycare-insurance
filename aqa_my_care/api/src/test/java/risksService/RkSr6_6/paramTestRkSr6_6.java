package risksService.RkSr6_6;

import java.util.*;
import java.util.stream.Stream;

public class paramTestRkSr6_6 {
    public static Stream<Map<String, Object>> validClaimDataProvider(){
        return Stream.of(
                createClaimData("5d090991-7616-4088-96eb-283ffa1671d1", 1500000, "Повреждение груза", "2024-06-15")
        );
    }
    private static Map<String, Object> createClaimData(String riskAgreementId, int claimAmount, String descriptionOfDamage, String dateOfIncident){
        Map<String, Object> mapJson = new HashMap<>();
        mapJson.put("riskAgreementId", riskAgreementId);
        mapJson.put("claimAmount", claimAmount);
        mapJson.put("descriptionOfDamage", descriptionOfDamage);
        mapJson.put("dateOfIncident", dateOfIncident);

        List<Map<String, String>> documentsList = new ArrayList<>();
        Map<String, String> documentMap = new HashMap<>();
        documentMap.put("documentType", "PHOTOGRAPH");
        documentMap.put("documentName", "damage_photo.jpg");
        documentMap.put("documentUrl", "https://example.com/documents/damage_photo.jpg");
        documentsList.add(documentMap);
        mapJson.put("documents", documentsList);

        return mapJson;
    }
}
