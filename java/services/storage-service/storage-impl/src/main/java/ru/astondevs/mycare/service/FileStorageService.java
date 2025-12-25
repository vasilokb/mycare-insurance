package ru.astondevs.mycare.service;

import java.io.IOException;
import java.io.InputStream;
import java.time.Duration;
import java.util.Map;
import ru.astondevs.mycare.dto.response.PresignedDownloadDto;
import ru.astondevs.mycare.dto.response.PresignedUploadDto;


/**
 * Сервис для загрузки объектов в хранилище.
 */
public interface FileStorageService {
	
	/**
	 * Загружает объект в хранилище.
	 *
	 * @param bucketName  Имя корзины
	 * @param objectName  Уникальный ключ объекта
	 * @param stream      Поток данных
	 * @param contentType MIME-тип
	 */
	void uploadObject(
		String bucketName,
		String objectName,
		InputStream stream,
		long objectSize,
		String contentType,
		Map<String, String> metadata
	) throws IOException;
	
	void deleteObject(
		String bucketName,
		String objectName
	);
	
	PresignedDownloadDto generatePresignedDownloadUrl(
		String bucketName,
		String objectName,
		Duration duration
	);
	
	PresignedUploadDto generatePresignedUploadUrl(
		String bucketName,
		String objectName,
		Duration duration
	);
	
	Map<String, String> getObjectMetadata(
		String bucketName,
		String objectName
	);
	
	boolean objectExists(String bucketName, String objectName);
}
