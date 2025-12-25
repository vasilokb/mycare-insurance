package autoService8;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

public class AuSrPositiveTest_8 {
    @Test
    @DisplayName("Получение списка заявок на страхование авто")
    public void tipaTest(){
        CreateOperations_8 createOperations8 = new CreateOperations_8();
        createOperations8.gettingList("e02ac31a-041e-4047-85ca-22c468a723fc");
    }
}
