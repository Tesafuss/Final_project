package pages;

import com.codeborne.selenide.SelenideElement;
import io.qameta.allure.Step;

import static com.codeborne.selenide.Condition.visible;
import static com.codeborne.selenide.Selenide.$;
import static com.codeborne.selenide.Selenide.$x;

public class RegistrationPage {

    private final SelenideElement emailField = $("input[name='email']");
    private final SelenideElement passwordField = $("input[name='password']");
    private final SelenideElement confirmPasswordField = $("input[name='submitPassword']");
    private final SelenideElement submitButton = $x("//button[contains(text(),'Создать аккаунт')]");
    private final SelenideElement errorMessage = $x("//span[contains(text(),'Ошибка')]");

    @Step("Зарегистрироваться с email {email}")
    public void register(String email, String password) {
        emailField.setValue(email);
        passwordField.setValue(password);
        confirmPasswordField.setValue(password);
        submitButton.click();
    }

    @Step("Проверка: ошибка о занятом email")
    public void shouldShowEmailTakenError() {
        errorMessage.shouldBe(visible);
    }
}
