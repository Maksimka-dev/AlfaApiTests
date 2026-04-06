package api;

import io.qameta.allure.Step;
import io.restassured.http.ContentType;
import io.restassured.response.Response;
import models.CategoryRequest;

import static configs.ConfigReader.API_CAP;
import static specs.Specs.req;
import static io.restassured.RestAssured.given;

public class CategoryApi {

    @Step("Создать категорию")
    public Response createCategory(CategoryRequest categoryRequest, String token) {

        return given()
                .spec(req(ContentType.JSON))
                .auth()
                .oauth2(token)
                .body(categoryRequest)
                .post(API_CAP.ecomCategory());
    }

    @Step("Извлечь ID категории из ответа")
    public String getCategoryIdFromResponse(Response response) {
        return response.then()
                .extract()
                .path("data._id");
    }
}
