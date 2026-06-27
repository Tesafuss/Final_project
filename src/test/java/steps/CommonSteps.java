package steps;

import api.ApiClient;
import context.TestContext;
import io.cucumber.java.en.Given;
import io.restassured.response.Response;
import pages.LoginPage;
import pages.MainPage;
import utils.DataGenerator;

public class CommonSteps {

    private final TestContext context;

    public CommonSteps(TestContext context) {
        this.context = context;
    }

    @Given("пользователь зарегистрирован через API")
    public void userRegisteredViaApi() {
        String email = DataGenerator.randomEmail();
        String password = DataGenerator.randomPassword();
        Response response = ApiClient.signup(email, password);
        response.then().statusCode(201);
        context.setEmail(email);
        context.setPassword(password);
        context.setToken(response.jsonPath().getString("access_token.access_token"));
    }

    @Given("пользователь авторизован")
    public void userAuthorized() {
        MainPage mainPage = new MainPage();
        mainPage.openMain();
        mainPage.openAuthForm();
        new LoginPage().login(context.getEmail(), context.getPassword());
        mainPage.shouldBeLoggedInAs(context.getEmail());
    }
}
