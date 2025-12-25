package ru.astondevs.mycare.util;

import lombok.experimental.UtilityClass;

/**
 * Описание сообщений об ошибках для исключений.
 * <p>
 * Определяет текстовые сообщения для различных исключительных ситуаций.
 *
 * @author Evgeniy Rusakov
 */
@UtilityClass
public class ExceptionMessage {
    public static final String EXCEPTION_MESSAGE_PATTERN = "{0}: {1}";

    public static final String OFFICE_NOT_FOUND_BY_ID = "Офис не найден";
    public static final String OFFICES_NOT_FOUND = "Офисы не найдены";
    public static final String MODERATOR_NOT_FOUND = "Модератор не найден";
    public static final String DOCUMENT_NOT_FOUND = "Документ не найден";
    public static final String OFFICE_PHOTO_NOT_FOUND = "Данный офис не имеет загруженных фото";
    public static final String CONTACT_NOT_FOUND = "Контакт не найден";
    public static final String FEEDBACKS_NOT_FOUND = "Отзывы не найдены";
    public static final String FAQS_NOT_FOUND = "Faq не найдены";
    public static final String NEWS_NOT_FOUND = "Новость не найдена";
    public static final String VACANCIES_NOT_FOUND = "Вакансии не найдены";
    public static final String VACANCY_NOT_FOUND = "Вакансия не найдена";
    public static final String VACANCIES_UNDELETED
        = "Некорректный запрос. Запрос содержит некорректные данные. Проверьте список вакансий на удаление и попробуйте снова.";
}
