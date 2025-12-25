package ru.astondevs.mycare.repository;

import java.util.Optional;
import java.util.UUID;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Modifying;
import org.springframework.data.jpa.repository.Query;
import org.springframework.transaction.annotation.Transactional;
import ru.astondevs.mycare.dto.phone.PhoneAddDto;
import ru.astondevs.mycare.dto.phone.PhoneDto;
import ru.astondevs.mycare.model.entity.Company;
import ru.astondevs.mycare.model.entity.Phone;

public interface PhoneRepository extends JpaRepository<Phone, UUID> {

    Optional<Phone> findByCompany(Company company);

    @Modifying
    @Transactional
    @Query(value = """
            INSERT INTO phone (type, 
                               phone, 
                               company_id)
            VALUES (CAST(:#{#dto.type.toString()} AS phonetype), 
                    :#{#dto.phone},
                    :companyId)
            """, nativeQuery = true)
    void createPhone(UUID companyId, PhoneDto dto);

    @Transactional
    @Query(value = """
            INSERT INTO phone (type,
                               phone,
                               client_id)
            VALUES (CAST(:#{#dto.type.toString()} AS phonetype),
                    :#{#dto.phone},
                    :#{#dto.clientId})
            RETURNING phone_id
            """, nativeQuery = true)
    UUID createPhoneToClient(PhoneAddDto dto);
}
