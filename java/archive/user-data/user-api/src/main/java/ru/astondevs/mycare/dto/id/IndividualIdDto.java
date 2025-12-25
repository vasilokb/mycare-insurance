package ru.astondevs.mycare.dto.id;

import java.util.UUID;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
@Builder
@AllArgsConstructor
public class IndividualIdDto {

    private UUID individualId;
}
