package pages;

import com.codeborne.selenide.SelenideElement;
import io.qameta.allure.Step;

import static com.codeborne.selenide.Selenide.$x;

public class ListingPage {

    private final SelenideElement editButton = $x("//button[contains(text(),'Редактировать объявление')]");
    private final SelenideElement deleteButton = $x("//button[text()='Удалить']");

    @Step("Нажать «Редактировать объявление»")
    public void clickEdit() {
        editButton.click();
    }

    @Step("Нажать «Удалить»")
    public void clickDelete() {
        deleteButton.click();
        // TODO: если появится диалог подтверждения удаления — подтвердить здесь
    }
}
