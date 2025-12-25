package autoService7.AuSr7_2;


import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import java.util.HashMap;
import java.util.Map;

public class AuSrPositiveTest7_2 {
    @Test
    @DisplayName("Рассмотрение сотрудником СК заявки на выплату страхового возмещения в случае Отказа")
    public void testSuccessfulRenewalAPPROVED(){
        CreateOperations_7_2 createOperations72 = new CreateOperations_7_2();
        String claimId = createOperations72.createNewClaim2(); // тут создаём запись, получаем айдишник

        Map<String, String> bodyPatch  = new HashMap<>(); // тело patch
        bodyPatch.put("claimStatus", "REJECTED");
        bodyPatch.put("reasonForRejection", "Предоставлены фальшивые документы");
        createOperations72.updateClaimStatus2(claimId, bodyPatch);//отправляем запрос patch

        createOperations72.deleteClaimStatus2(claimId); // удаляем запись
    }
}
