package ru.astondevs.mycare.service;

import java.util.List;
import java.util.UUID;
import ru.astondevs.mycare.dto.address.request.UpdateAddressesForClientRequestDto;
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
import ru.astondevs.mycare.model.entity.Client;

/**
 * Сервис для работы с базовой сущностью {@linkplain Client}
 *
 * @author Mikhail Snikhovskii
 */
public interface ClientService {
	
	/**
	 * Метод для получения списка всех пользователей, зарегистрированных в системе
	 *
	 * @return список пользователей
	 */
	List<BaseClientDto> getAllClients();
	
	/**
	 * Метод для просмотра списка прикрепленных клиентов сотрудником страховой компании по работе с
	 * физическими лицами
	 *
	 * @return список физических лиц
	 */
	List<ClientCard> getAssignedIndividuals();
	
	/**
	 * Метод для получения пользователя по Id, зарегистрированных в системе
	 *
	 * @return Данные пользователя
	 */
	BaseClientDto getById(UUID id);
	
	/**
	 * Метод для получения пользователя по телефону
	 *
	 * @return Найденный пользователь
	 */
	BaseClientDto getByPhone(String phone);
	
	/**
	 * Метод создания физ.лица в базе данных
	 *
	 * @param requestDto Регистрационные данные физ.лица
	 * @return Id созданного пользователя
	 */
	UUID createIndividualUser(RegisterClientRequestDto requestDto);
	
	/**
	 * Метод для создания пользователя в Базе данных, если такого пользователя еще нет
	 *
	 * @return Id созданного или найденного в базе данных пользователя
	 */
	BaseClientDto createClientIfNotExists(ClientInfoResponseDto clientInfoResponseDto);
	
	/**
	 * Метод для определения наличия пользователя по телефону
	 *
	 * @return True, если пользователь есть, иначе False
	 */
	boolean isUserWithPhoneExists(String phone);
	
	BaseClientDto getByKeycloakId(String id);
	
	/**
	 * Метод для установления времени блокировки пользователя
	 */
	void blockClient(String id, boolean sendMessage);
	
	/**
	 * Метод удаления пользователя по его id
	 */
	void deleteClient(UUID id);
	
	/**
	 * Обновляет паспорт пользователя на основе переданных данных.
	 *
	 * @param requestDto объект, содержащий данные для обновления паспорта и идентификатор
	 *                   пользователя
	 * @return обновленный объект паспорта
	 */
	PassportResponseDto updateClientPassport(PassportUpdateRequestDto requestDto, UUID passportId);
	
	BaseClientDto updateClientProfile(UUID clientId, ChangeProfileRequestDto request);
	
	PassportResponseDto addPassportToClient(UUID clientId, PassportRequestDto request);
	
	UpdateAddressesForClientResponseDto addAddressToIndividual(UUID clientId,
		UpdateAddressesForClientRequestDto request);
	
	/**
	 * Метод для прикрепления выбранных физ. лиц к страховому специалисту
	 *
	 * @return список прикрепленных физ. лиц к специалисту
	 */
	AttachClientsResponseDto attachClientsToRepresentative(AttachClientsRequestDto clientIds);
	
	ClientsIdResponseDto detachIndividualsByInsuranceSpecialistIc(ClientsIdResponseDto clientsId);
	
	/**
	 * Получение подробной информации по прикрепленному физическому клиенту
	 *
	 * @param clientId идентификатор клиента, по которому нужно получить подробную информацию
	 * @return {@link DetailClientDto}
	 */
	DetailClientDto getDetailClientById(UUID clientId);
}
