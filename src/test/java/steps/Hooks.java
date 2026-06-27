package steps;

import api.ApiClient;
import com.codeborne.selenide.Configuration;
import com.codeborne.selenide.Selenide;
import com.codeborne.selenide.logevents.SelenideLogger;
import context.TestContext;
import io.cucumber.java.After;
import io.cucumber.java.Before;
import io.qameta.allure.selenide.AllureSelenide;

import java.util.List;

public class Hooks {

    private final TestContext context;

    public Hooks(TestContext context) {
        this.context = context;
    }

    static {
        SelenideLogger.addListener("allure", new AllureSelenide().screenshots(true).savePageSource(true));
    }

    @Before
    public void setUp() {
        Configuration.baseUrl = "https://qa-desk.education-services.ru";
        Configuration.browser = "chrome";
        Configuration.browserSize = "1920x1080";

    }

    @After
    public void tearDown() {

        String token = context.getToken();
        if (token != null) {
            List<Integer> ids = ApiClient.getMyListings(token)
                    .jsonPath().getList("offers.id", Integer.class);
            int adSize = ids.size();
            for (Integer id : ids) {
                ApiClient.deleteListing(String.valueOf(id), token);
            }
            System.out.println("Удалено объявлений через API: " + adSize);
        }
        Selenide.closeWebDriver();
    }
}
