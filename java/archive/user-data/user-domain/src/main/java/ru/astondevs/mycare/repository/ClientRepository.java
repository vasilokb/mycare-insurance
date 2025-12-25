package ru.astondevs.mycare.repository;

import java.util.List;
import org.springframework.data.jpa.repository.JpaRepository;
import ru.astondevs.mycare.model.entity.Client;
import java.util.UUID;

public interface ClientRepository extends JpaRepository<Client, UUID> {

    List<Client> findAllByClientIdIn(List<UUID> clientId);
}
