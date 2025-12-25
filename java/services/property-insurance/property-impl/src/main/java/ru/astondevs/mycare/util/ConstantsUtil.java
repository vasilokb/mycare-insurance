package ru.astondevs.mycare.util;

import lombok.experimental.UtilityClass;

@UtilityClass
public class ConstantsUtil {

    public static final String PARENT_INSURANCE_NOT_FOUND = "Идентификационный номер продленной заявки не найден";
    public static final String PROPERTY_INSURANCE_NOT_FOUND = "Список заявок не найден";
    public static final String CLAIM_NOT_FOUND = "Заявление не найдено";
    public static final String CLAIM_NOT_FOUND_FOR_AGREEMENT = "Заявка не найдена или не принадлежит данному договору";
    public static final String UNCORRECTED_INSURANCE_STATUS = "Допустимые статусы: REJECTED или APPROVED";
    public static final String UNCORRECTED_REASON = "Необходимо указать причину отказа.";
    public static final String DOCUMENT_NOT_FOUND = "Документ не найден";
    public static final String AGREEMENT_NOT_FOUND = "Договор страхования не найден";

    public static final String COMMERCIAL_PROPERTY_NOT_FOUND_WITH_ID = "Коммерческая недвижимость с id: %s не найдена";
    public static final String BUILDING_PROPERTY_NOT_FOUND_WITH_ID = "Здание с: %s не найдено";
    public static final String ADDRESS_NOT_FOUND_WITH_ID = "Адрес с id: %s не найден";
    public static final String INSURANCE_NOT_FOUND_BY_INDIVIDUAL_WHIT_ID_AND_TYPE = "Заявления на страхование пользователя по id: %s и типу недвижимости «%s» не найдено";

}
