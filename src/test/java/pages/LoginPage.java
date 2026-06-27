package pages;

import com.codeborne.selenide.SelenideElement;
import io.qameta.allure.Step;

import static com.codeborne.selenide.Selenide.$;
import static com.codeborne.selenide.Selenide.$x;

public class LoginPage {

    private final SelenideElement emailField = $("input[name='email']");
    private final SelenideElement passwordField = $("input[name='password']");
    private final SelenideElement submitButton = $x("//button[@type='submit'][contains(text(),'Войти')]");
    private final SelenideElement noAccountButton = $x("//button[contains(text(),'Нет аккаунта')]");

    @Step("Перейти к форме регистрации")
    public void goToRegistration() {
        noAccountButton.click();
    }

    @Step("Войти с email {email}")
    public void login(String email, String password) {
        emailField.setValue(email);
        passwordField.setValue(password);
        submitButton.click();
    }
}
