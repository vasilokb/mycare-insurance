package ru.astondevs.mycare.controller.impl;

import static net.logstash.logback.argument.StructuredArguments.keyValue;
import static ru.astondevs.mycare.util.ConstantsUtil.CLIENT_ID;

import io.swagger.v3.oas.annotations.parameters.RequestBody;
import jakarta.validation.Valid;

import java.util.List;
import java.util.UUID;

import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.validation.annotation.Validated;
import org.springframework.web.bind.annotation.RestController;
import ru.astondevs.mycare.controller.contract.ClientController;
import ru.astondevs.mycare.dto.address.request.UpdateAddressesForClientRequestDto;
import ru.astondevs.mycare.dto.address.response.UpdateAddressesForClientResponseDto;
import ru.astondevs.mycare.dto.client.request.AttachClientsRequestDto;
import ru.astondevs.mycare.dto.client.request.ChangeProfileRequestDto;
import ru.astondevs.mycare.dto.client.response.AttachClientsResponseDto;
import ru.astondevs.mycare.dto.client.response.BaseClientDto;
import ru.astondevs.mycare.dto.client.response.ClientCard;
import ru.astondevs.mycare.dto.passport.request.PassportRequestDto;
import ru.astondevs.mycare.dto.passport.request.PassportUpdateRequestDto;
import ru.astondevs.mycare.dto.passport.response.PassportResponseDto;
import ru.astondevs.mycare.dto.representative.response.ClientsIdResponseDto;
import ru.astondevs.mycare.model.entity.Client;
import ru.astondevs.mycare.service.ClientService;

/**
 * Контроллер для базовой сущности {@linkplain Client}
 *
 * @author Mikhail Snikhovskii
 */
@RestController
@RequiredArgsConstructor
@Validated
@Slf4j
public class ClientControllerImpl implements ClientController {

    private final ClientService clientService;

    @Override
    public List<BaseClientDto> getAllClients() {
        log.info("Запрос на получение списка всех клиентов");
        return clientService.getAllClients();
    }

    @Override
    public BaseClientDto getClientById(UUID clientId) {
        log.info("Запрос на получение клиента по идентификатору", keyValue(CLIENT_ID, clientId));
        return clientService.getById(clientId);
    }

    @Override
    public void deleteClientById(UUID clientId) {
        log.info("Запрос на удаление клиента", keyValue(CLIENT_ID, clientId));
        clientService.deleteClient(clientId);
    }

    @Override
    public BaseClientDto updateClientProfile(UUID clientId, ChangeProfileRequestDto request) {
        log.info("Запрос на обновление профиля клиента",
                keyValue(CLIENT_ID, clientId),
                keyValue("changeProfile", request));
        return clientService.updateClientProfile(clientId, request);
    }

    @Override
    public PassportResponseDto addPassportToClient(UUID clientId, PassportRequestDto request) {
        log.info("Запрос на добавление паспорта клиенту",
                keyValue(CLIENT_ID, clientId));
        return clientService.addPassportToClient(clientId, request);
    }

    @Override
    public UpdateAddressesForClientResponseDto addAddressesToIndividualUser(UUID clientId,
        UpdateAddressesForClientRequestDto request) {
        log.info("Запрос на обновление адреса клиента",
                keyValue(CLIENT_ID, clientId),
                keyValue("addresses", request));
        return clientService.addAddressToIndividual(clientId, request);
    }

    @Override
    public PassportResponseDto updateIndividualsPassport(PassportUpdateRequestDto request,
                                                         UUID passportId) {
        log.info("Запрос на обновление паспорта клиента",
                keyValue("passportId", passportId));
        return clientService.updateClientPassport(request, passportId);
    }

    @Override
    public List<ClientCard> getAssignedIndividuals() {
        log.info("Запрос на получение списка прикреплённых клиентов");
        return clientService.getAssignedIndividuals();
    }

    @Override
    public AttachClientsResponseDto attachClientsToRepresentative(
            @RequestBody @Valid AttachClientsRequestDto clientsId) {

        log.info("Запрос на прикрепление клиентов к представителю",
                keyValue("clients", clientsId));
        return clientService.attachClientsToRepresentative(clientsId);
    }

    @Override
    public ClientsIdResponseDto detachIndividualsByInsuranceSpecialistIc(
            ClientsIdResponseDto request) {
        log.info("Запрос на открепление физических лиц от страхового специалиста",
                keyValue("clientsId", request));
        return clientService.detachIndividualsByInsuranceSpecialistIc(request);
    }
}
