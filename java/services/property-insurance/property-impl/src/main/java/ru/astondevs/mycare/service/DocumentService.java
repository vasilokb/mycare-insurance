package ru.astondevs.mycare.service;

import java.util.UUID;
import ru.astondevs.mycare.dto.response.DocumentResponse;
import ru.astondevs.mycare.model.entity.ClaimDocument;

/**
 * Сервис для работы с {@linkplain ClaimDocument}
 *
 * @author Pavel Zhykhar
 */
public interface DocumentService {

    /**
     * Получает документ по его уникальному идентификатору.
     *
     * @param id уникальный идентификатор документа
     * @return {@link DocumentResponse} объект с данными документа
     */
    DocumentResponse getDocumentById(UUID id);
}
