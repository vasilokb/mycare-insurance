package ru.astondevs.mycare.mapper;
import org.mapstruct.Mapper;
import ru.astondevs.mycare.model.dto.ModeratorDTO;
import ru.astondevs.mycare.model.entity.Moderator;

@Mapper(componentModel = "spring")
public interface ModeratorMapper {
    ModeratorDTO map(Moderator moderator);

    Moderator map(ModeratorDTO dto);
}
