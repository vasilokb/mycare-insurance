package epics.epick_1.registration_authorization;

import core.BaseTestsNew;
import org.junit.jupiter.api.*;
import pages.AuthorizationPageNew;
import pages.LoginPageNew;
import pages.MainPageNew;

public class RegistrationByLoginAndPassword extends BaseTestsNew {

    private MainPageNew mainPageNew = new MainPageNew();
    private LoginPageNew loginPageNew = new LoginPageNew();
    private AuthorizationPageNew authorizationPageNew = new AuthorizationPageNew();

    @Test
    public void moveToLoginOrRegistrationPageNew() {
        String testEmail = "Email@gmail.com";
        String password = "Password2233!";
        String repeatPassword = "Password2233!";
        String lastName = "Фамилия";
        String firstName = "Имя";
        String middleName = "Отчество";
        String phoneNumber = "79126777788";
        String birthDate = "12.04.1990";

        mainPageNew.clickToEnterButton();
        loginPageNew.clickToRegistrationButton();
        authorizationPageNew
                .clickToRegistrationSwitch()
                .clickToIndividualSwitch()
                .enterTextToEmailTextField(testEmail)
                .enterTextToPasswordTextField(password)
                .enterTextToRepeatPasswordTextField(repeatPassword)
                .putATickInAllAgreementCheckbox()
                .clickNext()
                .enterTextToLastNameTextField(lastName)
                .enterTextToFirstNameTextField(firstName)
                .enterTextToMiddleNameTextField(middleName)
                .enterPhoneNumberToPhoneNumberTextField(phoneNumber)
                .chooseGender()
                .enterBirthDateToBirthDateTextField(birthDate)
                .clickSubmitButton();
    }
}
