package ru.astondevs.mycare.dto.client.response;


import lombok.Builder;

/**
 * @author Ivan Sakharov
 * @since 10/22/2025
 */
@Builder
public record ContactDto(
    String email,
    String phone
) {

}
