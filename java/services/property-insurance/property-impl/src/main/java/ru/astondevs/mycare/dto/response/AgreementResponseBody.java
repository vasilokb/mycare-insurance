package ru.astondevs.mycare.dto.response;

import java.util.UUID;

public record AgreementResponseBody(
    UUID propertyAgreementId,
    String message
) {

}