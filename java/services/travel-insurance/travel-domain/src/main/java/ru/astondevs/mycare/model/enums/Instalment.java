package ru.astondevs.mycare.model.enums;

import java.util.Arrays;
import lombok.AllArgsConstructor;
import lombok.Getter;

/**
 * Представляет виды рассрочки за страхование
 * @author Nazar Darvesh
 */
@Getter
@AllArgsConstructor
public enum Instalment {

    ONE("1 платёж"),
    THREE("3 платежа в течение 3х месяцев"),
    SIX("6 платежей в течение 6 месяцев");

    private final String description;

    /**
     * Получает экземпляр перечисления Instalment по его описанию.
     *
     * @param description описание рассрочки, по которому нужно найти соответствующее значение
     * @return экземпляр Instalment, соответствующий указанному описанию
     * @throws IllegalArgumentException если рассрочка с указанным описанием не найдена в перечислении Instalment
     */
    public static Instalment getInstalmentByDescription(String description) {
        return Arrays.stream(Instalment.values())
            .filter(instalment -> instalment.getDescription().equalsIgnoreCase(description))
            .findFirst()
            .orElseThrow(() -> new IllegalArgumentException(
                "Рассрочка " + description + " не найдена в перечислении Instalment."));
    }
}
