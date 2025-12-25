package ru.astondevs.mycare.mapper;

import org.mapstruct.Mapper;
import org.mapstruct.Mapping;
import org.mapstruct.MappingTarget;
import ru.astondevs.mycare.dto.passport.request.PassportRequestDto;
import ru.astondevs.mycare.dto.passport.response.PassportResponseDto;
import ru.astondevs.mycare.model.entity.Passport;

@Mapper(componentModel = "spring")
public interface PassportMapper {

    Passport toEntity(PassportRequestDto dto);
    Passport toEntity(PassportResponseDto dto);

  PassportResponseDto toDto(Passport entity);

  @Mapping(target = "user", ignore = true)
  @Mapping(target = "id", ignore = true)
  void updatePassportFromDto(PassportRequestDto dto, @MappingTarget Passport passport);

    @Mapping(target = "id", ignore = true)
    @Mapping(target = "user", ignore = true)
    void updateFromDto(PassportRequestDto dto, @MappingTarget Passport entity);
}
