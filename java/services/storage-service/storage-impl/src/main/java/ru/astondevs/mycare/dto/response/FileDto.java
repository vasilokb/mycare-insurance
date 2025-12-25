package ru.astondevs.mycare.dto.response;

import lombok.Builder;
import lombok.Data;

@Builder
@Data
public class FileDto {
	String objectName;
	String bucket;
	Long size;
	String contentType;
	String originalFileName;
	String userId;
}
