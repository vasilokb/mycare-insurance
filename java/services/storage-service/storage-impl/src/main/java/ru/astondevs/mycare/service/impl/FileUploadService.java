package ru.astondevs.mycare.service.impl;

import static net.logstash.logback.argument.StructuredArguments.keyValue;

import java.io.IOException;
import java.io.InputStream;
import java.time.Duration;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.UUID;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Service;
import org.springframework.web.multipart.MultipartFile;
import ru.astondevs.mycare.config.FileTypePolicy;
import ru.astondevs.mycare.config.MinioTypeProperties;
import ru.astondevs.mycare.dto.response.FileDto;
import ru.astondevs.mycare.dto.response.PresignedDownloadDto;
import ru.astondevs.mycare.dto.response.PresignedUploadDto;
import ru.astondevs.mycare.exception.file.BadFileException;
import ru.astondevs.mycare.exception.file.FileNotFoundException;
import ru.astondevs.mycare.exception.file.FileValidationException;
import ru.astondevs.mycare.exception.storage.BucketNotFoundException;
import ru.astondevs.mycare.exception.storage.EmptyFileException;
import ru.astondevs.mycare.security.utils.SecurityUtils;

/**
 * Сервисный слой для бизнес-логики загрузки файлов. Он отвечает за валидацию, именование и
 * делегирование хранения.
 */
@Service
@Slf4j
@RequiredArgsConstructor
public class FileUploadService {
	
	private final MinioTypeProperties typeProperties;
	private final MinioService storageService;
	
	@Value("${storage.default-expiration}")
	private Duration defaultExpiration;
	
	/**
	 * Обрабатывает полную логику загрузки файла.
	 *
	 * @param file     Файл из Multipart-запроса
	 * @param fileType Тип файла
	 * @return DTO с информацией о загруженном файле
	 */
	public FileDto uploadFile(MultipartFile file, String fileType) {
		FileTypePolicy policy = typeProperties.getPolicy(fileType);
		String bucketName = policy.getBucket();
		
		if (bucketName == null) {
			throw new BucketNotFoundException(
				"Указан неверный тип файла: " + fileType); // todo: переработать ошибки
		}
		
		validateFile(file, policy);
		
		String originalFilename = file.getOriginalFilename();
		String objectKey = generateObjectKey(policy.getPrefix(), getExtension(originalFilename));
		String contentType = file.getContentType();
		long size = file.getSize();
		
		Map<String, String> metadata = generateMetadata(file);
		
		try (InputStream inputStream = file.getInputStream()) {
			storageService.uploadObject(
				bucketName,
				objectKey,
				inputStream,
				size,
				contentType,
				metadata
			);
		} catch (IOException e) {
			throw new BadFileException("Ошибка чтения файла");
		}
		
		FileDto response = FileDto.builder()
			.objectName(objectKey)
			.bucket(bucketName)
			.size(size)
			.contentType(contentType)
			.originalFileName(originalFilename)
			.userId(metadata.get("x-amz-meta-user-id"))
			.build();
		
		log.info("Файл успешно загружен",
			keyValue("bucket", bucketName),
			keyValue("objectKey", objectKey),
			keyValue("size", size),
			keyValue("type", contentType),
			keyValue("metadata", metadata)
		);
		
		return response;
	}
	
	/**
	 * Генерирует временную ссылку для скачивания приватного файла.
	 *
	 * @param fileType   Логический тип файла (e.g., "documents")
	 * @param objectName Ключ объекта (e.g., "documents/uuid.pdf")
	 * @return {@link PresignedDownloadDto} с URL
	 */
	public PresignedDownloadDto getPresignedUrl(String fileType, String objectName) {
		FileTypePolicy policy = typeProperties.getPolicy(fileType);
		String bucketName = policy.getBucket();
		
		if (!storageService.objectExists(bucketName, objectName)) {
			throw new FileNotFoundException("Такого файла не существует: " + bucketName + "/" + objectName);
		}
		
		return storageService.generatePresignedDownloadUrl(
			bucketName,
			objectName,
			defaultExpiration
		);
	}
	
	/**
	 * Удаляет файл из хранилища.
	 *
	 * @param fileType   Логический тип файла (для определения бакета)
	 * @param objectName Ключ объекта (полный путь в бакете)
	 */
	public void deleteFile(String fileType, String objectName) {
		FileTypePolicy policy = typeProperties.getPolicy(fileType);
		String bucketName = policy.getBucket();
		
		if (bucketName == null) {
			throw new BucketNotFoundException("Неверный тип файла для удаления: " + fileType);
		}
		
		if (!storageService.objectExists(bucketName, objectName)) {
			throw new FileNotFoundException("Такого файла не существует: " + bucketName + "/" + objectName);
		}
			
		storageService.deleteObject(bucketName, objectName);
		
		log.info("Файл удален",
			keyValue("bucket", bucketName),
			keyValue("objectKey", objectName)
		);
	}
	
	/**
	 * Определяет расширения файла на основе его имени.
	 *
	 * @param originalFilename Оригинальное название файла
	 */
	private String getExtension(String originalFilename) {
		if (originalFilename != null && originalFilename.lastIndexOf('.') > 0) {
			return originalFilename.substring(originalFilename.lastIndexOf('.'));
		} else {
			throw new FileValidationException(
				"Неправильное имя файла или отсутствует расширение: " + originalFilename);
		}
	}
	
	/**
	 * Генерирует безопасное уникальное имя для объекта.
	 *
	 * @param extension Расширение файла
	 */
	private String generateObjectKey(String prefix, String extension) {
		return prefix + "/" + UUID.randomUUID() + extension;
	}
	
	/**
	 * Генерирует метаданные для объекта.
	 *
	 * @param file Исходный файл
	 */
	private Map<String, String> generateMetadata(MultipartFile file) {
		Map<String, String> metadata = new HashMap<>();
		metadata.put("x-amz-meta-user-id", SecurityUtils.getCurrentUser().userId().toString());
		metadata.put("x-amz-meta-original-filename", file.getOriginalFilename());
		return metadata;
	}
	
	/**
	 * Метод валидации, который проверяет файл по политике из .yml
	 */
	private void validateFile(MultipartFile file, FileTypePolicy policy) {
		if (file.isEmpty()) {
			throw new EmptyFileException("Файл не должен быть пустым.");
		}
		
		if (policy.getMaxSize() != null && file.getSize() > policy.getMaxSize().toBytes()) {
			throw new FileValidationException(
				"Файл слишком большой. Макс. размер для типа '" +
				policy.getBucket() + "': " + policy.getMaxSize()
			);
		}
		
		List<String> allowedTypes = policy.getAllowedMimeTypes();
		String actualContentType = file.getContentType();
		
		if (allowedTypes != null && !allowedTypes.isEmpty()) {
			if (actualContentType == null || !allowedTypes.contains(actualContentType)) {
				throw new FileValidationException("Недопустимый тип файла: " + actualContentType);
			}
		}
	}
	
	/**
	 * Получает метаинформацию о файле.
	 */
	public FileDto getFileMetadata(String fileType, String objectName) {
		FileTypePolicy policy = typeProperties.getPolicy(fileType);
		String bucketName = policy.getBucket();
		
		if (!storageService.objectExists(bucketName, objectName)) {
			throw new FileNotFoundException("Такого файла не существует: " + bucketName + "/" + objectName);
		}
		
		Map<String, String> meta = storageService.getObjectMetadata(bucketName, objectName);
		long size = Long.parseLong(meta.getOrDefault("Content-Length", "0"));
		
		return FileDto.builder()
			.objectName(objectName)
			.bucket(bucketName)
			.size(size)
			.contentType(meta.get("Content-Type"))
			.originalFileName(meta.get("original-filename"))
			.userId(meta.get("user-id"))
			.build();
	}
	
	/**
	 * Генерирует ссылку для прямой загрузки (Presigned PUT).
	 *
	 * @param originalFile Расширение файла (например, ".pdf" или "png"), которое прислал фронт
	 */
	public PresignedUploadDto getPresignedUploadUrl(String fileType, String originalFile) {
		FileTypePolicy policy = typeProperties.getPolicy(fileType);
		String bucketName = policy.getBucket();
		
		String objectKey = generateObjectKey(policy.getPrefix(), getExtension(originalFile));
		
		return storageService.generatePresignedUploadUrl(
			bucketName,
			objectKey,
			defaultExpiration
		);
	}
}
