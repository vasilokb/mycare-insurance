package ru.astondevs.mycare.mapper;

import java.util.UUID;
import org.mapstruct.BeanMapping;
import org.mapstruct.Mapper;
import org.mapstruct.Mapping;
import org.mapstruct.MappingTarget;
import org.mapstruct.Named;
import org.mapstruct.NullValuePropertyMappingStrategy;
import ru.astondevs.mycare.dto.auth.request.RegisterClientRequestDto;
import ru.astondevs.mycare.dto.auth.response.ClientInfoResponseDto;
import ru.astondevs.mycare.dto.client.request.ChangeProfileRequestDto;
import ru.astondevs.mycare.dto.client.response.BaseClientDto;
import ru.astondevs.mycare.dto.client.response.ContactDto;
import ru.astondevs.mycare.dto.client.response.DetailedCompanyInfoEmployeesDto;
import ru.astondevs.mycare.dto.client.response.DetailedCompanyRepresentativeInfoDto;
import ru.astondevs.mycare.event.ClientCreatedEvent;
import ru.astondevs.mycare.dto.client.response.ShortClientDto;
import ru.astondevs.mycare.kafka.dto.ClientBlockMessage;
import ru.astondevs.mycare.model.entity.Client;
import ru.astondevs.mycare.model.enums.ClientType;
import ru.astondevs.mycare.model.projection.EmployeeProjection;
import ru.astondevs.mycare.model.projection.RepresentativeBioAndPassportProjection;

/**
 * Маппер для базовой сущности {@link Client}.
 * <p>
 * Этот интерфейс использует MapStruct для автоматического маппинга полей между сущностями
 * {@link Client}, DTO и проекциями. Основное назначение — преобразование данных для операций с
 * клиентами в API, включая регистрацию, обновление профиля и блокировку.
 * <p>
 * Использует {@link PassportMapper} и {@link DocumentMapper} для вложенных маппингов.
 *
 * @author Mikhail Snikhovskii
 * @since 1.0
 */
@Mapper(componentModel = "spring", uses = {PassportMapper.class, DocumentMapper.class}, imports = {
	ClientType.class})
public interface ClientMapper {
	
	/**
	 * Частично обновляет сущность Client данными из DTO изменения профиля.
	 * <p>
	 * Игнорирует null-значения в DTO, чтобы не перезаписывать существующие поля.
	 *
	 * @param dto    DTO изменения профиля {@link ChangeProfileRequestDto}
	 * @param entity целевая сущность клиента для обновления {@link Client}
	 */
	@BeanMapping(nullValuePropertyMappingStrategy = NullValuePropertyMappingStrategy.IGNORE)
	void partiallyUpdateEntityFromDto(ChangeProfileRequestDto dto, @MappingTarget Client entity);
	
	@BeanMapping(nullValuePropertyMappingStrategy = NullValuePropertyMappingStrategy.IGNORE)
	BaseClientDto toDto(Client client);
	
	ShortClientDto toShortDto(Client client);
	
	/**
	 * Преобразует DTO регистрации в сущность Client.
	 * <p>
	 * Устанавливает тип клиента как INDIVIDUAL.
	 *
	 * @param requestDto DTO регистрации клиента {@link RegisterClientRequestDto}
	 * @return сущность клиента {@link Client}
	 */
	@Mapping(expression = "java(ClientType.INDIVIDUAL)", target = "clientType")
	Client dtoToClient(RegisterClientRequestDto requestDto);
	
	/**
	 * Преобразует DTO информации о клиенте в сущность Client.
	 * <p>
	 * Устанавливает тип клиента как INDIVIDUAL.
	 *
	 * @param requestDto DTO информации о клиенте {@link ClientInfoResponseDto}
	 * @return сущность клиента {@link Client}
	 */
	@Mapping(expression = "java(ClientType.INDIVIDUAL)", target = "clientType")
	Client dtoToClient(ClientInfoResponseDto requestDto);
	
	/**
	 * Преобразует сущность Client в DTO сообщения о блокировке для Kafka.
	 * <p>
	 * Маппинг выполняется автоматически на основе имен полей.
	 *
	 * @param client сущность клиента {@link Client}
	 * @return DTO сообщения о блокировке {@link ClientBlockMessage}
	 */
	ClientBlockMessage clientToBlockMessageDto(Client client);
	
	/**
	 * Преобразует проекцию представителя в детальный DTO информации о представителе компании.
	 * <p>
	 * Маппинг включает:
	 * <ul>
	 *     <li>firstName — из firstName</li>
	 *     <li>representativeId — из id</li>
	 *     <li>contacts — из проекции с использованием qualifiedByName</li>
	 *     <li>passport — из проекции с использованием qualifiedByName</li>
	 * </ul>
	 * Именованный метод для специфического использования.
	 *
	 * @param representativeProjection проекция биографии и паспорта представителя
	 *                                 {@link RepresentativeBioAndPassportProjection}
	 * @return детальный DTO информации о представителе компании
	 * {@link DetailedCompanyRepresentativeInfoDto}
	 */
	@Mapping(target = "firstName", source = "firstName")
	@Mapping(target = "representativeId", source = "id")
	@Mapping(target = "contacts", source = ".", qualifiedByName = "toContactDto")
	@Mapping(target = "passport", source = ".", qualifiedByName = "toNoIdPassport")
	@Named("toDetailedCompanyRepresentativeInfoDto")
	DetailedCompanyRepresentativeInfoDto toDetailedCompanyRepresentativeInfoDto(
		RepresentativeBioAndPassportProjection representativeProjection);
	
	/**
	 * Преобразует проекцию представителя в DTO контактов.
	 * <p>
	 * Маппинг выполняется автоматически на основе имен полей. Именованный метод.
	 *
	 * @param representativeProjection проекция биографии и паспорта представителя
	 *                                 {@link RepresentativeBioAndPassportProjection}
	 * @return DTO контактов {@link ContactDto}
	 */
	@Named("toContactDto")
	ContactDto toContactDto(RepresentativeBioAndPassportProjection representativeProjection);
	
	/**
	 * Преобразует проекцию сотрудника в DTO информации о сотрудниках компании.
	 * <p>
	 * Маппинг включает:
	 * <ul>
	 *     <li>employeeId — из id</li>
	 * </ul>
	 * Именованный метод для специфического использования.
	 *
	 * @param employeeProjection проекция сотрудника {@link EmployeeProjection}
	 * @return DTO информации о сотрудниках компании {@link DetailedCompanyInfoEmployeesDto}
	 */
	@Mapping(target = "employeeId", source = "id")
	@Named("toEmployeesDto")
	DetailedCompanyInfoEmployeesDto toEmployeesDto(EmployeeProjection employeeProjection);
	
	ContactDto toIndividualContactDto(Client client);

	/**
	 * Преобразует DTO регистрации клиента в событие {@link ClientCreatedEvent}.
	 *
	 * @param requestDto  DTO регистрации клиента {@link RegisterClientRequestDto}
	 * @param clientId    идентификатор созданного клиента
	 * @param keycloakId  идентификатор пользователя в Keycloak
	 * @param clientType  тип клиента {@link ClientType}
	 * @return событие создания клиента {@link ClientCreatedEvent}
	 */
	@Mapping(target = "eventId", expression = "java(java.util.UUID.randomUUID())")
	@Mapping(target = "occurredOn", expression = "java(java.time.Instant.now())")
	@Mapping(target = "clientId", source = "clientId")
	@Mapping(target = "keycloakId", source = "keycloakId")
	@Mapping(target = "clientType", source = "clientType")
	@Mapping(target = "email", source = "requestDto.email")
	@Mapping(target = "firstName", source = "requestDto.firstName")
	@Mapping(target = "lastName", source = "requestDto.lastName")
	@Mapping(target = "middleName", source = "requestDto.middleName")
	@Mapping(target = "birthDate", source = "requestDto.birthDate")
	@Mapping(target = "gender", source = "requestDto.gender")
	ClientCreatedEvent toClientCreatedEvent(
			RegisterClientRequestDto requestDto,
			UUID clientId,
			UUID keycloakId,
			ClientType clientType
	);
}
