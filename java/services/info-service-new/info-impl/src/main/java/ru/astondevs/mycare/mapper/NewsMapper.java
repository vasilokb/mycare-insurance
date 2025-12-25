package ru.astondevs.mycare.mapper;

import org.mapstruct.Mapper;
import org.mapstruct.Mapping;
import ru.astondevs.mycare.dto.request.NewsCreateRequestDto;
import ru.astondevs.mycare.dto.response.NewsDto;
import ru.astondevs.mycare.model.entity.News;

import java.util.List;

/**
 * Класс маппинга для преобразования {@link News} списка новостей
 */
@Mapper(componentModel = "spring")
public interface NewsMapper {

    NewsDto toNewsDto(News news);

    List<NewsDto> toNewsDto(List<News> news);

    /**
     * Mapper для преобразования {@link NewsCreateRequestDto} в {@link News}
     *
     * @param newsCreateRequestDto Dto для создания новости.
     * @return Entity {@link News}
     */
    @Mapping(target = "updateDateTime", ignore = true)
    @Mapping(target = "newsId", ignore = true)
    @Mapping(target = "moderator.insuranceSpecialistId", source = "insuranceSpecialistId")
    News toCreateNewsEntity(NewsCreateRequestDto newsCreateRequestDto);
}
