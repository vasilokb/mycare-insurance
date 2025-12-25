package ru.astondevs.mycare.mapper;

import java.util.List;
import org.mapstruct.Mapper;
import org.mapstruct.Mapping;
import org.mapstruct.Named;
import ru.astondevs.mycare.dto.address.request.AddressRequestDto;
import ru.astondevs.mycare.dto.address.response.AddressResponseDto;
import ru.astondevs.mycare.dto.address.response.DetailedCompanyInfoAddressDto;
import ru.astondevs.mycare.model.entity.Address;
import ru.astondevs.mycare.model.projection.AddressProjection;

@Mapper(componentModel = "spring")
public interface AddressMapper {
	
	/**
	 * Преобразует DTO запроса адреса в сущность Address.
	 * <p>
	 * Маппинг выполняется автоматически на основе имен полей.
	 *
	 * @param addressRequestDto DTO запроса адреса {@link AddressRequestDto}
	 * @return сущность адреса {@link Address}
	 */
	Address toEntity(AddressRequestDto addressRequestDto);
	
	/**
	 * Преобразует DTO ответа адреса в сущность Address.
	 * <p>
	 * Маппинг выполняется автоматически на основе имен полей.
	 *
	 * @param addressPost DTO ответа адреса {@link AddressResponseDto}
	 * @return сущность адреса {@link Address}
	 */
	Address toEntity(AddressResponseDto addressPost);
	
	/**
	 * Преобразует сущность Address в DTO ответа.
	 * <p>
	 * Маппинг выполняется автоматически на основе имен полей.
	 *
	 * @param savedAddress сущность адреса {@link Address}
	 * @return DTO ответа адреса {@link AddressResponseDto}
	 */
	AddressResponseDto toDto(Address savedAddress);
	
	/**
	 * Преобразует список сущностей Address в список DTO.
	 * <p>
	 * Маппинг выполняется автоматически на основе имен полей.
	 *
	 * @param savedAddresses сущности адресов {@link Address}
	 * @return {@link List<AddressResponseDto>}
	 */
	List<AddressResponseDto> toDtoList(List<Address> savedAddresses);
	
	/**
	 * Преобразует проекцию AddressProjection в DTO детальной информации об адресе компании.
	 * <p>
	 * Маппинг включает:
	 * <ul>
	 *     <li>addressId — из id</li>
	 *     <li>buildingNumber — из buildingNumber</li>
	 * </ul>
	 * Именованный метод для специфического использования.
	 *
	 * @param addressProjection проекция адреса {@link AddressProjection}
	 * @return DTO детальной информации об адресе компании {@link DetailedCompanyInfoAddressDto}
	 */
	@Mapping(target = "addressId", source = "id")
	@Mapping(target = "buildingNumber", source = "buildingNumber")
	@Named("toDetailedCompanyAddressInfoDto")
	DetailedCompanyInfoAddressDto toDetailedCompanyAddressInfoDto(
		AddressProjection addressProjection);
}
