package ru.astondevs.mycare.service.impl;

import com.mongodb.BasicDBObject;
import com.mongodb.DBObject;
import com.mongodb.client.gridfs.model.GridFSFile;
import java.io.ByteArrayOutputStream;
import java.io.IOException;
import java.io.InputStream;
import java.nio.charset.StandardCharsets;
import java.util.ArrayList;
import java.util.List;
import java.util.Objects;
import java.util.zip.ZipEntry;
import java.util.zip.ZipOutputStream;
import lombok.RequiredArgsConstructor;
import org.bson.Document;
import org.bson.types.ObjectId;
import org.json.JSONObject;
import org.springframework.data.mongodb.core.MongoTemplate;
import org.springframework.data.mongodb.core.query.Criteria;
import org.springframework.data.mongodb.core.query.Query;
import org.springframework.data.mongodb.gridfs.GridFsOperations;
import org.springframework.data.mongodb.gridfs.GridFsTemplate;
import org.springframework.http.MediaType;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.web.multipart.MultipartFile;
import ru.astondevs.mycare.dto.DownloadFileDto;
import ru.astondevs.mycare.service.FileStorageService;
import ru.astondevs.mycare.starterexceptionhandler.exception.NotFoundException;
import ru.astondevs.mycare.util.ExceptionMessage;

/**
 * Сервис для работы с файлами в MongoDB
 * <p>
 * Использует GridFS для загрузки и извлечения файлов из базы данных.
 *
 * @author Alexandr Vasilev
 */
@Service
@RequiredArgsConstructor
public class FileStorageServiceImpl implements FileStorageService {

    private final GridFsTemplate gridFsTemplate;
    private final GridFsOperations operations;
    private final MongoTemplate mongoTemplate;

    private static final String META_DATA_CONTENT_TYPE = "contentType";
    private static final String ID_COLUMN_MONGO = "_id";
    private static final String ID_COLUMN_MONGO_USER_ID = "metadata.userId";
    private static final String ZIP_CONTENT_TYPE = "application/zip";
    private static final String ZIP_FILE_NAME = "Документы MyCare.zip";


    /**
     * Загружает список файлов в MongoDB и возвращает его уникальный идентификатор
     * <p>
     * Перед сохранением файла записывает в него метаданные о типе файла, для корректно дальнейшего
     * скачивания файла
     *
     * @param fileList файлы, который нужно загрузить
     * @return список ID загруженных файла в виде строки
     * @throws IOException если возникла ошибка при чтении файла
     */

    @Override
    @Transactional
    public List<String> storeFileList(List<MultipartFile> fileList) throws IOException {
        List<String> fileIdList = new ArrayList<>();

        for (MultipartFile file : fileList) {
            try (InputStream inputStream = file.getInputStream()) {
                DBObject metadata = getDbObject(file);

                ObjectId fileId = gridFsTemplate.store(inputStream, file.getOriginalFilename(),
                    metadata);
                fileIdList.add(fileId.toString());
            }
        }

        return fileIdList;
    }

    private static DBObject getDbObject(MultipartFile file) throws IOException {
        DBObject metadata = new BasicDBObject();
        metadata.put(META_DATA_CONTENT_TYPE, file.getContentType());

        if (Objects.equals(file.getContentType(), MediaType.APPLICATION_JSON_VALUE)) {
            String jsonContent = new String(file.getBytes(), StandardCharsets.UTF_8);
            JSONObject jsonObject = new JSONObject(jsonContent);

            if (jsonObject.has("userId")) {
                metadata.put("userId", jsonObject.getString("userId"));
            }
            if (jsonObject.has("entityType")) {
                metadata.put("entityType", jsonObject.getString("entityType"));
            }
            if (jsonObject.has("entityId")) {
                metadata.put("entityId", jsonObject.getString("entityId"));
            }
        }
        return metadata;
    }

    @Override
    @Transactional
    public List<String> getJsonFilesByUserId(String userId) throws IOException {
        List<GridFSFile> files = gridFsTemplate
            .find(new Query(Criteria.where(ID_COLUMN_MONGO_USER_ID).is(userId)))
            .into(new ArrayList<>());

        List<String> fileContents = new ArrayList<>();
        for (GridFSFile file : files) {
            InputStream inputStream = gridFsTemplate.getResource(file).getInputStream();
            fileContents.add(new String(inputStream.readAllBytes(), StandardCharsets.UTF_8));
        }
        return fileContents;
    }


    /**
     * Извлекает файл из MongoDB по его идентификатору.
     * <p>
     * Ищет файла по id, далее записывает данные файла и его метаданные в объект.
     *
     * @param fileId уникальный идентификатор файла
     * @return {@link DownloadFileDto} объект хранящий данные
     */


    @Override
    @Transactional
    public DownloadFileDto downloadFileById(String fileId) throws IOException {
        return getDownloadFileDto(fileId);
    }


    private DownloadFileDto getDownloadFileDto(String userId)
        throws IOException {
        GridFSFile gridFSFile = gridFsTemplate
            .findOne(new Query(Criteria.where(FileStorageServiceImpl.ID_COLUMN_MONGO).is(userId)));

        DownloadFileDto dto = new DownloadFileDto();
        dto.setFileName(gridFSFile.getFilename());
        Objects.requireNonNull(gridFSFile.getMetadata(), "metadata must not be null");
        dto.setFileContentType(gridFSFile.getMetadata().get(META_DATA_CONTENT_TYPE).toString());
        dto.setData(operations.getResource(gridFSFile).getContentAsByteArray());
        return dto;
    }

    /**
     * Извлекает список файлов из MongoDB по его идентификатору и архивирует его.
     * <p>
     * Ищет список файлов по списку id, данные файлов кладутся в список объектов и производится
     * архивация если объектов больше одного.
     *
     * @param fileIdList список уникальных идентификаторов файла
     * @return {@link DownloadFileDto} объект хранящий заархивированный список файлов
     * @throws IOException если возникла ошибка при чтении файла
     */


    @Override
    @Transactional
    public DownloadFileDto downloadFileListByIdList(List<String> fileIdList) throws IOException {
        List<GridFSFile> foundFileList = new ArrayList<>();
        gridFsTemplate
            .find(new Query(Criteria.where(ID_COLUMN_MONGO).in(fileIdList)))
            .forEach(foundFileList::add);

        if (foundFileList.isEmpty()) {
            throw new NotFoundException(ExceptionMessage.FILE_ABSOLUTELY_NOT_FOUND_BY_ID);
        } else {
            List<DownloadFileDto> downloadFileDtoList = new ArrayList<>();
            for (GridFSFile foundFile : foundFileList) {
                DownloadFileDto downloadFileDto = new DownloadFileDto();
                if (foundFile.getMetadata() != null) {
                    downloadFileDto.setFileName(foundFile.getFilename());

                    downloadFileDto.setFileContentType(
                        foundFile.getMetadata().get(META_DATA_CONTENT_TYPE).toString());
                    downloadFileDto.setData(
                        operations.getResource(foundFile).getContentAsByteArray());
                }
                downloadFileDtoList.add(downloadFileDto);
            }
            return downloadFileDtoList.size() > 1 ? zipFileList(downloadFileDtoList)
                : downloadFileDtoList.get(0);
        }
    }

    /**
     * Метод архивирует список файлов и оборачивает в файл для скачивания
     *
     * @param downloadFileDtoList список найденный файлов в бд
     * @return {@link DownloadFileDto} объект хранящий заархивированный список файлов
     * @throws IOException если возникла ошибка при архивации
     */


    private DownloadFileDto zipFileList(List<DownloadFileDto> downloadFileDtoList)
        throws IOException {
        byte[] zipBytes;
        try (ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream()) {
            try (ZipOutputStream zipOutputStream = new ZipOutputStream(byteArrayOutputStream)) {
                for (DownloadFileDto downloadFileDto : downloadFileDtoList) {
                    ZipEntry zipEntry = new ZipEntry(downloadFileDto.getFileName());
                    zipOutputStream.putNextEntry(zipEntry);
                    zipOutputStream.write(downloadFileDto.getData());
                    zipOutputStream.closeEntry();

                }
            }
            zipBytes = byteArrayOutputStream.toByteArray();
        }
        return new DownloadFileDto(ZIP_FILE_NAME, ZIP_CONTENT_TYPE, zipBytes);
    }

    /**
     * Удаляет список файлов по списку id.
     * <p>
     * Сперва ищет существующие id в базе, потом удаляет их.
     *
     * @param fileIdList список id на удаление
     */
    @Override
    @Transactional
    public void deleteFileListByIdList(List<String> fileIdList) {
        List<GridFSFile> foundFileList = new ArrayList<>();
        gridFsTemplate
            .find(new Query(Criteria.where(ID_COLUMN_MONGO).in(fileIdList)))
            .forEach(foundFileList::add);

        if (foundFileList.isEmpty()) {
            throw new NotFoundException(ExceptionMessage.FILE_ABSOLUTELY_NOT_FOUND_BY_ID);
        }
        List<ObjectId> objectIds = foundFileList.stream()
            .map(GridFSFile::getObjectId)
            .toList();

        gridFsTemplate.delete(new Query(Criteria.where(ID_COLUMN_MONGO).in(objectIds)));
    }


    @Transactional
    public List<String> storeFileListId(List<MultipartFile> fileList) throws IOException {
        List<String> storedFiles = new ArrayList<>();

        for (MultipartFile file : fileList) {
            if (Objects.equals(file.getContentType(), MediaType.APPLICATION_JSON_VALUE)) {
                storedFiles.add(storeJsonFile(file));
            } else {
                storedFiles.add(storeRegularFile(file));
            }
        }

        return storedFiles;
    }

    private String storeJsonFile(MultipartFile file) throws IOException {
        String jsonContent = new String(file.getBytes(), StandardCharsets.UTF_8);
        Document document = Document.parse(jsonContent);
        mongoTemplate.insert(document, "json_collection");  // Сохранение JSON в коллекцию
        return "JSON сохранен: " + file.getOriginalFilename();
    }

    private String storeRegularFile(MultipartFile file) throws IOException {
        try (InputStream inputStream = file.getInputStream()) {
            DBObject metadata = new BasicDBObject();
            metadata.put("contentType", file.getContentType());

            ObjectId fileId = gridFsTemplate.store(inputStream, file.getOriginalFilename(),
                metadata);
            return fileId.toString();
        }
    }


}