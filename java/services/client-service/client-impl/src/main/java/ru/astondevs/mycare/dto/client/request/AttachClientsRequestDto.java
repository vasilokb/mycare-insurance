package ru.astondevs.mycare.dto.client.request;

import java.util.List;
import java.util.UUID;

public record AttachClientsRequestDto(List<UUID> clientsId) {

}