package ru.astondevs.mycare.config;

import java.util.HashMap;
import java.util.Map;
import lombok.Data;
import org.springframework.boot.context.properties.ConfigurationProperties;
import org.springframework.context.annotation.Configuration;
import ru.astondevs.mycare.exception.file.FileValidationException;

@Data
@Configuration
@ConfigurationProperties(prefix = "storage")
public class MinioTypeProperties {
	
	private Map<String, FileTypePolicy> types = new HashMap<>();
	
	public FileTypePolicy getPolicy(String fileType) {
		FileTypePolicy policy = types.get(fileType);
		if (policy == null) {
			throw new FileValidationException(
				"Неверный тип файла.");
		}
		return policy;
	}
}