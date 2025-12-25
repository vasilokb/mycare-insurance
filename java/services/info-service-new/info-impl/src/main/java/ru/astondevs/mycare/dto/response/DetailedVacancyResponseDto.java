package ru.astondevs.mycare.dto.response;

import io.swagger.v3.oas.annotations.media.Schema;
import java.math.BigDecimal;
import java.util.UUID;
import lombok.Builder;
import ru.astondevs.mycare.model.entity.Contact;
import ru.astondevs.mycare.model.entity.Vacancy;

/**
 * DTO для {@linkplain Vacancy InSr - 24 Просмотр подробной информации о вакансии компании по id}
 *
 * @author Trofimov Nikita
 */
@Builder
public record DetailedVacancyResponseDto(
    @Schema(description = "Id вакансии")
    UUID vacancyId,
    @Schema(description = "Краткое наименование должности")
    String title,
    @Schema(description = "Описание вакансии")
    String descriptionShort,
    @Schema(description = "Образование")
    String education,
    @Schema(description = "Опыт")
    String experience,
    @Schema(description = "Умения")
    String skills,
    @Schema(description = "Тип занятости")
    String employType,
    @Schema(description = "График работы")
    String scheduleWork,
    @Schema(description = "Место работы")
    PlaceWorkDto placeWork,
    @Schema(description = "Заработная плата")
    BigDecimal salary,
    @Schema(description = "Ответственный за вакансию")
    Contact contactName
) {

  /**
   * Вложенный DTO для передачи информации о месте работы
   *
   * @author Trofimov Nikita
   */
  @Builder
  public record PlaceWorkDto(
      @Schema(description = "Название офиса")
      String officeName,
      @Schema(description = "Город")
      String city,
      @Schema(description = "Улица")
      String street,
      @Schema(description = "Номер дома")
      String houseNumber,
      @Schema(description = "Номер корпуса/строения")
      String buildNumber
  ) {

  }
}