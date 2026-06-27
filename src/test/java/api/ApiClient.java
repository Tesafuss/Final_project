package api;

import io.qameta.allure.Step;
import io.restassured.http.ContentType;
import io.restassured.response.Response;

import static io.restassured.RestAssured.given;

public class ApiClient {

    public static final String BASE_URL = "https://qa-desk.education-services.ru";

    @Step("API: регистрация пользователя {email}")
    public static Response signup(String email, String password) {
        return given()
                .baseUri(BASE_URL)
                .contentType(ContentType.JSON)
                .body(String.format("{\"email\":\"%s\",\"password\":\"%s\",\"submitPassword\":\"%s\"}",
                        email, password, password))
                .when()
                .post("/api/signup");
    }

    @Step("API: получить список моих объявлений")
    public static Response getMyListings(String token) {
        return given()
                .baseUri(BASE_URL)
                .header("Authorization", "Bearer " + token)
                .when()
                .get("/api/profile/listings/1");
    }

    @Step("API: удалить объявление {id}")
    public static Response deleteListing(String id, String token) {
        return given()
                .baseUri(BASE_URL)
                .header("Authorization", "Bearer " + token)
                .when()
                .delete("/api/listings/" + id);
    }
}

