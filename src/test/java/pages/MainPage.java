package pages;

import com.codeborne.selenide.SelenideElement;
import io.qameta.allure.Step;

import static com.codeborne.selenide.Condition.exist;
import static com.codeborne.selenide.Condition.visible;
import static com.codeborne.selenide.Selenide.$;
import static com.codeborne.selenide.Selenide.$x;
import static com.codeborne.selenide.Selenide.open;
import static com.codeborne.selenide.Selenide.executeJavaScript;

public class MainPage {

    private final SelenideElement authButton = $x("//button[contains(text(),'Вход и регистрация')]");
    private final SelenideElement createAdButton = $x("//button[contains(text(),'Разместить объявление')]");
    private final SelenideElement logoutButton = $x("//button[contains(text(),'Выйти')]");
    private final SelenideElement searchInput = $("input[placeholder='Я хочу купить...']");

    @Step("Открыть главную страницу")
    public void openMain() {
        open("/");
    }

    @Step("Открыть форму авторизации")
    public void openAuthForm() {
        authButton.click();
    }

    @Step("Проверка: авторизован именно как {expectedEmail}")
    public void shouldBeLoggedInAs(String expectedEmail) {
        logoutButton.shouldBe(visible);
        String actual = executeJavaScript(
                "return JSON.parse(localStorage.getItem('user') || '{}').email;");
        if (!expectedEmail.equals(actual)) {
            throw new AssertionError("Залогинены как " + actual + ", а ожидали " + expectedEmail);
        }
    }

    @Step("Нажать «Разместить объявление»")
    public void clickCreateAd() {
        createAdButton.click();
    }

    @Step("Проверка: объявление «{name}» отображается в списке")
    public void shouldSeeAd(String name) {
        searchByName(name);
        $x("//*[contains(text(),'" + name + "')]").shouldBe(visible);
    }

    @Step("Поиск объявления по названию «{name}»")
    public void searchByName(String name) {
        searchInput.sendKeys(name);
        searchInput.pressEnter();
    }

    @Step("Проверка: объявление «{name}» отсутствует в списке")
    public void shouldNotSeeAd(String name) {
        searchByName(name);
        $x("//*[contains(text(),'" + name + "')]").shouldNot(exist);
    }

    @Step("Открыть своё объявление «{name}»")
    public void openAd(String name) {
        searchByName(name);
        $("img[alt='" + name + "']").click();
    }



}
