package ru.astondevs.mycare.exception.storage;

import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.ResponseStatus;
import ru.astondevs.mycare.starterexceptionhandler.exception.marker.LoggableAsError;

@ResponseStatus(HttpStatus.SERVICE_UNAVAILABLE)
public class StorageException extends RuntimeException implements LoggableAsError {
	
	public StorageException(String objectName) {
		super(objectName);
	}
	
	@Override
	public HttpStatus getStatus() {
		return HttpStatus.BAD_REQUEST;
	}
}
