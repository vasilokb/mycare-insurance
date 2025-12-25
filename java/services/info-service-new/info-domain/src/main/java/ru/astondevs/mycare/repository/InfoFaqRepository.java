package ru.astondevs.mycare.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import ru.astondevs.mycare.model.entity.Faq;
import ru.astondevs.mycare.model.enums.FaqTagType;

import java.util.List;
import java.util.UUID;

public interface InfoFaqRepository extends JpaRepository<Faq, UUID> {
    List<Faq> findByTag(FaqTagType tag);
}
