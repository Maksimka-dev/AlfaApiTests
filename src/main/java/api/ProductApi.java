
package api;

import com.fasterxml.jackson.databind.ObjectMapper;
import io.qameta.allure.Allure;
import io.qameta.allure.Step;
import io.restassured.RestAssured;
import io.restassured.http.ContentType;
import io.restassured.response.Response;
import io.restassured.specification.RequestSpecification;
import models.ProductRequest;

import java.io.IOException;
import java.io.FileInputStream;
import java.nio.file.Path;
import java.nio.file.Paths;
import java.util.List;

import static configs.ConfigReader.API_CAP;
import static specs.Specs.req;
import static io.restassured.RestAssured.given;
import static utils.StackTrace.getStackTrace;

public class ProductApi {

    private void addPartIfNotNull(RequestSpecification req, String name, Object value) {
        if (value != null) {
            req.multiPart(name, value);
        }
    }

    @Step("Получить список случайных продуктов")
    public Response getAllProduct() {
        return given()
                .spec(req(ContentType.JSON))
                .get(API_CAP.publicProduct());
    }

    @Step("Получить публичный продукт по ID")
    public Response getProductById(String id) {
        return given()
                .spec(req(ContentType.JSON))
                .get(API_CAP.publicProduct() + "/" + id);
    }

    @Step("Извлечь массив случайных продуктов из ответа")
    public List<Object> getArrOfProducts(Response response) {
        return response.body()
                .jsonPath()
                .getList("data.data");
    }

    @Step("Сохранить массив случайных продуктов в json файл")
    public void saveToResources(Object data, String fileName) {
        ObjectMapper mapper = new ObjectMapper();
        Path path = Paths.get("src", "test", "resources", fileName);

        try {
            mapper.writerWithDefaultPrettyPrinter()
                    .writeValue(path.toFile(), data);

            Allure.addAttachment(
                    "JSON файл",
                    "application/json",
                    new FileInputStream(path.toFile()),
                    ".json"
            );

        } catch (IOException e) {
            Allure.addAttachment("Stacktrace", getStackTrace(e));
            throw new RuntimeException("Не удалось сохранить JSON", e);
        }
    }

    @Step("Создать екоммерс продукт")
    public Response createEcommerceProduct(ProductRequest productRequest, String token) {
        var req = RestAssured
                .given()
                .spec(req(ContentType.MULTIPART))
                .auth()
                .oauth2(token);

        addPartIfNotNull(req, "name", productRequest.getName());
        addPartIfNotNull(req, "description", productRequest.getDescription());
        addPartIfNotNull(req, "price", productRequest.getPrice());
        addPartIfNotNull(req, "stock", productRequest.getStock());
        addPartIfNotNull(req, "category", productRequest.getCategory());
        addPartIfNotNull(req, "mainImage", productRequest.getMainImage());

        for (var img : productRequest.getSubImages()) {
            addPartIfNotNull(req, "subImages", img);
        }

        return req.when()
                .post(API_CAP.ecomProduct());
    }

    @Step("Извлечь ID екомерс продукта из ответа")
    public String getEcomProdIdFromResponse (Response response) {
        return response.then()
                .extract()
                .path("data._id");
    }

    @Step("Получить екоммерс продукт по ID")
    public Response getEcommerceProductById(String productId, String token) {
        return given()
                .spec(req(ContentType.JSON))
                .auth()
                .oauth2(token)
                .get(API_CAP.ecomProduct() + "/" + productId);
    }

    @Step("Извлечь имя екомерс продукта из ответа")
    public String getEcomProdNameFromResponse (Response response) {
        return response.then()
                .extract()
                .path("data.name");
    }

    @Step("Изменить екомерс продукт")
    public Response updateEcommerceProduct(ProductRequest productRequest, String token, String productId) {
        var req = RestAssured
                .given()
                .spec(req(ContentType.MULTIPART))
                .auth()
                .oauth2(token);

        addPartIfNotNull(req, "name", productRequest.getName());
        addPartIfNotNull(req, "description", productRequest.getDescription());
        addPartIfNotNull(req, "price", productRequest.getPrice());
        addPartIfNotNull(req, "stock", productRequest.getStock());
        addPartIfNotNull(req, "category", productRequest.getCategory());
        addPartIfNotNull(req, "mainImage", productRequest.getMainImage());

        for (var img : productRequest.getSubImages()) {
            addPartIfNotNull(req, "subImages", img);
        }

        return req.when()
                .patch(API_CAP.ecomProduct() + "/" + productId);
    }

    @Step("Извлечь цену екомерс продукта из ответа")
    public String getPriceEcomProdFromResponse(Response response) {
        return response.then()
                .extract()
                .path("data.price")
                .toString();
    }

    @Step("Удалить екоммерс продукт по ID")
    public Response deleteEcommerceProduct(String productId, String token) {
        return given()
                .spec(req(ContentType.JSON))
                .auth()
                .oauth2(token)
                .delete(API_CAP.ecomProduct() + "/" + productId);
    }

    @Step("Создать екоммерс продукт без авторизации")
    public Response createEcommerceProductNoAuth(ProductRequest productRequest) {

        var req = RestAssured
                .given()
                .spec(req(ContentType.MULTIPART));

        addPartIfNotNull(req, "name", productRequest.getName());
        addPartIfNotNull(req, "description", productRequest.getDescription());
        addPartIfNotNull(req, "price", productRequest.getPrice());
        addPartIfNotNull(req, "stock", productRequest.getStock());
        addPartIfNotNull(req, "category", productRequest.getCategory());
        addPartIfNotNull(req, "mainImage", productRequest.getMainImage());

        for (var img : productRequest.getSubImages()) {
            addPartIfNotNull(req, "subImages", img);
        }

        return req.when()
                .post(API_CAP.ecomProduct());
    }
}
