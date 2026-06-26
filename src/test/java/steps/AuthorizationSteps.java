package steps;

import context.TestContext;
import io.cucumber.java.en.Given;
import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;
import pages.LoginPage;
import pages.MainPage;

public class AuthorizationSteps {

    private final TestContext context;

    public AuthorizationSteps(TestContext context) {
        this.context = context;
    }

    @Given("открыта страница входа")
    public void openLoginPage() {
        MainPage mainPage = new MainPage();
        mainPage.openMain();
        mainPage.openAuthForm();
    }

    @When("пользователь вводит корректные email и пароль")
    public void enterValidCredentials() {
        new LoginPage().login(context.getEmail(), context.getPassword());
    }

    @Then("пользователь успешно авторизован")
    public void userSuccessfullyLoggedIn() {
        new MainPage().shouldBeLoggedInAs(context.getEmail());
    }
}
