package ru.astondevs.mycare.repository;

import java.util.UUID;
import org.springframework.data.repository.reactive.ReactiveCrudRepository;
import ru.astondevs.mycare.model.entity.Block;

public interface BlockRepository extends ReactiveCrudRepository<Block, UUID> {

}
