package ru.astondevs.mycare.repository;

import java.util.UUID;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Modifying;
import org.springframework.data.jpa.repository.Query;
import org.springframework.transaction.annotation.Transactional;
import ru.astondevs.mycare.dto.company.CompanyPatchDto;
import ru.astondevs.mycare.dto.company.CompanyUpdateDto;
import ru.astondevs.mycare.model.entity.Company;

public interface CompanyRepository extends JpaRepository<Company, UUID> {

    @Modifying
    @Transactional
    @Query("""
        UPDATE Company c
        SET
            c.fullName = :#{#dto.fullName},
            c.shortName = :#{#dto.shortName},
            c.inn = :#{#dto.inn},
            c.ogrn = :#{#dto.ogrn},
            c.kpp = :#{#dto.kpp},
            c.bank = :#{#dto.bank},
            c.paymentAccount = :#{#dto.paymentAccount},
            c.registrationDate = :#{#dto.registrationDate},
            c.isFeedbackAllowed = :#{#dto.isFeedbackAllowed}
        WHERE c.companyId = :companyId
        """)
    int updateCompany(UUID companyId, CompanyUpdateDto dto);

    @Modifying
    @Transactional
    @Query("""
        UPDATE Company c
           SET c.fullName = :#{#dto.fullName},
               c.shortName = :#{#dto.shortName},
               c.inn = :#{#dto.inn},
               c.ogrn = :#{#dto.ogrn},
               c.kpp = :#{#dto.kpp},
               c.bank = :#{#dto.bank},
               c.paymentAccount = :#{#dto.paymentAccount}
         WHERE c.companyId = :companyId
        """)
    int updateForPatch(UUID companyId, CompanyPatchDto dto);
}
