package ru.astondevs.mycare.model.projection;


import java.time.LocalDate;
import java.util.UUID;
import org.springframework.beans.factory.annotation.Value;
import ru.astondevs.mycare.model.enums.Gender;

/**
 * Spring Data Projection для выгрузки паспорта клиента. Для детальной информации по ЮЛ.
 *
 * @author Ivan Sakharov
 * @since 10/21/2025
 */

public interface RepresentativeBioAndPassportProjection {

    /**
     * id из таблицы representative
     **/
    UUID getId();

    /**
     * Данные из таблицы clients
     **/
    String getFirstName();

    String getMiddleName();

    String getLastName();

    LocalDate getBirthDate();

    Gender getGender();

    String getEmail();

    String getPhone();

    /**
     * Данные из таблицы clients_passports
     **/
    String getSeries();

    String getNumber();

    @Value("#{target.issueDate}")
    LocalDate getIssueDate();

    @Value("#{target.departmentCode}")
    String getDepartmentCode();

    String getDepartment();

}
