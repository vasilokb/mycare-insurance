package ru.astondevs.mycare.config;

import java.util.List;
import lombok.Data;
import org.springframework.context.annotation.Configuration;
import org.springframework.util.unit.DataSize;

@Data
@Configuration
public class FileTypePolicy {
	
	private String bucket;
	private String prefix;
	private DataSize maxSize;
	private List<String> allowedMimeTypes;
}
