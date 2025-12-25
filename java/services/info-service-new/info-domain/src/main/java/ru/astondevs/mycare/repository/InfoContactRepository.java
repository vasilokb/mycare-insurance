package ru.astondevs.mycare.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;
import ru.astondevs.mycare.model.entity.Contact;

import java.util.UUID;

@Repository
public interface InfoContactRepository extends JpaRepository<Contact, UUID> {
}
