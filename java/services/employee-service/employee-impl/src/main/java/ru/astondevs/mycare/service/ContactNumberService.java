package ru.astondevs.mycare.service;

import java.util.UUID;
import ru.astondevs.mycare.model.entity.ContactNumber;

/**
 * Сервис для управления контактными номерами сотрудников.
 */
public interface ContactNumberService {

    /**
     * Проверяет, существует ли указанный номер телефона в системе.
     *
     * @param phone номер телефона для проверки
     * @return {@code true}, если номер телефона существует, {@code false} в противном случае
     */
    boolean isPhoneExists(String phone);

    /**
     * Создает новый контактный номер для указанного сотрудника.
     *
     * @param phone номер телефона для создания
     * @param employeeId UUID сотрудника, к которому будет привязан номер
     * @return созданный объект {@link ContactNumber}
     */
    ContactNumber createContactNumber(String phone, UUID employeeId);
}
