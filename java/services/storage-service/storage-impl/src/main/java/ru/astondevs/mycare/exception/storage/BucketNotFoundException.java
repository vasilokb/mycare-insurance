package ru.astondevs.mycare.exception.storage;

import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.ResponseStatus;
import ru.astondevs.mycare.starterexceptionhandler.exception.marker.LoggableAsWarning;

@ResponseStatus(HttpStatus.BAD_REQUEST)
public class BucketNotFoundException extends RuntimeException implements LoggableAsWarning {
	
	public BucketNotFoundException(String message) {
		super(message);
	}
	
	@Override
	public HttpStatus getStatus() {
		return HttpStatus.BAD_REQUEST;
	}
}
