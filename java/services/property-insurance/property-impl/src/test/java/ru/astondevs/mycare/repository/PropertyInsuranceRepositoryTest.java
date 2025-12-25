package ru.astondevs.mycare.repository;

import java.util.Optional;
import java.util.UUID;
import lombok.SneakyThrows;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import ru.astondevs.mycare.config.TestContainersConfig;
import ru.astondevs.mycare.model.entity.Address;
import ru.astondevs.mycare.model.entity.Agreement;
import ru.astondevs.mycare.model.entity.Property;
import ru.astondevs.mycare.model.entity.PropertyInsurance;
import ru.astondevs.mycare.util.ConstUtil;
import ru.astondevs.mycare.util.ObjectMapperUtils;

import static org.assertj.core.api.Assertions.assertThat;
import static org.junit.jupiter.api.Assertions.assertDoesNotThrow;
import static org.junit.jupiter.api.Assertions.assertNotNull;


public class PropertyInsuranceRepositoryTest extends TestContainersConfig {

    @Autowired
    private PropertyInsuranceRepository repository;

    @Test
    @DisplayName("Should get TravelInsurance by existed Id")
    void findByIdPropertyInsuranceSuccessfully() {
        UUID existedId = ConstUtil.INSURANCE_ID;
        Optional<PropertyInsurance> optionalFound = repository.findById(existedId);
        assertThat(optionalFound).isPresent();
    }

    @Test
    @DisplayName("Should get empty optional by not existed Id")
    void findByIdPropertyInsuranceNotFound() {
        Optional<PropertyInsurance> optionalFound = repository.findById(
            ConstUtil.INSURANCE_ID_FAKE);
        assertThat(optionalFound).isNotPresent();
    }

    @Test
    @DisplayName("Deleting a non-existent PropertyInsurance")
    void deletePropertyInsuranceNotExisting() {
        assertDoesNotThrow(() -> repository.deleteById(ConstUtil.INSURANCE_ID));
    }

    @Test
    @SneakyThrows
    @DisplayName("Should successfully save PropertyInsurance using JSON data")
    void shouldSavePropertyInsuranceSuccessfully() {

        componentsForFilling();

        PropertyInsurance insurance = ObjectMapperUtils
            .getObject("propertyInsurance.json", PropertyInsurance.class);

        PropertyInsurance savedInsurance = repository.save(insurance);

        assertNotNull(savedInsurance.getPropertyInsuranceId());
        assertNotNull(savedInsurance.getCreationDate());
        assertThat(savedInsurance).usingRecursiveComparison().isEqualTo(insurance);
    }

    @Test
    @SneakyThrows
    @DisplayName("Should successfully delete existing PropertyInsurance by UUID")
    void deletePropertyInsuranceSuccessfully()  {

        componentsForFilling();

        PropertyInsurance insurance = ObjectMapperUtils
            .getObject("propertyInsurance.json", PropertyInsurance.class);

        PropertyInsurance savedInsurance = repository.save(insurance);
        UUID insuranceId = savedInsurance.getPropertyInsuranceId();

        Optional<PropertyInsurance> foundBeforeDelete = repository.findById(insuranceId);
        assertThat(foundBeforeDelete).isPresent();

        repository.deleteById(insuranceId);

        Optional<PropertyInsurance> foundAfterDelete = repository.findById(insuranceId);
        assertThat(foundAfterDelete).isNotPresent();
    }

    private static void componentsForFilling() {
        Address address = new Address();
        address.setAddressId(ConstUtil.ADDRESS_ID);

        Agreement agreement = new Agreement();
        agreement.setPropertyAgreementId(ConstUtil.PROPERTY_AGREEMENT_ID);

        Property property = new Property();
        property.setPropertyId(ConstUtil.PROPERTY_ID);
    }
}