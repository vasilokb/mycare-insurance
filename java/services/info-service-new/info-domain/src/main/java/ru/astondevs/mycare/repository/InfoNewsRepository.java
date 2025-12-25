package ru.astondevs.mycare.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.JpaSpecificationExecutor;
import org.springframework.data.jpa.repository.Query;
import ru.astondevs.mycare.model.entity.News;

import java.util.List;
import java.util.UUID;

/**
 * Репозиторий для взаимодействия с  {@linkplain News , содержащей информацию о новостях компании}
 *
 */

public interface InfoNewsRepository extends JpaRepository<News, UUID>,
    JpaSpecificationExecutor<News> {
    @Query("SELECT n FROM News n ORDER BY n.publicationDateTime DESC LIMIT 2")
    List<News> getTwoLatestNews();

}
