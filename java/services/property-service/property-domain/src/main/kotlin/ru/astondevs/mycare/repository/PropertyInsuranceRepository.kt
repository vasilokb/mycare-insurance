package ru.astondevs.mycare.repository

import org.springframework.data.jpa.repository.JpaRepository
import org.springframework.data.jpa.repository.Modifying
import org.springframework.data.jpa.repository.Query
import org.springframework.transaction.annotation.Propagation
import org.springframework.transaction.annotation.Transactional
import ru.astondevs.mycare.dto.IndividualHouseProcedureDto
import ru.astondevs.mycare.dto.PropertyInsuranceSaveDto
import ru.astondevs.mycare.model.entity.PropertyInsurance
import ru.astondevs.mycare.model.enums.PropertyType
import java.util.*

interface PropertyInsuranceRepository : JpaRepository<PropertyInsurance, UUID> {
    fun findAllByIndividualId(individualId: UUID): List<PropertyInsurance>

    @Modifying
    @Transactional
    @Query(
        value =
        """INSERT INTO property_service.property_insurance (property_id,
                             property_type_id,
                             payment_sum,
                             insurance_status,
                             payment_frequency,
                             parent_insurance_id,
                             end_date,
                             start_date,
                             creation_date,
                             cost,
                             individual_id,
                             address_id)
             VALUES (:#{#dto.propertyId()},
                     :#{#dto.propertyTypeId()},
                     :#{#dto.paymentSum()},
                     CAST(:#{#dto.insuranceStatus().name()} AS insurancestatus),
                     CAST(:#{#dto.paymentFrequency().name()} AS paymentfrequency),
                     :#{#dto.parentInsuranceId()},
                     :#{#dto.endDate()},
                     :#{#dto.startDate()},
                     NOW(),
                     :#{#dto.cost()},
                     :#{#dto.individualId()},
                     :#{#dto.adressId()})
          RETURNING property_insurance_id""", nativeQuery = true
    )
    fun savePropertyInsurance(dto: PropertyInsuranceSaveDto): UUID

    @Transactional(propagation = Propagation.REQUIRES_NEW)
    @Modifying(clearAutomatically = true)
    @Query(
        value = """
        CALL property_service.individual_house_application(
                :#{#dto.country()},
                :#{#dto.region()},
                :#{#dto.district()},
                :#{#dto.city()},
                :#{#dto.street()},
                :#{#dto.houseNumber()},
                :#{#dto.buildNumber()},
                :#{#dto.houseType().name()},
                CAST(:#{#dto.yearBuildHouse()} AS INT),
                :#{#dto.geography().name()},
                :#{#dto.program().name()},
                :#{#dto.cost()},
                :#{#dto.individualId().toString()},
                :#{#dto.startDate()},
                :#{#dto.endDate()},
                :#{#dto.sumInsured()},
                :#{#dto.paymentSum()}
            );
        
        """, nativeQuery = true
    )
    fun executeIndividualHouseProcedure(dto: IndividualHouseProcedureDto)

    fun findByIndividualId(individualId: UUID): List<PropertyInsurance>

    /**
     * Метод для получение списка заявок на страхование имущества ФЛ по id пользователя и типу
     * недвижимости.
     *
     * @param individualId id пользователя
     * @param propertyType тип недвижимости
     * @return [PropertyInsurance] список заявок
     */
    fun findByIndividualIdAndPropertyIdPropertyType(
        individualId: UUID, propertyType: PropertyType
    ): List<PropertyInsurance>
}
