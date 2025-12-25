package ru.astondevs.mycare.mapper;

import org.mapstruct.BeanMapping;
import org.mapstruct.Mapper;
import org.mapstruct.Mapping;
import org.mapstruct.MappingTarget;
import org.mapstruct.Named;
import org.mapstruct.NullValuePropertyMappingStrategy;
import ru.astondevs.mycare.dto.user.request.ChangeProfileRequestDto;
import ru.astondevs.mycare.dto.user.response.CompanyDto;
import ru.astondevs.mycare.dto.user.response.EmployeeDto;
import ru.astondevs.mycare.dto.auth.request.RegisterCompanyUserRequestDto;
import ru.astondevs.mycare.dto.auth.request.RegisterEmployeeRequestDto;
import ru.astondevs.mycare.dto.auth.request.RegisterIndividualUserRequestDto;
import ru.astondevs.mycare.dto.auth.response.UserInfoResponseDto;
import ru.astondevs.mycare.dto.user.response.IndividualDto;
import ru.astondevs.mycare.dto.UserBlockMessage;
import ru.astondevs.mycare.model.entity.Company;
import ru.astondevs.mycare.model.entity.Employee;
import ru.astondevs.mycare.model.entity.Individual;
import ru.astondevs.mycare.model.entity.User;
import ru.astondevs.mycare.model.enums.UserType;

/**
 * Маппер для базовой сущности {@link User}
 *
 * @author Mikhail Snikhovskii
 */
@Mapper(componentModel = "spring", uses = {DocumentMapper.class, PassportMapper.class}, imports = {UserType.class})
public interface UserMapper {

    IndividualDto individualToDto(Individual individual);

    @Mapping(expression = "java(UserType.INDIVIDUAL)", target = "userType")
    @Mapping(source = "gender", target = "gender")
    Individual dtoToIndividualEntity(RegisterIndividualUserRequestDto requestDto);

    @Mapping(expression = "java(UserType.INDIVIDUAL)", target = "userType")
    Individual dtoToIndividualEntity(UserInfoResponseDto requestDto);

    @Mapping(source = "companyName", target = "name")
    @Mapping(expression = "java(UserType.COMPANY)", target = "userType")
    Company dtoToCompanyEntity(RegisterCompanyUserRequestDto requestDto);


    CompanyDto companyToDto(Company company);

    EmployeeDto employeeToDto(Employee employee);

    Employee dtoToEmployeeEntity(RegisterEmployeeRequestDto requestDto);

    @Mapping(target = "name", source = ".", qualifiedByName = "getFullName")
    UserBlockMessage userToBlockMessageDto(User user);

    @Named("getFullName")
    default String getFullName(User user) {
        return user.getMiddleName() == null ? user.getFirstName(): user.getFirstName() + " " + user.getMiddleName();
    }

    @BeanMapping(nullValuePropertyMappingStrategy = NullValuePropertyMappingStrategy.IGNORE)
    void partiallyUpdateEntityFromDto(ChangeProfileRequestDto dto, @MappingTarget User entity);


}
