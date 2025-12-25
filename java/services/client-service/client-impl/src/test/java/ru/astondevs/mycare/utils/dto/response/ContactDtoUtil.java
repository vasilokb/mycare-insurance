package ru.astondevs.mycare.utils.dto.response;


import lombok.experimental.UtilityClass;
import ru.astondevs.mycare.dto.client.response.ContactDto;

/**
 * @author Ivan Sakharov
 * @since 10/27/2025
 */
@UtilityClass
public class ContactDtoUtil {
    public static ContactDto getContactDto() {
        return ContactDto.builder()
            .email("test@test.com")
            .phone("123456789")
            .build();
    }

}
