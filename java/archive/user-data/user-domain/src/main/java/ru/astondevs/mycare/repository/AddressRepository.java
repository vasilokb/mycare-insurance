package ru.astondevs.mycare.repository;

import java.util.List;
import java.util.Optional;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Modifying;
import org.springframework.data.jpa.repository.Query;
import org.springframework.transaction.annotation.Transactional;
import ru.astondevs.mycare.dto.address.AddressAddDto;
import ru.astondevs.mycare.dto.address.AddressForUpdateDto;
import ru.astondevs.mycare.dto.client.ClientAddressCreateDto;
import ru.astondevs.mycare.model.entity.Address;
import java.util.UUID;
import ru.astondevs.mycare.model.entity.Company;

public interface AddressRepository extends JpaRepository<Address, UUID> {

    Optional<Address> findByCompany(Company company);

    @Modifying
    @Transactional
    @Query(value = """
            INSERT INTO address (type,
                                 country, 
                                 region, 
                                 city, 
                                 district, 
                                 street, 
                                 house_number, 
                                 build_number, 
                                 office, 
                                 company_id)
            VALUES (CAST(:#{#dto.type.toString()} AS addresstype), 
                    :#{#dto.country},
                    :#{#dto.region},
                    :#{#dto.city},
                    :#{#dto.district},
                    :#{#dto.street},
                    :#{#dto.houseNumber},
                    :#{#dto.buildNumber},
                    :#{#dto.office},
                    :companyId)
            """, nativeQuery = true)
    void createAddress(UUID companyId, AddressAddDto dto);

    @Transactional
    @Query(value = """
            INSERT INTO address (client_id,
                                 type,
                                 country,
                                 region,
                                 district,
                                 city,
                                 street,
                                 house_number,
                                 build_number,
                                 apart_number)
                 VALUES (:#{#dto.clientId()},
                         CAST(:#{#dto.type.toString()} AS addresstype),
                         :#{#dto.country()},
                         :#{#dto.region()},
                         :#{#dto.district()},
                         :#{#dto.city()},
                         :#{#dto.street()},
                         :#{#dto.houseNumber()},
                         :#{#dto.buildNumber()},
                         :#{#dto.apartNumber()})
              RETURNING address_id
            """, nativeQuery = true)
    UUID createAddressForClient(ClientAddressCreateDto dto);

    @Modifying
    @Transactional
    @Query("""
        UPDATE Address a
           SET a.country = :#{#dto.country()},
               a.city = :#{#dto.city()},
               a.street = :#{#dto.street()},
               a.district = :#{#dto.district()},
               a.houseNumber = :#{#dto.houseNumber()},
               a.buildNumber = :#{#dto.buildNumber()},
               a.office = :#{#dto.office()},
               a.region = :#{#dto.region()}
         WHERE a.company.companyId = :companyId AND a.type = 'LEGAL'
        """)
    int updateLegalAddressForCompany(UUID companyId, AddressForUpdateDto dto);

    @Transactional(readOnly = true)
    @Query("SELECT a FROM Address a WHERE a.individual.id = :individualId")
    List<Address> findAddressByIndividualId(UUID individualId);
}
