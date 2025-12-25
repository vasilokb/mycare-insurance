package ru.astondevs.mycare.controller;

import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.media.Content;
import io.swagger.v3.oas.annotations.media.Schema;
import io.swagger.v3.oas.annotations.responses.ApiResponse;
import io.swagger.v3.oas.annotations.responses.ApiResponses;
import io.swagger.v3.oas.annotations.tags.Tag;
import org.springframework.http.MediaType;
import org.springframework.web.ErrorResponse;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.multipart.MultipartFile;
import ru.astondevs.mycare.dto.response.FileDto;
import ru.astondevs.mycare.dto.response.PresignedDownloadDto;
import ru.astondevs.mycare.dto.response.PresignedUploadDto;
import ru.astondevs.mycare.exception.file.BadFileException;
import ru.astondevs.mycare.exception.storage.StorageException;
import ru.astondevs.mycare.utils.ApiPath;

/**
 * API-контракт для работы с файлами.
 * <p>
 *
 * @author Mikhail Ermakov
 */
@Tag(
	name = "Storage",
	description = "API для работы с файлами"
)
@RequestMapping(ApiPath.BASE_PATH + ApiPath.FILES)
public interface MinioController {
	
	/**
	 * Загружает файл по его типу. Автоматически распределяет по нужным бакетам.
	 * <p>
	 *
	 * @param file     файл любого типа
	 * @param fileType тип загружаемого файла.
	 * @return {@link FileDto} со статусом 200
	 */
	@Operation(
		summary = "Загрузка файла в хранилище по его типу.",
		description = "Принимает file и его логический тип."
	)
	@ApiResponses(value = {
		@ApiResponse(
			responseCode = "200",
			description = "Заявление успешно создано",
			content = {@Content(mediaType = "application/json",
				schema = @Schema(implementation = FileDto.class))
			}
		),
		@ApiResponse(
			responseCode = "400",
			description = "Некорректный запрос (ошибка валидации)",
			content = {@Content(mediaType = "application/json",
				schema = @Schema(implementation = BadFileException.class))
			}
		),
		@ApiResponse(
			responseCode = "403",
			description = "Недостаточно прав",
			content = {@Content(mediaType = "application/json",
				schema = @Schema(implementation = ErrorResponse.class))
			}
		)
	})
	@PostMapping(consumes = MediaType.MULTIPART_FORM_DATA_VALUE)
	FileDto upload(
		@RequestParam(name = "file") MultipartFile file,
		@RequestParam(name = "fileType") String fileType
	);
	
	/**
	 * Генерирует временную (presigned) ссылку для скачивания приватного файла.
	 *
	 * @param fileType   Логический тип файла (e.g., "documents")
	 * @param objectName Уникальный ключ объекта (e.g., "docs/uuid.pdf")
	 * @return {@link PresignedDownloadDto} со ссылкой и временем истечения
	 */
	@Operation(
		summary = "Получение временной ссылки на скачивание файла.",
		description = "Генерирует presigned URL для приватного файла по его " +
					  "типу и ключу (objectName). Ссылка имеет ограниченное время жизни."
	)
	@ApiResponses(value = {
		@ApiResponse(
			responseCode = "200",
			description = "Ссылка успешно сгенерирована",
			content = {@Content(mediaType = "application/json",
				schema = @Schema(implementation = PresignedDownloadDto.class))
			}
		),
		@ApiResponse(
			responseCode = "400",
			description = "Некорректный запрос (неверный fileType или objectName)",
			content = {@Content(mediaType = "application/json",
				schema = @Schema(implementation = StorageException.class))
			}
		),
		@ApiResponse(
			responseCode = "404",
			description = "Объект не найден",
			content = {@Content(mediaType = "application/json",
				schema = @Schema(implementation = ErrorResponse.class))
			}
		),
	})
	@GetMapping("/url/download")
	PresignedDownloadDto getDownloadUrl(
		@RequestParam("fileType") String fileType,
		@RequestParam("objectName") String objectName);
	
	/**
	 * Удаляет файл из хранилища.
	 *
	 * @param fileType   Логический тип файла (для определения бакета)
	 * @param objectName Ключ объекта (полный путь в бакете)
	 */
	@Operation(
		summary = "Удаление файла из хранилища.",
		description = "Удаляет файл по его типу и ключу. " +
					  "Операция идемпотентна: если файл не существует, ошибка не возвращается."
	)
	@ApiResponses(value = {
		@ApiResponse(
			responseCode = "204",
			description = "Файл успешно удален (или его не было)",
			content = @Content
		),
		@ApiResponse(
			responseCode = "400",
			description = "Некорректные параметры запроса",
			content = {@Content(mediaType = "application/json",
				schema = @Schema(implementation = ErrorResponse.class))
			}
		),
		@ApiResponse(
			responseCode = "403",
			description = "Недостаточно прав для удаления",
			content = {@Content(mediaType = "application/json",
				schema = @Schema(implementation = ErrorResponse.class))
			}
		)
	})
	@DeleteMapping
	void deleteObject(
		@RequestParam("fileType") String fileType,
		@RequestParam("objectName") String objectName
	);
	
	@Operation(
		summary = "Получение ссылки для загрузки (Upload URL)",
		description = "Возвращает URL, на который фронтенд должен отправить PUT запрос с файлом. " +
					  "Также возвращает objectName, который фронтенд должен сохранить после успешной загрузки."
	)
	@ApiResponses(value = {
		@ApiResponse(
			responseCode = "200",
			description = "Ссылка успешно сгенерирована",
			content = {@Content(mediaType = "application/json",
				schema = @Schema(implementation = PresignedDownloadDto.class))
			}
		),
		@ApiResponse(
			responseCode = "400",
			description = "Некорректный запрос",
			content = {@Content(mediaType = "application/json",
				schema = @Schema(implementation = StorageException.class))
			}
		),
	})
	@GetMapping("/url/upload")
	PresignedUploadDto getUploadUrl(
		@RequestParam("fileType") String fileType,
		@RequestParam("filename") String filename
	);
	
	@Operation(summary = "Получение метаданных файла",
		description = "Возвращает мета-информацию о запрашиваемом объекте в хранилище")
	@GetMapping("/metadata")
	FileDto getFileMetadata(
		@RequestParam("fileType") String fileType,
		@RequestParam("objectName") String objectName
	);
	
}
