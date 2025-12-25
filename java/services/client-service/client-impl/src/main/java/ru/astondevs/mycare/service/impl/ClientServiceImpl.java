package ru.astondevs.mycare.service.impl;

import java.util.List;
import java.util.Objects;
import java.util.Optional;
import java.util.UUID;
import lombok.NonNull;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.context.ApplicationEventPublisher;
import org.springframework.http.HttpStatus;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.util.CollectionUtils;
import ru.astondevs.mycare.dto.address.request.UpdateAddressesForClientRequestDto;
import ru.astondevs.mycare.dto.address.response.AddressResponseDto;
import ru.astondevs.mycare.dto.address.response.UpdateAddressesForClientResponseDto;
import ru.astondevs.mycare.dto.auth.request.RegisterClientRequestDto;
import ru.astondevs.mycare.dto.auth.response.ClientInfoResponseDto;
import ru.astondevs.mycare.dto.client.request.AttachClientsRequestDto;
import ru.astondevs.mycare.dto.client.request.ChangeProfileRequestDto;
import ru.astondevs.mycare.dto.client.response.AttachClientsResponseDto;
import ru.astondevs.mycare.dto.client.response.BaseClientDto;
import ru.astondevs.mycare.dto.client.response.ClientCard;
import ru.astondevs.mycare.dto.client.response.DetailClientDto;
import ru.astondevs.mycare.dto.passport.request.PassportRequestDto;
import ru.astondevs.mycare.dto.passport.request.PassportUpdateRequestDto;
import ru.astondevs.mycare.dto.passport.response.PassportResponseDto;
import ru.astondevs.mycare.dto.representative.response.ClientsIdResponseDto;
import ru.astondevs.mycare.exception.ClientNotFoundException;
import ru.astondevs.mycare.exception.ConflictException;
import ru.astondevs.mycare.exception.EmployeeNotFoundException;
import ru.astondevs.mycare.mapper.AddressMapper;
import ru.astondevs.mycare.mapper.ClientMapper;
import ru.astondevs.mycare.mapper.PassportMapper;
import ru.astondevs.mycare.model.entity.Client;
import ru.astondevs.mycare.model.entity.ClientAddress;
import ru.astondevs.mycare.model.entity.ClientEmployee;
import ru.astondevs.mycare.model.entity.Passport;
import ru.astondevs.mycare.model.enums.ClientAddressType;
import ru.astondevs.mycare.model.enums.ClientStatus;
import ru.astondevs.mycare.model.enums.ClientType;
import ru.astondevs.mycare.repository.ClientEmployeeRepository;
import ru.astondevs.mycare.repository.ClientRepository;
import ru.astondevs.mycare.repository.PassportRepository;
import ru.astondevs.mycare.security.utils.SecurityUtils;
import ru.astondevs.mycare.service.AddressService;
import ru.astondevs.mycare.service.ClientService;
import ru.astondevs.mycare.service.KeycloakService;
import ru.astondevs.mycare.service.PassportService;
import ru.astondevs.mycare.starterexceptionhandler.exception.ApplicationException;
import ru.astondevs.mycare.util.ConstantsUtil;
import ru.astondevs.mycare.util.UUIDUtils;

/**
 * Реализация интерфейса {@linkplain ClientService}. Предоставляет методы для работы с базовой
 * сущностью {@link Client}
 *
 * @author Mikhail Snikhovskii
 */

@Slf4j
@Service
@RequiredArgsConstructor
public class ClientServiceImpl implements ClientService {
	
	private final ClientRepository clientRepository;
	private final ClientMapper clientMapper;
	private final ApplicationEventPublisher eventPublisher;
	private final PassportService passportService;
	private final PassportMapper passportMapper;
	private final AddressService addressService;
	private final AddressMapper addressMapper;
	private final KeycloakService keycloakService;
	private final PassportRepository passportRepository;
	private final ClientEmployeeRepository clientEmployeeRepository;
	
	/**
	 * Возвращает список всех пользователей, зарегистрированных в системе
	 *
	 * @return список пользователей
	 */
	@Override
	@PreAuthorize("isAuthenticated()")
	public List<BaseClientDto> getAllClients() {
		
		return clientRepository.findAll().stream().map(clientMapper::toDto).toList();
	}
	
	/**
	 * Возвращает список физических лиц, прикреплённых к текущему страховому специалисту
	 *
	 * @return список физических лиц
	 */
	@Transactional(readOnly = true)
	@Override
	public List<ClientCard> getAssignedIndividuals() {
		UUID employeeId = SecurityUtils.getCurrentUser().userId();
		
		List<ClientEmployee> individualClients = clientEmployeeRepository.findAllByEmployeeId(
			employeeId);
		
		if (CollectionUtils.isEmpty(individualClients)) {
			throw new ClientNotFoundException(ConstantsUtil.NO_CLIENTS_FOUND);
		}
		
		return individualClients.stream()
			.map(c -> ClientCard.builder()
				.createdAt(c.getClient().getCreatedAt())
				.clientName(c.getClient().getLastName() + " " +
							c.getClient().getFirstName() + " " +
							(
								c.getClient().getMiddleName() != null ?
								c.getClient().getMiddleName()
								: ""))
				.phone(c.getClient().getPhone())
				.status(c.getClient().getStatus())
				.build()
			).toList();
	}
	
	@Override
	@PreAuthorize("isAuthenticated()")
	public BaseClientDto getById(UUID id) {
		Client client =
			clientRepository.findById(id).orElseThrow(
				() -> new ClientNotFoundException(ConstantsUtil.CLIENT_NOT_FOUND)
			);
		
		return clientMapper.toDto(client);
	}
	
	@Override
	public BaseClientDto getByPhone(String phone) {
		Client client = clientRepository
			.findByPhone(phone)
			.orElseThrow(() ->
				new ClientNotFoundException(ConstantsUtil.CLIENT_NOT_FOUND_BY_PHONE));
		return clientMapper.toDto(client);
	}
	
	@Override
	public UUID createIndividualUser(RegisterClientRequestDto requestDto) {
		Client client = clientMapper.dtoToClient(requestDto);
		client.setKeycloakId(UUID.randomUUID());
		client.setClientType(ClientType.INDIVIDUAL);
		
		clientRepository.save(client);
		
		return client.getId();
	}
	
	@Override
	public BaseClientDto createClientIfNotExists(ClientInfoResponseDto clientInfoResponseDto) {
		UUID keycloakId = UUIDUtils.tryParse(clientInfoResponseDto.getId());
		if (Objects.isNull(keycloakId)) {
			throw new ApplicationException(HttpStatus.BAD_REQUEST, ConstantsUtil.BAD_UUID_KEYCLOAK);
		}
		
		Optional<Client> client = clientRepository.findByKeycloakId(keycloakId);
		
		if (client.isPresent()) {
			return clientMapper.toDto(client.get());
		}
		Client clientEntity = clientMapper.dtoToClient(clientInfoResponseDto);
		clientEntity.setKeycloakId(UUID.fromString(clientInfoResponseDto.getId()));
		
		clientRepository.save(clientEntity);
		
		return clientMapper.toDto(clientEntity);
	}
	
	@Override
	public boolean isUserWithPhoneExists(String phone) {
		return clientRepository.existsByPhone(phone);
	}
	
	@Override
	public BaseClientDto getByKeycloakId(String id) {
		Client client = clientRepository.findByKeycloakId(UUID.fromString(id)).orElseThrow(
			() -> new ClientNotFoundException("Не найден пользователь с таким KeycloakId"));
		
		return clientMapper.toDto(client);
	}
	
	@Override
	@Transactional
	public void blockClient(String keycloakId, boolean sendMessage) {
		Client client = clientRepository.findByKeycloakId(UUID.fromString(keycloakId))
			.orElseThrow(() -> new ApplicationException(HttpStatus.NOT_FOUND,
				"Не найден пользователь с таким KeycloakId"));
		client.setStatus(ClientStatus.BLOCKED);
		clientRepository.save(client);
		
		if (sendMessage) {
			eventPublisher.publishEvent(clientMapper.clientToBlockMessageDto(client));
		}
	}
	
	@Override
	public void deleteClient(UUID id) {
		Client user = clientRepository.findById(id).orElseThrow(
			() -> new ClientNotFoundException(ConstantsUtil.CLIENT_NOT_FOUND));
		keycloakService.deleteKeycloakUser(user.getKeycloakId().toString());
		clientRepository.deleteById(id);
	}
	
	@Override
	public BaseClientDto updateClientProfile(UUID userId,
		ChangeProfileRequestDto request) {
		Client user = clientRepository.findById(userId).orElseThrow(
			() -> new ClientNotFoundException(ConstantsUtil.NOT_FOUND_USER));
		
		clientMapper.partiallyUpdateEntityFromDto(request, user);
		Client updatedUser = clientRepository.save(user);
		
		return clientMapper.toDto(updatedUser);
	}
	
	@Transactional
	@Override
	public PassportResponseDto addPassportToClient(UUID clientId, PassportRequestDto request) {
		Client client = clientRepository.findById(clientId)
			.orElseThrow(
				() -> new ClientNotFoundException(ConstantsUtil.NOT_FOUND_USER));
		
		PassportResponseDto newPassport = passportService.addPassport(request);
		
		client.getPassports().add(passportMapper.fromResponseToEntity(newPassport));
		clientRepository.save(client);
		
		return newPassport;
	}
	
	@Transactional
	@Override
	public UpdateAddressesForClientResponseDto addAddressToIndividual(UUID clientId,
		UpdateAddressesForClientRequestDto request) {
		Client client = clientRepository.findById(clientId)
			.orElseThrow(
				() -> new ClientNotFoundException(ConstantsUtil.NOT_FOUND_USER));
		
		client.getClientAddresses().stream().filter((address) -> address.getType().equals(
				ClientAddressType.REGISTRATION)).findFirst()
			.ifPresent(address -> addressService.deleteAddress(address.getId()));
		
		client.getClientAddresses().stream().filter((address) -> address.getType().equals(
				ClientAddressType.RESIDENCE)).findFirst()
			.ifPresent(address -> addressService.deleteAddress(address.getId()));
		
		AddressResponseDto addressReg = addressService.addAddress(request.addressRegistration());
		AddressResponseDto addressPost = addressService.addAddress(request.addressPost());
		
		client.getClientAddresses().add(ClientAddress.builder()
			.address(addressMapper.toEntity(addressReg))
			.type(ClientAddressType.REGISTRATION)
			.build());
		
		client.getClientAddresses().add(ClientAddress.builder()
			.address(addressMapper.toEntity(addressPost))
			.type(ClientAddressType.RESIDENCE)
			.build());
		
		clientRepository.save(client);
		
		return new UpdateAddressesForClientResponseDto(addressReg.id(),
			addressPost.id(),
			ConstantsUtil.DATA_CHANGED_SUCCESSFULLY);
	}
	
	/**
	 * Обновляет паспорт пользователя на основе переданных данных.
	 *
	 * @param requestDto объект, содержащий данные для обновления паспорта и идентификатор
	 *                   пользователя
	 * @return обновленный объект паспорта
	 * @throws ApplicationException если пользователь с указанным идентификатором не найден
	 */
	@Override
	public PassportResponseDto updateClientPassport(PassportUpdateRequestDto requestDto,
		UUID passportId) {
		Client client = clientRepository.findById(requestDto.clientId()).orElseThrow(
			() -> new ClientNotFoundException(ConstantsUtil.NOT_FOUND_USER));
		
		Passport existPassport = client.getPassports().stream()
			.filter((passport) -> passport.getId().equals(passportId)).findFirst()
			.orElseThrow(
				() -> new ApplicationException(HttpStatus.NOT_FOUND,
					ConstantsUtil.NOT_FOUND_PASSPORT)
			);
		passportMapper.updatePassportFromDto(requestDto.passport(), existPassport);
		passportRepository.save(existPassport);
		return passportMapper.toDto(existPassport);
	}
	
	@Override
	@Transactional
	public AttachClientsResponseDto attachClientsToRepresentative(
		@NonNull AttachClientsRequestDto clientsId) {
		
		List<UUID> individualIds = clientsId.clientsId();
		
		if (individualIds == null || individualIds.isEmpty()) {
			throw new ClientNotFoundException(ConstantsUtil.CLIENT_NOT_FOUND);
		}
		
		UUID employeeId = SecurityUtils.getCurrentUser().userId();
		
		if (employeeId == null) {
			throw new EmployeeNotFoundException("Сотрудник не найден");
		}
		
		long found = clientRepository.countByIdIn(individualIds);
		if (found != individualIds.size()) {
			throw new ClientNotFoundException("Один или несколько физических лиц не найдены");
		}
		
		if (clientEmployeeRepository.existsByClientIdInAndInsuranceSpecialistIcNot(
			individualIds, employeeId)) {
			throw new ConflictException(
				"Некоторые клиенты уже были прикреплены другими специалистами");
		}
		
		List<ClientEmployee> clientEmployees = individualIds.stream()
			.map(clientId -> ClientEmployee.builder()
				.client(Client.builder().id(clientId).build())
				.insuranceSpecialistIc(employeeId)
				.build())
			.toList();
		
		clientEmployeeRepository.saveAll(clientEmployees);
		
		return new AttachClientsResponseDto(
			"Физические лица успешно прикреплены",
			SecurityUtils.getCurrentUser().keycloakId().toString(),
			individualIds
		);
	}
	
	@Override
	@Transactional
	public ClientsIdResponseDto detachIndividualsByInsuranceSpecialistIc(
		ClientsIdResponseDto clientsId) {
		UUID employeeId = SecurityUtils.getCurrentUser().userId();
		
		clientsId.clientsId()
			.forEach(clientId -> clientEmployeeRepository
				.detachIndividualsByInsuranceSpecialistIc(employeeId, clientId));
		
		return clientsId;
	}
	
	@Override
	public DetailClientDto getDetailClientById(UUID clientId) {
		Client client = clientRepository.findById(clientId).orElseThrow(
			() -> new ClientNotFoundException(ConstantsUtil.NOT_FOUND_USER)
		);
		
		if (client.getClientType() != ClientType.INDIVIDUAL) {
			throw new ClientNotFoundException(ConstantsUtil.EXPECTED_INDIVIDUAL_CLIENT_TYPE);
		}
		
		DetailClientDto detailClientDto = new DetailClientDto();
		
		detailClientDto.setClientDto(clientMapper.toShortDto(client));
		detailClientDto.setPassport(passportService.getByClientId(clientId));
		detailClientDto.setAddressResponseDtos(
			addressService.getIndividualAddressesByClientId(clientId));
		detailClientDto.setContactDto(clientMapper.toIndividualContactDto(client));
		
		return detailClientDto;
	}
	
}
