package ru.astondevs.mycare.repository;

import java.util.UUID;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Modifying;
import org.springframework.data.jpa.repository.Query;
import org.springframework.transaction.annotation.Transactional;
import ru.astondevs.mycare.dto.authority.AuthorityUpdateDto;
import ru.astondevs.mycare.model.entity.Authority;

public interface AuthorityRepository extends JpaRepository<Authority, UUID> {

    @Modifying
    @Transactional
    @Query("""
        UPDATE Authority a
           SET a.type = :#{#dto.type},
               a.number = :#{#dto.number()},
               a.startDate = :#{#dto.startDate()},
               a.expirationDate = :#{#dto.expirationDate()}
         WHERE a.authorityId = (SELECT a.authorityId
                                  FROM Company c
                                  JOIN PersonForContact pfc
                                    ON c.companyId = pfc.company.companyId
                                  JOIN Authority a
                                    ON pfc = a.personForContact
                                 WHERE c.companyId = :companyId)
        """)
    int updateAuthority(UUID companyId, AuthorityUpdateDto dto);
}
