package ru.astondevs.mycare.service;

import java.util.List;
import java.util.Optional;
import java.util.UUID;
import ru.astondevs.mycare.dto.request.OfficeCreationRequestDto;
import ru.astondevs.mycare.dto.request.UpdateOfficeDto;
import ru.astondevs.mycare.dto.response.DeleteOfficeResponseDto;
import ru.astondevs.mycare.dto.response.OfficeCreationResponseDto;
import ru.astondevs.mycare.dto.response.OfficeDto;
import ru.astondevs.mycare.dto.response.OfficeInfoResponseDto;
import ru.astondevs.mycare.dto.response.OfficePhotoResponseDto;
import ru.astondevs.mycare.dto.response.UpdateOfficeResponseDto;
import ru.astondevs.mycare.model.entity.Office;

/**
 * Сервис для работы с {@linkplain Office}
 *
 * @author Zolin Egor
 */
public interface InfoOfficeService {

  /**
   * Получение всех офисов
   *
   * @return список офисов
   */
  List<OfficeInfoResponseDto> getAllOffices();

  /**
   * Метод для создания офиса
   *
   * @param requestDto DTO, хранящее в себе информацию из тела запроса на создание офиса.
   * @return OfficeCreationResponseDto DTO, содержащий ID созданного офиса
   */
  OfficeCreationResponseDto createOffice(OfficeCreationRequestDto requestDto);

  UpdateOfficeResponseDto updateOffice(UUID officeId, UpdateOfficeDto officeDto);

  /**
   * Получение офисов по городам
   *
   * @return список офисов по городам
   */

  List<OfficeDto> findByCityIgnoreCase(String city);

  /**
   * Метод для получения офиса по его уникальному идентификатору.
   *
   * @param id уникальный идентификатор офиса, который необходимо получить
   * @return {@link Optional}, содержащий {@link OfficeInfoResponseDto}, если офис найден, или
   * пустой {@link Optional}, если офис с заданным идентификатором не существует
   */
  OfficeInfoResponseDto getOfficeById(UUID id);

  /**
   * Метод для получения офиса по его уникальному идентификатору.
   *
   * @param id уникальный идентификатор офиса, который необходимо получить
   * @return {@link Optional}, содержащий URL фото офиса {@link OfficePhotoResponseDto}, если офис с
   * фото найден, или пустой {@link Optional}, если фото офиса с заданным идентификатором не
   * существует
   */
  OfficePhotoResponseDto getOfficePhotoById(UUID id);


  /**
   * Удаляет офис по его идентификатору.
   *
   * @param officeId Идентификатор офиса, который нужно удалить.
   * @return Ответ, содержащий информацию об удалении офиса.
   */
  DeleteOfficeResponseDto deleteOfficeById(String officeId);

}
