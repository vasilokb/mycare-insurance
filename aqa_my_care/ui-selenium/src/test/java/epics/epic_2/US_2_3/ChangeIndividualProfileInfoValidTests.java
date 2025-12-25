package epics.epic_2.US_2_3;

import dictionary.AnnotationForEpic;
import dictionary.AnnotationForTag;
import core.BaseTests;
import io.qameta.allure.Severity;
import io.qameta.allure.SeverityLevel;
import io.qameta.allure.Epic;
import io.qameta.allure.Feature;
import io.qameta.allure.Owner;
import io.qameta.allure.Story;
import org.junit.jupiter.api.BeforeAll;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Tag;
import org.junit.jupiter.api.Test;
import pages.ProfileIndividualPage;

@DisplayName("Изменение профиля Физлица")
public class ChangeIndividualProfileInfoValidTests extends BaseTests {

    static ProfileIndividualPage profileIndividualPage;

    @BeforeAll
    public static void preconditions() {
        profileIndividualPage = new ProfileIndividualPage();
    }

    @Tag(AnnotationForTag.UI)
    @Epic(AnnotationForEpic.EPIC_2)
    @Feature(value = "Профиль физ.лица")
    @Story(value = "US-2.3 Изменение данных профиля физ. лица")
    @Owner(value = "Сапожников Борис")
    @DisplayName("Изменение профиля Физлица")
    @Severity(SeverityLevel.NORMAL)
    @Test
    public void validDataRegistrationTest() {
        profileIndividualPage.getChangePersonalInfoButton().click();
        profileIndividualPage.setFirstNameField("Гомер");
        profileIndividualPage.setLastNameField("Симсон");
        profileIndividualPage.setMiddleNameField("Джей");
        profileIndividualPage.setDateOfBirthField("10.02.1998");
        profileIndividualPage.getSavePersonalInfoButton().click();
        //здесь должен быть Assert на то, что данные сохранены
        profileIndividualPage.getAddDocumentButton().click();
        profileIndividualPage.setDocumentSeriesField("1234");
        profileIndividualPage.setDocumentNumberField("567890");
        profileIndividualPage.setIssuedDateField("20.04.2020");
        profileIndividualPage.setIssuedByField("ГУ МВД по г Спрингфилд");
        profileIndividualPage.getSaveDocumentButton().click();
        //здесь должен быть Assert на то, что данные сохранены
        profileIndividualPage.getAddAddressButton().click();
        profileIndividualPage.setAddressRegisterField("г. Спрингфилд, Вечнозеленая аллея, д. 742, к.1, кв. 1");
        profileIndividualPage.setAddressLivingField("г. Спрингфилд, Вечнозеленая аллея, д. 742, к.1, кв. 1");
        profileIndividualPage.getSaveAddressButton().click();
        //здесь должен быть Assert на то, что данные сохранены
        profileIndividualPage.getAddContactButton().click();
        profileIndividualPage.setEmailField("homer@simsons.com");
        profileIndividualPage.getAddPhoneNumberButton().click();
        profileIndividualPage.setPhoneNumberField(0, "9214347867");
        profileIndividualPage.getAddPhoneNumberButton().click();
        profileIndividualPage.setPhoneNumberField(1, "9214343498");
        profileIndividualPage.getSaveContactButton().click();
        //здесь должен быть Assert на то, что данные сохранены
    }
}