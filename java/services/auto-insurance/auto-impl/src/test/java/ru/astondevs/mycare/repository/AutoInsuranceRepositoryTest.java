package ru.astondevs.mycare.repository;

import static org.assertj.core.api.Assertions.assertThat;
import static org.junit.jupiter.api.Assertions.assertNotNull;

import java.util.Optional;
import java.util.UUID;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.transaction.annotation.Propagation;
import org.springframework.transaction.annotation.Transactional;

import ru.astondevs.mycare.model.entity.AutoInsurance;
import ru.astondevs.mycare.util.ConstantUtil;
import ru.astondevs.mycare.util.model.AutoInsuranceUtil;

class AutoInsuranceRepositoryTest extends IntegrationTest {

    @Autowired
    private AutoInsuranceRepository repository;

    @Test
    @DisplayName("Получение существующей страховки по ID")
    void findByIdSuccessfully() {
        // ARRANGE
        UUID existedId = ConstantUtil.INSURANCE_ID;

        // ACT
        Optional<AutoInsurance> optionalFound = repository.findById(existedId);

        // ASSERT
        assertThat(optionalFound).isPresent();
    }

    @Test
    @DisplayName("Получение страховки по несуществующему ID возвращает пустой Optional")
    void findByIdNotFound() {
        // ARRANGE
        UUID notExistedId = UUID.randomUUID();

        // ACT
        Optional<AutoInsurance> optionalFound = repository.findById(notExistedId);

        // ASSERT
        assertThat(optionalFound).isNotPresent();
    }

    @Test
    @DisplayName("Сохранение новой страховки и проверка заполненных полей")
    @Transactional(propagation = Propagation.NOT_SUPPORTED)
    void saveInsuranceSuccessfully() {
        // ARRANGE
        AutoInsurance insuranceToSave = AutoInsuranceUtil.getRenewalBeforeSaving();

        // ACT
        AutoInsurance savedInsurance = repository.save(insuranceToSave);
        UUID savedId = savedInsurance.getAutoInsuranceId();
        Optional<AutoInsurance> savedOptional = repository.findById(savedId);

        AutoInsurance persistedInsurance = savedOptional
            .orElseThrow(() -> new AssertionError("Сохранённая страховка не найдена"));

        // ASSERT
        assertNotNull(persistedInsurance.getAutoInsuranceId(), "ID страховки должен быть сгенерирован");
        assertNotNull(persistedInsurance.getCreationDate(), "Дата создания должна быть установлена");

        assertThat(persistedInsurance)
            .usingRecursiveComparison()
            .ignoringFields("autoInsuranceId", "creationDate")
            .isEqualTo(AutoInsuranceUtil.getRenewalBeforeSaving());
    }
}
