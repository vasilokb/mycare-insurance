package epics.epic_6.us_6_2New;

import core.BaseTestsNew;
import org.junit.jupiter.api.Test;
import pages.CalculationOfCargoInsurancePage;
import pages.CommercialRealEstateCalculationPage;
import pages.MainPageNew;
import pages.SubmittingAnApplicationForCargoInsurancePage;

import java.time.LocalDate;
import java.time.format.DateTimeFormatter;

public class CreatingAnApplicationForCargoInsurancePositiveTests extends BaseTestsNew {

    MainPageNew mainPageNew = new MainPageNew();
    SubmittingAnApplicationForCargoInsurancePage submittingAnApplicationForCargoInsurancePage = new SubmittingAnApplicationForCargoInsurancePage();
    CalculationOfCargoInsurancePage calculationOfCargoInsurancePage = new CalculationOfCargoInsurancePage();

    DateTimeFormatter formatter = DateTimeFormatter.ofPattern("dd-MM-yyyy");

    // Даты для доверенности
    LocalDate currentDate = LocalDate.now().plusDays(1);
    String choosingStartDateDocumentDay = currentDate.format(formatter);

    LocalDate futureDay = currentDate.plusMonths(1);
    String choosingEndDateDocument = futureDay.format(formatter);

    // Даты для страховки
    LocalDate currentDateInsurance = LocalDate.now().plusDays(1);
    String choosingInsuranceStartDate = currentDateInsurance.format(formatter);

    LocalDate futureDayInsurance = LocalDate.now().plusYears(1);
    String choosingInsuranceEndDate = futureDayInsurance.format(formatter);

    @Test
    void creatingAnApplication() {
        mainPageNew.clickToCorporateClientsButton()
                .pointToRisc()
                .clickToCargoInsuranceButton();
        submittingAnApplicationForCargoInsurancePage.clickToSubmitButton();
        calculationOfCargoInsurancePage.selectTheFrequencyOfCargoTransportation(CalculationOfCargoInsurancePage.TimeFrequencyOfCargoTransportation.ONE_TIME)
                .sendCargoCoast("120000")
                .selectTypeOfCargo(CalculationOfCargoInsurancePage.TypeOfCargo.DANGEROUS)
                .selectDeliveryRegion(CalculationOfCargoInsurancePage.DeliveryRegion.RUSSIAN_FEDERATION)
                .selectDeliveryType(CalculationOfCargoInsurancePage.DeliveryType.AIR)
                .selectPaymentFrequency(CalculationOfCargoInsurancePage.PaymentFrequency.ONCE_A_MONTH)
                .clickToSubmitAnApplicationButton()
                .sendDateOfBirth("10101992")
                .sendDateOfBirthIssued("02072013")
                .sendDateIssuedDocument("02072038")
                .choosingADocumentType(CommercialRealEstateCalculationPage.DocumentType.CHARTER)
                .choosingStartDateDocument(choosingStartDateDocumentDay)
                .choosingEndDateDocument(choosingEndDateDocument)
                .sendCountry("Россия")
                .sendInsuranceStartDate(choosingInsuranceStartDate)
                .sendInsuranceEndDate(choosingInsuranceEndDate)
                .sendAgreementCheckbox()
                .clickSendButton();
    }
}
