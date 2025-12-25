package ru.astondevs.mycare.service;


import ru.astondevs.mycare.dto.response.GetInfoDocumentByNameResponseDto;
import ru.astondevs.mycare.model.entity.InfoDocument;


/**
 * Сервис для работы с {@linkplain InfoDocument}
 *
 * @author Ruslan Radevich
 */

public interface InfoDocumentService {

    /**
     * Метод для получения документа по его имени.
     *
     * @param name имя документа
     * @return {@link GetInfoDocumentByNameResponseDto}, Url документа
     */
    GetInfoDocumentByNameResponseDto findInfoDocumentByName(String name);

}
