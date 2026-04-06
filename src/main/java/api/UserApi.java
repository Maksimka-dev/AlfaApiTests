
package api;

import io.qameta.allure.Step;
import io.restassured.http.ContentType;
import io.restassured.response.Response;
import models.UserRequest;

import static configs.ConfigReader.API_CAP;
import static specs.Specs.req;
import static io.restassured.RestAssured.given;

public class UserApi {

    @Step("Зарегистрировать пользователя")
    public Response userRegister(UserRequest userRequest) {
        return given()
                .spec(req(ContentType.JSON))
                .body(userRequest)
                .post(API_CAP.userRegister());
    }

    @Step("Войти")
    public Response userLogin(UserRequest userRequest) {
        return given()
                .spec(req(ContentType.JSON))
                .body(userRequest)
                .post(API_CAP.userLogin());
    }
}
