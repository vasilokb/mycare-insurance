package ru.astondevs.mycare.service.chain.office.creation.dto;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;
import ru.astondevs.mycare.dto.request.OfficeCreationRequestDto;
import ru.astondevs.mycare.model.entity.City;
import ru.astondevs.mycare.model.entity.Office;
import ru.astondevs.mycare.service.chain.office.creation.OfficeCreationChainPart;

/**
 * DTO для передачи данных по цепочке процессов {@linkplain OfficeCreationChainPart} создания нового
 * офиса
 *
 * @author Zolin Egor
 */
@AllArgsConstructor
@NoArgsConstructor
@Getter
@Setter
@Builder
public class OfficeCreationProcessDto {

    private OfficeCreationRequestDto requestDto;

    private Office office;

    private City city;
}
