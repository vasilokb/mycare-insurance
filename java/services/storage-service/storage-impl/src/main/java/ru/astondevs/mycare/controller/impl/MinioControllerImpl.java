package ru.astondevs.mycare.controller.impl;


import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.ResponseStatus;
import org.springframework.web.bind.annotation.RestController;
import org.springframework.web.multipart.MultipartFile;
import ru.astondevs.mycare.controller.MinioController;
import ru.astondevs.mycare.dto.response.FileDto;
import ru.astondevs.mycare.dto.response.PresignedDownloadDto;
import ru.astondevs.mycare.dto.response.PresignedUploadDto;
import ru.astondevs.mycare.service.impl.FileUploadService;


@RestController
@RequiredArgsConstructor
public class MinioControllerImpl implements MinioController {
	
	private final FileUploadService uploadService;
	
	@Override
	public FileDto upload(
		MultipartFile file,
		String fileType
	) {
		return uploadService.uploadFile(file, fileType);
	}
	
	@Override
	public PresignedDownloadDto getDownloadUrl(String fileType, String objectName) {
		return uploadService.getPresignedUrl(fileType, objectName);
	}
	
	@Override
	@ResponseStatus(HttpStatus.NO_CONTENT)
	public void deleteObject(String fileType, String objectName) {
		uploadService.deleteFile(fileType, objectName);
	}
	
	@Override
	public FileDto getFileMetadata(String fileType, String objectName) {
		return uploadService.getFileMetadata(fileType, objectName);
	}
	
	@Override
	public PresignedUploadDto getUploadUrl(String fileType, String filename) {
		return uploadService.getPresignedUploadUrl(fileType, filename);
	}
	
}
