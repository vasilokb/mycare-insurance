package ru.astondevs.mycare.repository

import org.assertj.core.api.Assertions.assertThat
import org.junit.Test
import org.junit.jupiter.api.Assertions
import org.junit.jupiter.api.DisplayName
import org.springframework.beans.factory.annotation.Autowired
import ru.astondevs.mycare.config.TestContainersConfig
import ru.astondevs.mycare.model.entity.Address
import ru.astondevs.mycare.model.entity.Agreement
import ru.astondevs.mycare.model.entity.Property
import ru.astondevs.mycare.model.entity.PropertyInsurance
import ru.astondevs.mycare.util.ConstraintUtil
import ru.astondevs.mycare.util.ObjectMapperUtils
import java.util.Optional
import java.util.UUID

class PropertyInsuranceRepositoryTest : TestContainersConfig() {
    @Autowired
    private lateinit var repository: PropertyInsuranceRepository

    @Test
    @DisplayName("Should get TravelInsurance by existed Id")
    fun findByIdPropertyInsuranceSuccessfully() {
        val existedId: UUID = ConstraintUtil.INSURANCE_ID
        val optionalFound: Optional<PropertyInsurance?> = repository.findById(existedId)
        assertThat<PropertyInsurance?>(optionalFound).isPresent()
    }

    @Test
    @DisplayName("Should get empty optional by not existed Id")
    fun findByIdPropertyInsuranceNotFound() {
        val optionalFound: Optional<PropertyInsurance?> = repository.findById(
            ConstraintUtil.INSURANCE_ID_FAKE
        )
        assertThat<PropertyInsurance?>(optionalFound).isNotPresent()
    }

    @Test
    @DisplayName("Deleting a non-existent PropertyInsurance")
    fun deletePropertyInsuranceNotExisting() {
        Assertions.assertDoesNotThrow {
            repository.deleteById(
                ConstraintUtil.INSURANCE_ID
            )
        }
    }

    @Test
    @DisplayName("Should successfully save PropertyInsurance using JSON data")
    fun shouldSavePropertyInsuranceSuccessfully() {
        componentsForFilling()

        val insurance: PropertyInsurance = ObjectMapperUtils
            .getObject("propertyInsurance.json", PropertyInsurance::class.java)

        val savedInsurance: PropertyInsurance = repository.save<PropertyInsurance>(insurance)

        Assertions.assertNotNull(savedInsurance.propertyInsuranceId)
        Assertions.assertNotNull(savedInsurance.creationDate)
        assertThat(savedInsurance)
            .usingRecursiveComparison().isEqualTo(insurance)
    }

    @Test
    @DisplayName("Should successfully delete existing PropertyInsurance by UUID")
    fun deletePropertyInsuranceSuccessfully() {
        componentsForFilling()

        val insurance: PropertyInsurance = ObjectMapperUtils
            .getObject("propertyInsurance.json", PropertyInsurance::class.java)

        val savedInsurance: PropertyInsurance = repository.save<PropertyInsurance>(insurance)
        val insuranceId: UUID? = savedInsurance.propertyInsuranceId

        val foundBeforeDelete: Optional<PropertyInsurance?> = repository.findById(
            insuranceId!!
        )
        assertThat<PropertyInsurance?>(foundBeforeDelete)
            .isPresent()

        repository.deleteById(insuranceId)

        val foundAfterDelete: Optional<PropertyInsurance?> = repository.findById(
            insuranceId
        )
        assertThat<PropertyInsurance?>(foundAfterDelete)
            .isNotPresent()
    }

    companion object {
        private fun componentsForFilling() {
            val address = Address()
            address.addressId = ConstraintUtil.ADDRESS_ID

            val agreement = Agreement()
            agreement.propertyAgreementId = ConstraintUtil.PROPERTY_AGREEMENT_ID

            val property = Property()
            property.propertyId = ConstraintUtil.PROPERTY_ID
        }
    }
}