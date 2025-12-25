package ru.astondevs.mycare.model.projection;


import java.util.UUID;
import org.springframework.beans.factory.annotation.Value;
import ru.astondevs.mycare.model.enums.ClientStatus;

/**
 * Spring Data Projection для выгрузки данных по сотруднику компании. Для детальной информации по
 * ЮЛ.
 *
 * @author Ivan Sakharov
 * @since 10/21/2025
 */

public interface EmployeeProjection {

    UUID getId();

    String getFirstName();

    String getMiddleName();

    String getLastName();

    @Value("#{target.jobTitle}")
    String getJobTitle();

    String getEmail();

    String getPhone();

    ClientStatus getStatus();


}
