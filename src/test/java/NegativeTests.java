import io.qameta.allure.Description;
import io.restassured.response.Response;
import models.CategoryRequest;
import models.ProductRequest;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import static utils.AccessToken.getToken;
import static utils.GetCategoryRequest.defaultCategoryReq;
import static utils.GetProductRequest.defaultProductReq;

@DisplayName("Негативные проверки")
public class NegativeTests extends BaseTest {

    @Test
    @DisplayName("Получить ошибку запроса публичного продукта по ID")
    @Description("Тест получение кода ответа 404 при запросе публичного продукта с невалидным ID")
    void invalidId() {

        // Arrange

        // Act
        Response publicProd = PRODUCT_API.getProductById("999999");
        GENERAL_API.checkStatusCode(publicProd,404);

        // Assert

    }

    @Test
    @DisplayName("Получить ошибку запроса создания екоммерс продукта без авторизации")
    @Description("Тест получение кода ответа 401 при запросе создания екоммерс продукта без авторизации")
    void noAuthEcommerceCreateProduct() {

        // Arrange
        CategoryRequest categoryRequest = defaultCategoryReq();
        Response category = CATEGORY_API.createCategory(categoryRequest, getToken());
        String categoryID = CATEGORY_API.getCategoryIdFromResponse(category);
        ProductRequest createProductBody = defaultProductReq(categoryID);

        // Act
        Response product = PRODUCT_API.createEcommerceProductNoAuth(createProductBody);
        GENERAL_API.checkStatusCode(product,401);

        // Assert

    }

    @Test
    @DisplayName("Получить ошибку запроса создания екоммерс продукта c невалидным полем price")
    @Description("Тест получение кода ответа 422 при запросе создания екоммерс продукта c невалидным полем price")
    void badBodyCreateEcommerceProduct() {

        // Arrange
        CategoryRequest categoryRequest = defaultCategoryReq();
        Response category = CATEGORY_API.createCategory(categoryRequest, getToken());
        String categoryID = CATEGORY_API.getCategoryIdFromResponse(category);
        ProductRequest createProductBody = defaultProductReq(categoryID).toBuilder()
                .price("сто")
                .build();

        // Act
        Response product = PRODUCT_API.createEcommerceProduct(createProductBody, getToken());
        GENERAL_API.checkStatusCode(product,422);

        // Assert

    }
}
