package steps;

import api.ApiClient;
import context.TestContext;
import io.cucumber.java.en.Given;
import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;
import pages.LoginPage;
import pages.MainPage;
import pages.RegistrationPage;
import utils.DataGenerator;

public class RegistrationSteps {

    private final TestContext context;

    public RegistrationSteps(TestContext context) {
        this.context = context;
    }

    @Given("открыта страница регистрации")
    public void openRegistrationPage() {
        MainPage mainPage = new MainPage();
        mainPage.openMain();
        mainPage.openAuthForm();
        new LoginPage().goToRegistration();
    }

    @When("пользователь регистрируется с уникальными данными")
    public void registerWithUniqueData() {
        String email = DataGenerator.randomEmail();
        String password = DataGenerator.randomPassword();

        // Сохраняем в контекст, чтобы следующие шаги могли их использовать
        context.setEmail(email);
        context.setPassword(password);

        new RegistrationPage().register(email, password);
    }

    @Then("регистрация проходит успешно и пользователь авторизован")
    public void registrationSucceeds() {
        new MainPage().shouldBeLoggedInAs(context.getEmail());
    }

    @Given("пользователь уже зарегистрирован через API")
    public void userAlreadyRegisteredViaApi() {
        String email = DataGenerator.randomEmail();
        String password = DataGenerator.randomPassword();
        ApiClient.signup(email, password).then().statusCode(201);
        context.setEmail(email);
        context.setPassword(password);
    }

    @When("пользователь регистрируется с тем же email")
    public void registerWithSameEmail() {
        new RegistrationPage().register(context.getEmail(), context.getPassword());
    }

    @Then("отображается ошибка, что email уже занят")
    public void emailAlreadyTakenError() {
        new RegistrationPage().shouldShowEmailTakenError();
    }
}
