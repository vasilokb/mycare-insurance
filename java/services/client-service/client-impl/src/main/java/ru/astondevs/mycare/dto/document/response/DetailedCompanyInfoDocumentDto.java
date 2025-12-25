package ru.astondevs.mycare.dto.document.response;


import java.time.LocalDateTime;
import java.util.UUID;

import lombok.Builder;

/**
 * DTO для документов компании, для детальной информации по ЮЛ
 *
 * @author Ivan Sakharov
 * @since 10/22/2025
 */
@Builder
public record DetailedCompanyInfoDocumentDto(
	UUID documentId,
	String name,
	String number,
	LocalDateTime registrationDate,
	LocalDateTime expirationDate
) {

}
