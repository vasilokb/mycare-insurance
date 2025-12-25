package ru.astondevs.mycare.repository;


import java.util.UUID;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.JpaSpecificationExecutor;
import ru.astondevs.mycare.model.entity.Block;

/**
 * Репозиторий для взаимодействия с
 * {@linkplain Block , содержащей информацию о блокировках и разблокировках пользователей
 */
public interface InfoBlockRepository extends JpaRepository<Block, UUID>,
    JpaSpecificationExecutor<Block> {

}
