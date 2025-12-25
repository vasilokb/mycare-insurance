package ru.astondevs.mycare.model.projection;


import java.util.UUID;
import org.springframework.beans.factory.annotation.Value;

/**
 * Spring Data Projection для выгрузки данных по адресу. Для детальной информации по ЮЛ.
 *
 * @author Ivan Sakharov
 * @since 10/21/2025
 */

public interface AddressProjection {

    UUID getId();

    String getCountry();

    String getDistrict();

    String getCity();

    String getStreet();

    @Value("#{target.houseNumber}")
    String getHouseNumber();

    @Value("#{target.buildingNumber}")
    String getBuildingNumber();

}
