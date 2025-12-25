package ru.astondevs.mycare.repository;

import static org.assertj.core.api.Assertions.assertThat;
import static org.junit.jupiter.api.Assertions.assertDoesNotThrow;
import static org.junit.jupiter.api.Assertions.assertNotNull;
import static org.junit.jupiter.api.Assertions.assertThrows;

import java.util.Optional;
import java.util.UUID;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Nested;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.orm.jpa.JpaObjectRetrievalFailureException;
import ru.astondevs.mycare.model.entity.AviationProgram;
import ru.astondevs.mycare.model.entity.TravelInsurance;
import ru.astondevs.mycare.model.entity.TravelProgram;
import ru.astondevs.mycare.util.ConstantUtil;

class TravelInsuranceRepositoryTest extends IntegrationTest {

    @Autowired
    private TravelInsuranceRepository repository;

    @Nested
    @DisplayName("Поиск страховки по ID")
    class FindByIdTests {

        @Test
        @DisplayName("Успешное получение страховки по существующему ID")
        void findByIdTravelInsuranceSuccessfully() {
            UUID existedId = ConstantUtil.INSURANCE_ID;
            Optional<TravelInsurance> optionalFound = repository.findById(existedId);

            assertThat(optionalFound).isPresent();
        }

        @Test
        @DisplayName("Получение пустого Optional при поиске по несуществующему ID")
        void findByIdTravelInsuranceNotFound() {
            Optional<TravelInsurance> optionalFound = repository.findById(
                ConstantUtil.INSURANCE_ID_FAKE);

            assertThat(optionalFound).isNotPresent();
        }
    }

    @Nested
    @DisplayName("Сохранение страховки")
    class SaveTests {

        @Test
        @DisplayName("Успешное сохранение страховки с корректными данными")
        public void savesTravelInsuranceSuccessfully() {
            TravelInsurance travelInsuranceSave = repository.save(createTravelInsurance());

            assertNotNull(travelInsuranceSave.getTravelInsuranceId());
            assertNotNull(travelInsuranceSave.getCreationDate());
            assertNotNull(travelInsuranceSave.getInsuranceStatus());
            assertThat(repository.findById(ConstantUtil.INSURANCE_ID))
                .isPresent()
                .contains(travelInsuranceSave);
        }

        @Test
        @DisplayName("Ошибка при сохранении страховки с нарушением внешнего ключа")
        public void failsToSaveTravelInsuranceWithFKViolation() {
            TravelInsurance travelInsuranceSave = createTravelInsurance();
            TravelProgram travelProgramFake = new TravelProgram();
            travelProgramFake.setTravelProgramId(UUID.randomUUID());
            travelInsuranceSave.setTravelProgram(travelProgramFake);

            assertThrows(JpaObjectRetrievalFailureException.class,
                () -> repository.save(travelInsuranceSave));
        }
    }

    @Nested
    @DisplayName("Удаление страховки")
    class DeleteTests {

        @Test
        @DisplayName("Успешное удаление существующей страховки")
        void deleteTravelInsuranceSuccessfully() {
            TravelInsurance travelInsuranceSave = repository.save(createTravelInsurance());

            repository.deleteById(travelInsuranceSave.getTravelInsuranceId());

            assertThat(repository.findById(travelInsuranceSave.getTravelInsuranceId())).isEmpty();
        }

        @Test
        @DisplayName("Удаление несуществующей страховки (без ошибок)")
        void deleteTravelInsuranceNotExisting() {
            assertDoesNotThrow(() -> repository.deleteById(ConstantUtil.INSURANCE_ID_FAKE));
        }
    }

    private TravelInsurance createTravelInsurance() {

        TravelProgram travelProgram = new TravelProgram();
        travelProgram.setTravelProgramId(ConstantUtil.TRAVEL_PROGRAM_ID);

        AviationProgram aviationProgram = new AviationProgram();
        aviationProgram.setAviationProgramId(ConstantUtil.AVIATION_PROGRAM_ID);

        TravelInsurance travelInsurance = new TravelInsurance();
        travelInsurance.setTravelInsuranceId(ConstantUtil.INSURANCE_ID);
        travelInsurance.setIndividualId(ConstantUtil.INDIVIDUAL_ID);
        travelInsurance.setCreationDate(ConstantUtil.INSURANCE_CREATION_DATE);
        travelInsurance.setInsuranceStatus(ConstantUtil.INSURANCE_STATUS);
        travelInsurance.setRejectionReport(ConstantUtil.INSURANCE_REJECTION_REPORT);
        travelInsurance.setStartDate(ConstantUtil.INSURANCE_START_DATE);
        travelInsurance.setEndDate(ConstantUtil.INSURANCE_END_DATE);
        travelInsurance.setIsDeleted(false);
        travelInsurance.setSumInsured(ConstantUtil.INSURANCE_SUM_INSURED);
        travelInsurance.setTravelProgram(travelProgram);
        travelInsurance.setCost(ConstantUtil.INSURANCE_COST);
        travelInsurance.setInstalment(ConstantUtil.INSTALMENT);
        travelInsurance.setAviationProgram(aviationProgram);

        return travelInsurance;
    }
}
