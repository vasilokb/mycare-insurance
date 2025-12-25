package ru.astondevs.mycare.dto.client.response;

import java.util.List;
import lombok.Data;
import ru.astondevs.mycare.dto.address.response.AddressResponseDto;
import ru.astondevs.mycare.dto.passport.response.PassportResponseDto;

@Data
public class DetailClientDto {
	
	ShortClientDto clientDto;
	PassportResponseDto passport;
	List<AddressResponseDto> addressResponseDtos;
	ContactDto contactDto;
}
