package ru.astondevs.implservice.dto;

import java.util.UUID;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

/**
 * DTO для работы с путешествующим
 *
 * @author Egor Chagorov
 */
@Getter
@Setter
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class TravelInsuredPeopleDto {

    private UUID travelInsuredPeopleId;

    private UUID clientId;
}
