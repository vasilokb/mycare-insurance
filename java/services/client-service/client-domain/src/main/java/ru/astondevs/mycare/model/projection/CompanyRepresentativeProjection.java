package ru.astondevs.mycare.model.projection;

import java.time.LocalDateTime;

import ru.astondevs.mycare.model.enums.ClientStatus;

public interface CompanyRepresentativeProjection {
	
	String getInn();
	
	LocalDateTime getCreatedAt();
	
	String getFullName();
	
	String getRepresentativeName();
	
	ClientStatus getStatus();
}
