package ru.astondevs.mycare.util;

import lombok.experimental.UtilityClass;

/**
 * Описание сообщений об ошибках для исключений.
 * <p>
 * Определяет текстовые сообщения для различных исключительных ситуаций.
 *
 * @author Mikhail Snikhovskii
 */
@UtilityClass
public class ExceptionMessage {

    public final String INSURANCE_NOT_FOUND_BY_ID = "Заявление на оформление полиса с идентификатором {0} не найдено.";
    public final String AGREEMENT_NOT_FOUND_BY_ID = "Страховой договор с идентификатором {0} не найден.";
    public final String CLAIM_NOT_FOUND_BY_ID = "Заявление на получение страховой выплаты с идентификатором {0} не найдено.";
    public final String DOCUMENT_NOT_FOUND_BY_ID = "Документ с идентификатором {0} не найден.";
    public final String INSURANCE_NOT_FOUND_BY_INDIVIDUAL_ID = "Заявления на страхование по id пользователя {0} не найдено";
    public final String AGREEMENT_NOT_FOUND_BY_INDIVIDUAL_ID = "Договора автострахования по id пользователя {0} не найдено";
    public final String CLAIMS_NOT_FOUND_BY_INDIVIDUAL_ID = "Заявки по id пользователя {0} не найдено";

}
