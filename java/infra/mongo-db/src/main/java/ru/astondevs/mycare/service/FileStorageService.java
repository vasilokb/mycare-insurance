package ru.astondevs.mycare.service;

import java.io.IOException;
import java.util.List;
import org.springframework.web.multipart.MultipartFile;
import ru.astondevs.mycare.dto.DownloadFileDto;

/**
 * Интерфейс для работы с файлами
 *
 * @author Artyom Karpuk
 */
public interface FileStorageService {

    /**
     * Извлекает файл из MongoDB по его идентификатору
     *
     * @param fileId уникальный идентификатор файла
     * @return {@link DownloadFileDto} объект хранящий данные
     */
    DownloadFileDto downloadFileById(String fileId) throws IOException;

    /**
     * Загружает список файлов в MongoDB и возвращает его уникальный идентификатор
     *
     * @param fileList файлы, который нужно загрузить
     * @return список ID загруженных файла в виде строки
     * @throws IOException если возникла ошибка при чтении файла
     */
    List<String> storeFileList(List<MultipartFile> fileList) throws IOException;

    /**
     * Извлекает список файлов из MongoDB по его идентификатору
     *
     * @param fileIdList список уникальных идентификаторов файла
     * @return {@link DownloadFileDto} объекты хранящий данные
     */
    DownloadFileDto downloadFileListByIdList(List<String> fileIdList) throws IOException;

    /**
     * Удаляет список файлов по списку id
     *
     * @param fileIdList список id на удаление
     */
    void deleteFileListByIdList(List<String> fileIdList);


    /**
     * Извлекает файл из MongoDB по индефикатору пользователя
     *
     * @param userId уникальный идентификатор файла
     * @return {@link DownloadFileDto} объект хранящий данные
     */
    List<String> getJsonFilesByUserId(String userId) throws IOException;
}
