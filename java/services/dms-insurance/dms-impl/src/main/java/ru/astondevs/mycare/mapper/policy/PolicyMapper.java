package ru.astondevs.mycare.mapper.policy;

import java.util.List;
import org.mapstruct.Mapper;
import org.mapstruct.Mapping;
import org.mapstruct.ReportingPolicy;
import ru.astondevs.mycare.dto.policy.request.CreatePolicyRequest;
import ru.astondevs.mycare.dto.policy.response.PolicyResponse;
import ru.astondevs.mycare.models.entity.Policy;


/**
 * Маппер для преобразования между DTO и Entity {@link Policy}.
 *
 * @author Mikhail Ermakov
 * @since 1.0.0
 */
@Mapper(componentModel = "spring", unmappedTargetPolicy = ReportingPolicy.IGNORE)
public interface PolicyMapper {

    /**
     * Преобразует DTO для создания в сущность {@link Policy}.
     * <p>
     * Игнорирует поля, которые должны быть установлены бизнес-логикой (статус) или JPA (ID,
     * createdAt, updatedAt, version).
     *
     * @param request DTO с данными для создания.
     * @return Новая, частично заполненная сущность {@link Policy}.
     */
    @Mapping(target = "insuranceContract.insuranceContractId",
        source = "insuranceContractId")
    @Mapping(target = "policyId", ignore = true)
    @Mapping(target = "status", ignore = true)
    @Mapping(target = "startDate", ignore = true)
    @Mapping(target = "endDate", ignore = true)
    @Mapping(target = "updatedAt", ignore = true)
    @Mapping(target = "version", ignore = true)
    Policy toEntity(CreatePolicyRequest request);

    /**
     * Преобразует сущность в Dto.
     *
     * @param policy Сущность для преобразования.
     * @return DTO {@link PolicyResponse}, заполненная данными из сущности.
     */
    @Mapping(target = "dmsType", source = "insuranceContract.insuranceApplication.dmsProgram.dmsType")
    @Mapping(target = "clientId", source = "insuranceContract.insuranceApplication.clientId")
    @Mapping(target = "clientType", source = "insuranceContract.insuranceApplication.clientType")
    PolicyResponse toDto(Policy policy);

    /**
     * Преобразует список сущностей в список Dto.
     *
     * @param policies Список сущностей для преобразования.
     * @return Список DTO {@link PolicyResponse}, заполненный данными из сущностей.
     */
    List<PolicyResponse> toDtoList(List<Policy> policies);
}