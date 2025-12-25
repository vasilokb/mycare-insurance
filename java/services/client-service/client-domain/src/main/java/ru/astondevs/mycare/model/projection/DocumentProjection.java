package ru.astondevs.mycare.model.projection;


import java.time.LocalDateTime;
import java.util.UUID;
import org.springframework.beans.factory.annotation.Value;

/**
 * Spring Data Projection для выгрузки данных по документам. Для детальной информации по ЮЛ.
 *
 * @author Ivan Sakharov
 * @since 10/21/2025
 */

public interface DocumentProjection {

    UUID getId();

    String getName();

    String getNumber();

    @Value("#{target.registrationDate}")
    LocalDateTime getRegistrationDate();

    @Value("#{target.expiredAt}")
    LocalDateTime getExpiredAt();
}

