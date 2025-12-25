package travel_service.TrSr_8;

import db.DataBaseConnection;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import java.sql.Connection;
import java.sql.SQLException;
import java.util.HashMap;
import java.util.Map;

public class TestClassTrSr8 {

    @Test
    @DisplayName("Заявка по страховому случаю сотрудником (путешествия) одобрена")
    public void testNumberOne(){
        PositiveTrSr8Test positiveTrSr8Test = new PositiveTrSr8Test();
        String travelClaimId = positiveTrSr8Test.createStatment(); // тут создаём запись, получаем айдишник

        Map<String, String> bodyPatch = new HashMap<>(); // тело patch
        bodyPatch.put("claimStatus", "APPROVED");
        bodyPatch.put("reasonForRejection", " ");
        positiveTrSr8Test.updateClaimStatus(travelClaimId, bodyPatch);//отправляем запрос patch

        positiveTrSr8Test.deleteClaimStatus(travelClaimId); // удаляем запись
    }
}
