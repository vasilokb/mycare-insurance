package ru.astondevs.mycare.controller;

import io.swagger.v3.oas.annotations.Parameter;
import io.swagger.v3.oas.annotations.tags.Tag;
import jakarta.validation.Valid;
import java.util.UUID;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.validation.annotation.Validated;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PatchMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;
import ru.astondevs.mycare.CompanyControllerAPI;
import ru.astondevs.mycare.dto.company.CompanyDto;
import ru.astondevs.mycare.dto.company.CompanyGetDto;
import ru.astondevs.mycare.dto.company.CompanyPatchDto;
import ru.astondevs.mycare.dto.company.CompanyUpdateDto;
import ru.astondevs.mycare.model.entity.Company;
import ru.astondevs.mycare.service.impl.CompanyService;

/**
 * Контроллер для работы с компаниями
 *
 * @author Egor Chagorov
 */
@Validated
@RestController
@RequiredArgsConstructor
@RequestMapping("api/v1/user-service")
@Tag(name = "CompanyController", description = "Контроллер для управления компаниями")
public class CompanyController implements CompanyControllerAPI {

    private final CompanyService service;

    /**
     * Возвращает информацию о компании по ее id
     *
     * @param companyId id компании в формате UUID
     * @return Объект DTO, представляющий компанию, в случае успешного поиска
     */
    @GetMapping("/companies/{companyId}")
    public ResponseEntity<CompanyGetDto> getCompanyByCompanyId(
        @PathVariable @Parameter(description = "id компании") UUID companyId) {
        return ResponseEntity.ok(service.getCompanyByCompanyId(companyId));
    }

    /**
     * Добавляет информацию о компании
     *
     * @param companyDto информация о компании, которую нужно добавить
     * @return ResponseEntity, содержащий добавленную информацию о компании
     */
    @PostMapping("companies/company")
    public ResponseEntity<CompanyDto> addCompany(@RequestBody @Valid CompanyDto companyDto) {
        service.addCompany(companyDto);

        return ResponseEntity.status(HttpStatus.CREATED).build();
    }

    /**
     * Добавляет информацию о компании
     *
     * @param companyId id компании в формате UUID
     * @param dto информация о компании, которую нужно добавить
     * @return ResponseEntity, содержащий добавленную информацию о компании
     */
    @PostMapping("company/{companyId}")
    public ResponseEntity<Void> add(
            @PathVariable UUID companyId,
            @RequestBody @Valid CompanyUpdateDto dto) {
        service.add(companyId, dto);

        return ResponseEntity.ok().build();
    }

    /**
     * Обновляет {@linkplain Company}
     *
     * @param companyId id компании в формате UUID
     * @param dto информация о компании, которую нужно изменить
     * @return ResponseEntity со статусом OK
     */
    @PatchMapping("/company/{companyId}")
    public ResponseEntity<Void> update(
        @PathVariable UUID companyId,
        @Valid @RequestBody CompanyPatchDto dto) {
        service.update(companyId, dto);
        return ResponseEntity.ok().build();
    }
}
