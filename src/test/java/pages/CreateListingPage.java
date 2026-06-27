package pages;

import com.codeborne.selenide.SelenideElement;
import io.qameta.allure.Step;

import static com.codeborne.selenide.Selenide.$;
import static com.codeborne.selenide.Selenide.$x;

public class CreateListingPage {

    private final SelenideElement nameField = $("input[name='name']");
    private final SelenideElement priceField = $("input[name='price']");
    private final SelenideElement descriptionField = $("textarea[name='description']");
    private final SelenideElement publishButton = $x("//button[contains(text(),'Опубликовать')]");

    @Step("Создать объявление «{name}»")
    public void createAd(String name, String price, String description) {
        nameField.setValue(name);
        priceField.setValue(price);
        descriptionField.setValue(description);
        publishButton.click();
    }
}
