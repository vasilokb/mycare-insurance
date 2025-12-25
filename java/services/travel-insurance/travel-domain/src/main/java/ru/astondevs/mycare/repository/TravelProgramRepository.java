package ru.astondevs.mycare.repository;

import java.util.UUID;
import org.springframework.data.jpa.repository.JpaRepository;
import ru.astondevs.mycare.model.entity.TravelProgram;

public interface TravelProgramRepository extends JpaRepository<TravelProgram, UUID> {

}
