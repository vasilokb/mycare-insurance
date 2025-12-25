package ru.astondevs.mycare.mapper;


import java.util.List;
import org.mapstruct.Mapper;
import org.mapstruct.Mapping;
import ru.astondevs.mycare.dto.request.BlockRequestDto;
import ru.astondevs.mycare.dto.response.BlockResponseCreatedDto;
import ru.astondevs.mycare.dto.response.BlockResponseDto;
import ru.astondevs.mycare.model.entity.Block;

/**
 * Преобразование {@link Block} в {@link BlockResponseDto} для вывода списка блокировок
 */
@Mapper(componentModel = "spring")

public interface BlockMapper {

    @Mapping(target = "shortName", source = "feedback.shortName")
    @Mapping(target = "insuranceSpecialistId", source = "moderator.insuranceSpecialistId")
    @Mapping(target = "feedbackId", source = "feedback.feedbackId")
    @Mapping(target = "isIndividual", source = "feedback.isIndividual")
    @Mapping(target = "text", source = "feedback.text")
    @Mapping(target = "rating", source = "feedback.rating")
    @Mapping(target = "startDatetime", source = "feedback.startDatetime")
    BlockResponseDto toBlockResponseDto(Block block);

    List<BlockResponseDto> toBlockDtoList(List<Block> blocks);

    Block dtoToEntity(BlockRequestDto dto);

    BlockResponseCreatedDto toBlockResponseCreatedDto(Block block);

}
