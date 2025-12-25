package ru.astondevs.mycare;

import io.swagger.v3.oas.annotations.Parameter;
import io.swagger.v3.oas.annotations.tags.Tag;
import jakarta.validation.Valid;
import java.util.UUID;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PatchMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import ru.astondevs.mycare.dto.company.CompanyDto;
import ru.astondevs.mycare.dto.company.CompanyPatchDto;
import ru.astondevs.mycare.dto.company.CompanyUpdateDto;
import ru.astondevs.mycare.dto.company.CompanyGetDto;

/**
 * Контроллер для управления компаниями
 *
 * <p>Предоставляет API для получения информации о компаниях, добавления новых компаний и обновления
 * данных о них</p>
 *
 * <p>Конечные точки:</p>
 * <ul>
 *     <li>Получение информации о компании по идентификатору</li>
 *     <li>Добавление новой компании</li>
 *     <li>Обновление информации о компании</li>
 *     <li>Частичное обновление информации о компании</li>
 * </ul>
 *
 * @author Pavel Zhykhar
 */
@RequestMapping("api/v1/user-service")
@Tag(name = "CompanyController", description = "Контроллер для управления компаниями")
public interface CompanyControllerAPI {

    @GetMapping("/companies/{companyId}")
    ResponseEntity<CompanyGetDto> getCompanyByCompanyId(
        @PathVariable @Parameter(description = "id компании") UUID companyId);

    @PostMapping("companies/company")
    ResponseEntity<CompanyDto> addCompany(
        @RequestBody @Valid CompanyDto companyDto);

    @PostMapping("company/{companyId}")
    ResponseEntity<Void> add(
        @PathVariable UUID companyId,
        @RequestBody @Valid CompanyUpdateDto dto);

    @PatchMapping("/company/{companyId}")
    ResponseEntity<Void> update(
        @PathVariable UUID companyId,
        @Valid @RequestBody CompanyPatchDto dto);
}
