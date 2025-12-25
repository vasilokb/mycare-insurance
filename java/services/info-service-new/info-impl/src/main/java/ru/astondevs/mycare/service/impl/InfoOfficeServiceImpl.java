package ru.astondevs.mycare.service.impl;

import static ru.astondevs.mycare.util.ExceptionMessage.EXCEPTION_MESSAGE_PATTERN;

import java.text.MessageFormat;
import java.util.List;
import java.util.Optional;
import java.util.UUID;
import java.util.stream.Collectors;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.util.CollectionUtils;
import ru.astondevs.mycare.dto.request.OfficeCreationRequestDto;
import ru.astondevs.mycare.dto.request.UpdateOfficeDto;
import ru.astondevs.mycare.dto.response.DeleteOfficeResponseDto;
import ru.astondevs.mycare.dto.response.OfficeCreationResponseDto;
import ru.astondevs.mycare.dto.response.OfficeDto;
import ru.astondevs.mycare.dto.response.OfficeInfoResponseDto;
import ru.astondevs.mycare.dto.response.OfficePhotoResponseDto;
import ru.astondevs.mycare.dto.response.UpdateOfficeResponseDto;
import ru.astondevs.mycare.exception.OfficeNotFoundException;
import ru.astondevs.mycare.exception.PhotoNotFoundException;
import ru.astondevs.mycare.mapper.OfficeMapper;
import ru.astondevs.mycare.model.entity.City;
import ru.astondevs.mycare.model.entity.Office;
import ru.astondevs.mycare.repository.InfoCityRepository;
import ru.astondevs.mycare.repository.InfoOfficeRepository;
import ru.astondevs.mycare.service.InfoOfficeService;
import ru.astondevs.mycare.service.chain.office.creation.OfficeCreationChainPart;
import ru.astondevs.mycare.service.chain.office.creation.dto.OfficeCreationProcessDto;
import ru.astondevs.mycare.util.ExceptionMessage;

/**
 * Реализация сервиса для {@linkplain Office компаний}
 *
 * @author Ruslan Radevich
 */
@Service
@RequiredArgsConstructor
public class InfoOfficeServiceImpl implements InfoOfficeService {

  private final InfoOfficeRepository infoOfficeRepository;

  private final InfoCityRepository infoCityRepository;

  private final OfficeMapper officeMapper;

  private final List<OfficeCreationChainPart> officeCreationChainParts;

  /**
   * Получает все офисы по всем городам
   *
   * @return DTO всех офисов
   */
  @Transactional(readOnly = true)
  public List<OfficeInfoResponseDto> getAllOffices() {
    List<Office> officeList = infoOfficeRepository.findAll();
    if (CollectionUtils.isEmpty(officeList)) {
      throw new OfficeNotFoundException(ExceptionMessage.OFFICES_NOT_FOUND);
    }
    return officeList.stream()
        .map(officeMapper::toOfficeInfoDto)
        .collect(Collectors.toList());
  }

  /**
   * Выполняет создание офиса
   *
   * @param requestDto DTO, хранящее в себе информацию из тела запроса на создание офиса.
   * @return OfficeCreationResponseDto DTO, содержащий ID созданного офиса
   */
  @Transactional
  public OfficeCreationResponseDto createOffice(OfficeCreationRequestDto requestDto) {
    OfficeCreationProcessDto processDto = OfficeCreationProcessDto.builder()
        .requestDto(requestDto)
        .build();

    for (OfficeCreationChainPart chainPart : officeCreationChainParts) {
      chainPart.process(processDto);
    }

    return new OfficeCreationResponseDto(processDto.getOffice().getOfficeId());
  }

  /**
   * Получает офисы по запросу города
   *
   * @return DTO офисов в городе
   */

  @Override
  @Transactional(readOnly = true)
  public List<OfficeDto> findByCityIgnoreCase(String cityName) {

    List<Office> offices = infoOfficeRepository.findByCityNameIgnoreCase(cityName);
    if (CollectionUtils.isEmpty(offices)) {
      throw new OfficeNotFoundException(
          MessageFormat.format(EXCEPTION_MESSAGE_PATTERN, ExceptionMessage.OFFICES_NOT_FOUND,
              cityName));
    };

    return officeMapper.toDtoList(offices);
  }


  /**
   * Обновляет офис по ID
   */

  @Override
  public UpdateOfficeResponseDto updateOffice(UUID officeId, UpdateOfficeDto officeDto) {
    Office existingOffice = infoOfficeRepository.findById(officeId)
        .orElseThrow(() -> new OfficeNotFoundException(
            MessageFormat.format(EXCEPTION_MESSAGE_PATTERN, ExceptionMessage.OFFICE_NOT_FOUND_BY_ID,
                officeId.toString())));

    Office updatedOffice = officeMapper.updateOfficeDtoToOffice(officeDto, existingOffice);

        /*
           Этот метод обновляет связанные данные города (City) внутри объекта офиса (Office),
           если данные для обновления города (updateCityDto) присутствуют.
           Если данные отсутствуют (null), то обновление города пропускается.
         */

    Optional.ofNullable(officeDto.updateCityDto())
        .ifPresent(updateCityDto -> {
          City city = officeMapper.updateCityDtoToCity(updateCityDto);
          city = infoCityRepository.save(city);
          updatedOffice.setCity(city);
        });

    return new UpdateOfficeResponseDto(infoOfficeRepository.save(updatedOffice).getOfficeId());
  }

  /**
   * Метод для получения офиса по его уникальному идентификатору.
   *
   * @param id уникальный идентификатор офиса, который необходимо получить
   * @return {@link Optional}, содержащий {@link OfficeInfoResponseDto}, если офис найден, или
   * пустой {@link Optional}, если офис с заданным идентификатором не существует
   */
  @Override
  @Transactional(readOnly = true)
  public OfficeInfoResponseDto getOfficeById(UUID id) {
    Optional<Office> officeById = infoOfficeRepository.findById(id);
    return officeById.map(officeMapper::toOfficeInfoDto)
        .orElseThrow(() -> new OfficeNotFoundException(
            MessageFormat.format(EXCEPTION_MESSAGE_PATTERN, ExceptionMessage.OFFICE_NOT_FOUND_BY_ID,
                id.toString())));
  }

  /**
   * Метод для получения офиса по его уникальному идентификатору.
   *
   * @param id уникальный идентификатор офиса, который необходимо получить
   * @return {@link Optional}, содержащий URL фото офиса {@link OfficePhotoResponseDto}, если офис с
   * фото найден, или пустой {@link Optional}, если фото офиса с заданным идентификатором не
   * существует
   */
  @Override
  @Transactional(readOnly = true)
  public OfficePhotoResponseDto getOfficePhotoById(UUID id) {
    Optional<Office> officeById = infoOfficeRepository.findById(id);
    OfficePhotoResponseDto dto = officeById.map(officeMapper::toOfficePhotoResponseDto)
        .orElseThrow(() -> new OfficeNotFoundException(
            MessageFormat.format(EXCEPTION_MESSAGE_PATTERN, ExceptionMessage.OFFICE_NOT_FOUND_BY_ID,
                id.toString())));

    if (dto.photoUrl() == null) {
      throw new PhotoNotFoundException(
          MessageFormat.format(EXCEPTION_MESSAGE_PATTERN, ExceptionMessage.OFFICE_PHOTO_NOT_FOUND,
              id.toString()));
    }
    return dto;
  }

  /**
   * Удаляет офис по его идентификатору.
   *
   * @param officeId Идентификатор офиса, который нужно удалить.
   * @return Ответ, содержащий информацию об удалении офиса.
   * @throws OfficeNotFoundException Если офис с указанным идентификатором не найден.
   */
  @Override
  public DeleteOfficeResponseDto deleteOfficeById(String officeId) {
    UUID id = UUID.fromString(officeId);
    infoOfficeRepository.deleteById(infoOfficeRepository.findById(id).orElseThrow(
            () -> new OfficeNotFoundException(
                MessageFormat.format(EXCEPTION_MESSAGE_PATTERN, ExceptionMessage.OFFICE_NOT_FOUND_BY_ID,
                    id.toString()))).getOfficeId());
    return new DeleteOfficeResponseDto(id,
        "Офис с указанным идентификатором был успешно удален из системы.");
  }
}

