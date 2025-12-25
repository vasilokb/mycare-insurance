package autoService7.AuSr7_1;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import java.util.HashMap;
import java.util.Map;

public class AuSrPositiveTest7_1 {
    @Test
    @DisplayName("Рассмотрение сотрудником СК заявки на выплату страхового возмещения в случае Одобрения")
    public void testSuccessfulRenewalAPPROVED() {
        CreateOperations_7_1 createOperations71 = new CreateOperations_7_1();
        String claimId = createOperations71.createNewClaim(); // тут создаём запись, получаем айдишник

        Map<String, String> bodyPatch  = new HashMap<>(); // тело patch
        bodyPatch.put("claimStatus", "APPROVED");
        bodyPatch.put("reasonForRejection", " ");
        createOperations71.updateClaimStatus(claimId, bodyPatch);//отправляем запрос patch

        createOperations71.deleteClaimStatus(claimId); // удаляем запись
    }
}
