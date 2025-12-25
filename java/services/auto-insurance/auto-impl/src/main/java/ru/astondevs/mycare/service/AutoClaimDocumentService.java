package ru.astondevs.mycare.service;

import java.util.UUID;
import org.springframework.http.ResponseEntity;
import ru.astondevs.mycare.model.entity.AutoClaimDocument;

/**
 * Сервис для работы с {@linkplain AutoClaimDocument} документами, подтверждающими наступление
 * страхового случая
 *
 * @author Mikhail Snikhovskii
 */
public interface AutoClaimDocumentService {

    /**
     * Метод для получения инфоромации о документе, прикрепленном к заявке на получение страховой
     * выплаты
     *
     * @param documentId идентификатор документа
     * @return {@link ResponseEntity} с содержимым файла
     */
    ResponseEntity<byte[]> getDocumentById(UUID documentId);
}
