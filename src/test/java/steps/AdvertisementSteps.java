package steps;

import context.TestContext;
import io.cucumber.java.en.Given;
import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;
import io.qameta.allure.Step;
import pages.CreateListingPage;
import pages.EditListingPage;
import pages.ListingPage;
import pages.MainPage;
import utils.DataGenerator;

public class AdvertisementSteps {

    private final TestContext context;

    public AdvertisementSteps(TestContext context) {
        this.context = context;
    }

    @Step("Создаем новое объявление")
    private void createNewAd() {
        String name = "Autotest Ad " + System.currentTimeMillis();
        context.setAdTitle(name);
        new MainPage().clickCreateAd();
        new CreateListingPage().createAd(name, DataGenerator.randomAdPrice(), DataGenerator.randomAdDescription());
    }

    @Given("у пользователя есть созданное объявление")
    public void userHasCreatedAd() {
        createNewAd();
    }

    @When("пользователь создаёт объявление в произвольной категории")
    public void createAd() {
        createNewAd();
    }

    @Then("объявление успешно создано и отображается среди его объявлений")
    public void adCreatedAndVisible() {
        new MainPage().shouldSeeAd(context.getAdTitle());
    }

    @When("пользователь изменяет данные этого объявления")
    public void editAd() {
        new MainPage().openAd(context.getAdTitle());
        new ListingPage().clickEdit();
        String newName = "Edited Ad " + System.currentTimeMillis();
        new EditListingPage().changeNameAndSave(newName);
        context.setAdTitle(newName);
    }

    @When("пользователь удаляет это объявление")
    public void deleteAd() {
        new MainPage().openAd(context.getAdTitle());
        new ListingPage().clickDelete();
    }

    @Then("изменения сохранены и отображаются в объявлении")
    public void adChangesSaved() {
        new MainPage().shouldSeeAd(context.getAdTitle());
    }

    @Then("объявление больше не отображается среди его объявлений")
    public void adNoLongerVisible() {
        new MainPage().shouldNotSeeAd(context.getAdTitle());
    }
}
