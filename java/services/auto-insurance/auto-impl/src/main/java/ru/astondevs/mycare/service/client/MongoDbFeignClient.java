package ru.astondevs.mycare.service.client;

import java.util.List;
import org.springframework.cloud.openfeign.FeignClient;
import org.springframework.http.MediaType;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RequestPart;
import org.springframework.web.multipart.MultipartFile;

/**
 * Интерфейс для подключения к сервису mongo-db
 */
@FeignClient(name = "mongo-db")
public interface MongoDbFeignClient {

    String DOCUMENT_SERVICE_PATH = "api/v1/document-service/documents";

    /**
     * Загружает список файлов в MongoDb
     *
     * @param fileList список файлов, который нужно загрузить
     * @return {@link ResponseEntity} с информацией об успешной загрузке или ошибке
     */
    @PostMapping(value = DOCUMENT_SERVICE_PATH, consumes = MediaType.MULTIPART_FORM_DATA_VALUE)
    List<String> uploadFileList(
        @RequestPart("files") List<MultipartFile> fileList);

    /**
     * Удаляет список файлов из MongoDb по списку идентификаторов
     *
     * @param fileIdList список уникальных идентификаторов файлов
     */
    @DeleteMapping(DOCUMENT_SERVICE_PATH)
    void deleteFileList(@RequestParam List<String> fileIdList);

    /**
     * Скачивает файл из MongoDb по его идентификатору
     *
     * @param fileId уникальный идентификатор файла
     * @return {@link ResponseEntity} с содержимым файла
     */
    @GetMapping(DOCUMENT_SERVICE_PATH + "/{fileId}")
    ResponseEntity<byte[]> downloadFile(@PathVariable String fileId) ;
}
