package ru.astondevs.mycare.util.constants;

import lombok.AllArgsConstructor;
import lombok.Getter;

/***
 * Енам содержащий сообщения об ошибках
 *
 * @author Artsiom Karpuk
 */
@Getter
@AllArgsConstructor
public enum ExceptionMessage {

    CLAIM_NOT_FOUND("Заявления на выплату %s не найдено"),
    INSURANCE_NOT_FOUND_BY_INDIVIDUAL_ID("Заявления на страхование по id пользователя %s не найдено"),
    AGREEMENT_NOT_FOUND("Договор %s не найден"),
    CLAIMS_NOT_FOUND_BY_INDIVIDUAL_ID("Заявлений на получение выплаты по id пользователя %s не найдено"),
    TRAVEL_CLAIM_IS_EMPTY("Отсутствует документ"),
    SERIALIZATION_FAILED("Ошибка сериализации"),
    AGREEMENT_NOT_FOUND_BY_INDIVIDUAL_ID("Полисов страхования по id пользователя %s не найдено"),
    OUTBOX_EVENT_SAVE_ERROR("Ошибка сохранения события в Outbox для заявления %s");

    private final String description;
}
