package ru.astondevs.mycare.repository;

import java.util.List;
import java.util.UUID;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Modifying;
import org.springframework.data.jpa.repository.Query;
import org.springframework.transaction.annotation.Propagation;
import org.springframework.transaction.annotation.Transactional;
import ru.astondevs.mycare.dto.IndividualHouseProcedureDto;
import ru.astondevs.mycare.dto.PropertyInsuranceSaveDto;
import ru.astondevs.mycare.model.entity.PropertyInsurance;
import ru.astondevs.mycare.model.enums.PropertyType;

public interface PropertyInsuranceRepository extends JpaRepository<PropertyInsurance, UUID> {

    List<PropertyInsurance> findAllByIndividualId(UUID individualId);

    @Transactional
    @Query(value = """
        INSERT INTO property_service.property_insurance (property_id,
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
          RETURNING property_insurance_id
        """, nativeQuery = true)
    UUID savePropertyInsurance(PropertyInsuranceSaveDto dto);

    @Transactional(propagation = Propagation.REQUIRES_NEW)
    @Modifying(clearAutomatically = true)
    @Query(value = """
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
        """, nativeQuery = true)
    void executeIndividualHouseProcedure(IndividualHouseProcedureDto dto);

    List<PropertyInsurance> findByIndividualId(UUID individualId);

    /**
     * Метод для получение списка заявок на страхование имущества ФЛ по id пользователя и типу
     * недвижимости.
     *
     * @param individualId id пользователя
     * @param propertyType тип недвижимости
     * @return {@link PropertyInsurance} список заявок
     */
    List<PropertyInsurance> findByIndividualIdAndPropertyIdPropertyType(
        UUID individualId, PropertyType propertyType);
}
