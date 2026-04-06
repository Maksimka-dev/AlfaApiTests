package api;

import io.qameta.allure.Step;
import io.restassured.response.Response;

import java.util.Arrays;

import static org.hamcrest.Matchers.in;

public class GeneralApi {

    @Step("Проверить {statusCode} код ответа")
    public void checkStatusCode(Response response, Integer statusCode) {
        response.then().statusCode(statusCode);
    }

    @Step("Проверить, что статус код входит в {expectedStatusCodes}")
    public void checkStatusCodeInVariant(Response response, Integer... expectedStatusCodes) {
        response.then().statusCode(in(Arrays.asList(expectedStatusCodes)));
    }
}
