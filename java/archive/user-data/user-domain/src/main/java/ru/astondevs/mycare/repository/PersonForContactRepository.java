package ru.astondevs.mycare.repository;

import java.util.UUID;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Modifying;
import org.springframework.data.jpa.repository.Query;
import org.springframework.transaction.annotation.Transactional;
import ru.astondevs.mycare.dto.person.PersonForContactUpdateDto;
import ru.astondevs.mycare.model.entity.PersonForContact;

public interface PersonForContactRepository extends JpaRepository<PersonForContact, UUID> {

    @Modifying
    @Transactional
    @Query("""
            UPDATE PersonForContact p
            SET p.firstName = :#{#dto.firstName},
                p.lastName = :#{#dto.lastName},
                p.middleName = :#{#dto.middleName},
                p.position = :#{#dto.position},
                p.registrationDate = :#{#dto.registrationDate},
                p.isSigningAllowed = :#{#dto.isSigningAllowed},
                p.isBlocked = :#{#dto.isBlocked},
                p.series = :#{#dto.series},
                p.number = :#{#dto.number},
                p.issuedBy = :#{#dto.issuedBy},
                p.issueDate = :#{#dto.issueDate},
                p.validUntil = :#{#dto.validUntil},
                p.birthday = :#{#dto.birthday}
            WHERE p.company.companyId = :companyId
            """)
    int updatePersonForContact(UUID companyId, PersonForContactUpdateDto dto);

    @Modifying
    @Transactional
    @Query(value = """
            INSERT INTO person_for_contact (first_name,
                                            last_name,
                                            middle_name,
                                            position,
                                            registration_date,
                                            is_signing_allowed,
                                            is_blocked, series,
                                            number, issued_by,
                                            issue_date,
                                            valid_until,
                                            birthday,
                                            company_id)
            VALUES (:#{#dto.firstName},
                    :#{#dto.lastName},
                    :#{#dto.middleName},
                    :#{#dto.position},
                    :#{#dto.registrationDate},
                    :#{#dto.isSigningAllowed},
                    :#{#dto.isBlocked},
                    :#{#dto.series},
                    :#{#dto.number},
                    :#{#dto.issuedBy},
                    :#{#dto.issueDate},
                    :#{#dto.validUntil},
                    :#{#dto.birthday},
                    :companyId)
            """, nativeQuery = true)
    void createPersonForContact(UUID companyId, PersonForContactUpdateDto dto);
}
