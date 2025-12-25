package ru.astondevs.mycare.model.projection;


import java.time.LocalDate;
import java.util.UUID;

/**
 * Spring Data Projection для выгрузки данных компании. Для детальной информации по ЮЛ
 *
 * @author Ivan Sakharov
 * @since 10/22/2025
 */

public interface DetailedCompanyInformationProjection {

    UUID getId();

    String getFullName();

    String getShortName();

    String getInn();

    String getOgrn();

    LocalDate getOgrnDate();

    String getKpp();
}
