package ru.astondevs.mycare.dto.response;

import java.time.OffsetDateTime;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;

@Data
@Builder
@AllArgsConstructor
public class PresignedDownloadDto {
	private String url;
	private String objectName;
	private OffsetDateTime expiration;
}