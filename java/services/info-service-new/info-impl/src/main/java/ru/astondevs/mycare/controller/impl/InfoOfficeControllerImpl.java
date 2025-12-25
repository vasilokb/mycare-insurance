package ru.astondevs.mycare.controller.impl;

import static net.logstash.logback.argument.StructuredArguments.keyValue;

import java.util.List;
import java.util.UUID;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.web.bind.annotation.RestController;
import ru.astondevs.mycare.controller.InfoOfficeController;
import ru.astondevs.mycare.dto.request.OfficeCreationRequestDto;
import ru.astondevs.mycare.dto.request.UpdateOfficeDto;
import ru.astondevs.mycare.dto.response.DeleteOfficeResponseDto;
import ru.astondevs.mycare.dto.response.OfficeCreationResponseDto;
import ru.astondevs.mycare.dto.response.OfficeDto;
import ru.astondevs.mycare.dto.response.OfficeInfoResponseDto;
import ru.astondevs.mycare.dto.response.OfficePhotoResponseDto;
import ru.astondevs.mycare.dto.response.UpdateOfficeResponseDto;
import ru.astondevs.mycare.model.entity.Office;
import ru.astondevs.mycare.service.InfoOfficeService;

/**
 * Контроллер для {@linkplain Office управления информацией об офисах}
 *
 * @author Valerii Remizov
 */
@RestController
@RequiredArgsConstructor
@Slf4j
public class InfoOfficeControllerImpl implements InfoOfficeController {

    private final InfoOfficeService infoOfficeService;

    @Override
    public List<OfficeInfoResponseDto> getOffices() {
        log.info("запрос для получения всех офисов");
        return infoOfficeService.getAllOffices();
    }

    @Override
    public OfficeCreationResponseDto createOffice(OfficeCreationRequestDto requestDto) {
        log.info("запрос для создания всех офисов", keyValue("requestDto", requestDto));
        return infoOfficeService.createOffice(requestDto);
    }

    @Override
    public List<OfficeDto> getOfficesByCity(String cityName) {
        log.info("запрос для получения всех офисов по названию города",
            keyValue("cityName", cityName));
        return infoOfficeService.findByCityIgnoreCase(cityName);
    }

    @Override
    public UpdateOfficeResponseDto updateOffice(UUID id, UpdateOfficeDto officeDto) {
        log.info("запрос для обновления всех офиса по id",
            keyValue("id", id),
            keyValue("officeDto", officeDto));
        return infoOfficeService.updateOffice(id, officeDto);
    }

    @Override
    public OfficeInfoResponseDto getOfficeById(UUID officeId) {
        log.info("запрос для получения офиса по id",
            keyValue("officeId", officeId.toString()));
        return infoOfficeService.getOfficeById(officeId);
    }

    @Override
    public OfficePhotoResponseDto getOfficePhotoById(UUID officeId) {
        log.info("запрос для получения фото офиса по id",
            keyValue("officeId", officeId.toString()));
        return infoOfficeService.getOfficePhotoById(officeId);
    }

    @Override
    public DeleteOfficeResponseDto deleteOfficeById(String officeId) {
        log.info("запрос для удаления офиса по id",
            keyValue("officeId", officeId));
        return infoOfficeService.deleteOfficeById(officeId);
    }
}
