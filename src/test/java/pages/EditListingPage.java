package pages;

import com.codeborne.selenide.SelenideElement;
import io.qameta.allure.Step;

import static com.codeborne.selenide.Selenide.$;
import static com.codeborne.selenide.Selenide.$x;

public class EditListingPage {

    private final SelenideElement nameField = $("input[name='name']");
    private final SelenideElement saveButton = $x("//button[contains(text(),'Сохранить изменения')]");

    @Step("Изменить название на «{name}» и сохранить")
    public void changeNameAndSave(String name) {
        nameField.setValue(name);
        saveButton.click();
    }
}
