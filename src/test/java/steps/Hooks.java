package steps;

import api.ApiClient;
import com.codeborne.selenide.Configuration;
import com.codeborne.selenide.Selenide;
import com.codeborne.selenide.logevents.SelenideLogger;
import context.TestContext;
import io.cucumber.java.After;
import io.cucumber.java.Before;
import io.qameta.allure.selenide.AllureSelenide;
import io.restassured.response.Response;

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
        // SPA + гонка отрисовки owner-вида -> увеличиваем ожидание
        Configuration.timeout = 8000;
    }

    @After
    public void tearDown() {
        // Очистка через API: удаляем все объявления пользователя
        String token = context.getToken();
        if (token != null) {
            try {
                // Получаем список всех объявлений пользователя
                Response response = ApiClient.getMyListings(token);

                if (response.statusCode() == 200) {
                    // Извлекаем список ID объявлений
                    List<Integer> listingIds = response.jsonPath().getList("id", Integer.class);

                    // Удаляем каждое объявление
                    for (Integer id : listingIds) {
                        ApiClient.deleteListing(String.valueOf(id), token);
                    }

                    System.out.println("Удалено объявлений через API: " + listingIds.size());
                }
            } catch (Exception e) {
                System.out.println("Ошибка при очистке объявлений через API: " + e.getMessage());
            }
        }

        // Закрываем браузер
        Selenide.closeWebDriver();
    }
}
