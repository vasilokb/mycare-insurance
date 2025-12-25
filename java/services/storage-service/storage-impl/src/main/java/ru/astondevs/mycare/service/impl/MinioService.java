package ru.astondevs.mycare.service.impl;

import static net.logstash.logback.argument.StructuredArguments.keyValue;

import io.minio.GetPresignedObjectUrlArgs;
import io.minio.MinioClient;
import io.minio.PutObjectArgs;
import io.minio.RemoveObjectArgs;
import io.minio.StatObjectArgs;
import io.minio.StatObjectResponse;
import io.minio.errors.ErrorResponseException;
import io.minio.errors.MinioException;
import io.minio.http.Method;
import java.io.IOException;
import java.io.InputStream;
import java.time.Duration;
import java.time.OffsetDateTime;
import java.util.HashMap;
import java.util.Map;
import java.util.concurrent.TimeUnit;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Service;
import ru.astondevs.mycare.dto.response.PresignedDownloadDto;
import ru.astondevs.mycare.dto.response.PresignedUploadDto;
import ru.astondevs.mycare.exception.storage.StorageException;
import ru.astondevs.mycare.service.FileStorageService;

@Slf4j
@Service
@RequiredArgsConstructor
public class MinioService implements FileStorageService {
	
	private final MinioClient minioClient;
	
	@Override
	public void uploadObject(
		String bucketName,
		String objectName,
		InputStream stream,
		long objectSize,
		String contentType,
		Map<String, String> metadata
	) throws IOException {
		try {
			minioClient.putObject(
				PutObjectArgs.builder()
					.bucket(bucketName)
					.object(objectName)
					.headers(metadata)
					.stream(stream, objectSize, 104857600)
					.contentType(contentType)
					.build()
			);
		} catch (MinioException e) {
			throw new StorageException("Ошибка загрузки файла");
		} catch (Exception e) {
			throw new RuntimeException(e);
		}
	}
	
	@Override
	public PresignedDownloadDto generatePresignedDownloadUrl(
		String bucketName,
		String objectName,
		Duration duration
	) {
		try {
			String url = minioClient.getPresignedObjectUrl(
				GetPresignedObjectUrlArgs.builder()
					.method(Method.GET)
					.bucket(bucketName)
					.object(objectName)
					.expiry((int) duration.getSeconds(), TimeUnit.SECONDS)
					.build()
			);
			
			OffsetDateTime expiration = OffsetDateTime.now().plus(duration);
			
			return new PresignedDownloadDto(url, objectName, expiration);
			
		} catch (Exception e) {
			throw new StorageException(
				"Не удалось сгенерировать ссылку");
		}
	}
	
	@Override
	public void deleteObject(String bucketName, String objectName) {
		try {
			minioClient.removeObject(
				RemoveObjectArgs.builder()
					.bucket(bucketName)
					.object(objectName)
					.build()
			);
			
			log.debug("Объект успешно удален из MinIO",
				keyValue("bucket", bucketName),
				keyValue("object", objectName)
			);
			
		} catch (Exception e) {
			throw new StorageException("Не удалось удалить файл");
		}
	}
	
	@Override
	public Map<String, String> getObjectMetadata(String bucketName, String objectName) {
		try {
			StatObjectResponse stat = minioClient.statObject(
				StatObjectArgs.builder()
					.bucket(bucketName)
					.object(objectName)
					.build()
			);
			
			Map<String, String> userMetadata = new HashMap<>(stat.userMetadata());
			
			userMetadata.put("Content-Type", stat.contentType());
			userMetadata.put("Content-Length", String.valueOf(stat.size()));
			userMetadata.put("Last-Modified", stat.lastModified().toString());
			
			return userMetadata;
			
		} catch (Exception e) {
			log.error("Ошибка получения метаданных", e);
			throw new StorageException("Не удалось получить информацию о файле");
		}
	}
	
	/**
	 * Генерирует Presigned URL для метода PUT (загрузка).
	 */
	@Override
	public PresignedUploadDto generatePresignedUploadUrl(String bucketName, String objectName,
		Duration duration) {
		try {
			String url = minioClient.getPresignedObjectUrl(
				GetPresignedObjectUrlArgs.builder()
					.method(Method.PUT)
					.bucket(bucketName)
					.object(objectName)
					.expiry((int) duration.getSeconds(), TimeUnit.SECONDS)
					.build()
			);
			
			OffsetDateTime expiration = OffsetDateTime.now().plus(duration);
			
			return new PresignedUploadDto(url, objectName, expiration);
			
		} catch (Exception e) {
			log.error("Ошибка генерации upload URL", e);
			throw new StorageException("Не удалось сгенерировать ссылку на загрузку");
		}
	}
	
	@Override
	public boolean objectExists(String bucketName, String objectName) {
		try {
			minioClient.statObject(
				StatObjectArgs.builder()
					.bucket(bucketName)
					.object(objectName)
					.build()
			);
			return true;
		} catch (ErrorResponseException e) {
			if (e.response() != null) {
				try (okhttp3.Response response = e.response()) {
					if (response.code() == 404) {
						return false;
					}
				}
			}
			if (e.errorResponse() != null && "NoSuchKey".equals(e.errorResponse().code())) {
				return false;
			}
			throw new StorageException("Ошибка доступа к хранилищу при проверке файла");
		} catch (Exception e) {
			throw new StorageException("Системная ошибка проверки файла");
		}
	}
}