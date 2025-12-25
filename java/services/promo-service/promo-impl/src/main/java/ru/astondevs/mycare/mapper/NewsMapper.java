package ru.astondevs.mycare.mapper;

import java.util.List;
import org.mapstruct.Mapper;
import org.mapstruct.Mapping;
import ru.astondevs.mycare.dto.request.NewsCreateRequestDto;
import ru.astondevs.mycare.dto.response.NewsDto;
import ru.astondevs.mycare.model.entity.News;

/**
 * Класс маппинга для преобразования {@link News} списка новостей
 */
@Mapper(componentModel = "spring")
public interface NewsMapper {

    @Mapping(target = "newsId", source = "newsId")
    @Mapping(target = "publicationDatetime", source = "publicationDatetime")
    NewsDto toNewsDto(News news);

    List<NewsDto> toNewsDto(List<News> news);

    @Mapping(target = "updateDatetime", ignore = true)
    @Mapping(target = "newsId", ignore = true)
    @Mapping(target = "insuranceSpecialistId", source = "insuranceSpecialistId")
    @Mapping(target = "publicationDatetime",source = "publicationDateTime")
    News toCreateNewsEntity(NewsCreateRequestDto newsCreateRequestDto);
}
