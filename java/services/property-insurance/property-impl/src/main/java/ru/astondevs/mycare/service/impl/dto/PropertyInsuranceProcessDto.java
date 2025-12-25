package ru.astondevs.mycare.service.impl.dto;

import java.util.List;
import java.util.UUID;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;
import ru.astondevs.mycare.dto.PropertyInsuranceDto;

@Getter
@Setter
@AllArgsConstructor
@NoArgsConstructor
public class PropertyInsuranceProcessDto {

    private UUID individualId;

    private List<PropertyInsuranceDto> insuranceProcessDtoList;
}
