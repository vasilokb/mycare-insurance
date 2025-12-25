package ru.astondevs.mycare.controller;

import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;
import java.io.IOException;
import java.util.Collections;
import java.util.List;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import ru.astondevs.mycare.dto.DownloadFileDto;
import ru.astondevs.mycare.service.impl.FileStorageServiceImpl;
import org.springframework.http.HttpHeaders;
import org.springframework.http.MediaType;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.multipart.MultipartFile;
import ru.astondevs.mycare.util.ContentDispositionUtil;

/**
 * Контроллер для работы с загрузкой и скачиванием файлов
 *
 * @author Alexandr Vasilev
 */
@RestController
@RequestMapping("api/v1/document-service/documents")
@RequiredArgsConstructor
@Tag(name = "FileController",
    description = "Контроллер для управления файлами")
public class FileController {

    /**
     * Сервис для работы с хранением файлов
     */
    private final FileStorageServiceImpl fileStorageServiceImpl;

    /**
     * Загружает список файлов в MongoDb
     *
     * @param fileList список файлов, который нужно загрузить
     * @return {@link ResponseEntity} с информацией об успешной загрузке или ошибке
     */
    @Operation(
        summary = "Загрузка списка документов",
        description = "Загружает список документов в MongoDb"
    )
    @PostMapping(consumes = MediaType.MULTIPART_FORM_DATA_VALUE)
    public List<String> uploadFileList(
        @RequestPart("files") List<MultipartFile> fileList)
        throws IOException {
        return fileStorageServiceImpl.storeFileList(fileList);
    }

    /**
     * Скачивает файл из MongoDb по его идентификатору
     *
     * @param fileId уникальный идентификатор файла
     * @return {@link ResponseEntity} с содержимым файла
     */
    @Operation(
        summary = "Скачивает документ по его id",
        description = "Скачивает документ по его id из MongoDb"
    )
    @GetMapping("/{fileId}")
    public ResponseEntity<byte[]> downloadFile(@PathVariable String fileId) throws IOException {
        DownloadFileDto downloadFileDto = fileStorageServiceImpl.downloadFileById(fileId);
        return ResponseEntity.ok()
            .contentType(
                MediaType.parseMediaType(downloadFileDto.getFileContentType()))
            .header(HttpHeaders.CONTENT_DISPOSITION,
                ContentDispositionUtil.encodeFileName(
                    downloadFileDto.getFileName()))
            .body(downloadFileDto.getData());
    }

    /**
     * Скачивает файл из MongoDb по идентификатору пользователя
     *
     * @param userId уникальный идентификатор файла
     * @return {@link ResponseEntity} с содержимым файла
     */
    @Operation(
        summary = "Скачивает JSON файл по userId",
        description = "Скачивает JSON файл по userId из MongoDb"
    )
    @GetMapping("/json/{userId}")
    public ResponseEntity<List<String>> getJsonFiles(@PathVariable String userId) throws IOException {
        List<String> jsonFiles = fileStorageServiceImpl.getJsonFilesByUserId(userId);
        if (jsonFiles != null && !jsonFiles.isEmpty()) {
            return ResponseEntity.ok(jsonFiles);
        }
        return ResponseEntity.status(HttpStatus.NOT_FOUND).body(Collections.emptyList());
    }

    /**
     * Скачивает список файлов из MongoDb по его идентификатору
     *
     * @param fileIdList список уникальных идентификаторов файлов
     * @return {@link ResponseEntity} с содержимым файла
     */
    @Operation(
        summary = "Скачивает список документов по их id",
        description = "Скачивает список документ по их id из MongoDb, возвращая архив"
    )
    @GetMapping
    public ResponseEntity<byte[]> downloadFileList(
        @RequestParam List<String> fileIdList)
        throws IOException {
        DownloadFileDto downloadFileDto = fileStorageServiceImpl.downloadFileListByIdList(
            fileIdList);
        return ResponseEntity.ok()
            .contentType(
                MediaType.parseMediaType(downloadFileDto.getFileContentType()))
            .header(HttpHeaders.CONTENT_DISPOSITION,
                ContentDispositionUtil.encodeFileName(
                    downloadFileDto.getFileName()))
            .body(downloadFileDto.getData());
    }

    /**
     * Удаляет список файлов из MongoDb по списку идентификаторов
     *
     * @param fileIdList список уникальных идентификаторов файлов
     */
    @Operation(
        summary = "Удаляет список документов по их id",
        description = "Удаляет список документ по их id из MongoDb"
    )
    @DeleteMapping()
    public void deleteFileList(
        @RequestParam List<String> fileIdList) {
        fileStorageServiceImpl.deleteFileListByIdList(fileIdList);
    }

}
