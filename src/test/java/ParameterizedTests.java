import io.qameta.allure.Description;
import io.restassured.response.Response;
import models.CategoryRequest;
import models.ProductRequest;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.ValueSource;

import static utils.AccessToken.getToken;
import static utils.GetCategoryRequest.defaultCategoryReq;
import static utils.GetProductRequest.defaultProductReq;

@DisplayName("Параметризированные проверки")
public class ParameterizedTests extends BaseTest {

    @ParameterizedTest(name = "price = {0}")
    @DisplayName("Получить ошибку запроса создания екоммерс продукта cо значением")
    @Description("Тест получение кода ответа 400 при запросе создания екоммерс продукта cо значением price выходящим за граничные условия")
    @ValueSource(strings = {"0", "-1", "99999999999999999999999"})
    void testPriceBoundaries(String price) {

        // Arrange
        CategoryRequest categoryRequest = defaultCategoryReq();
        Response category = CATEGORY_API.createCategory(categoryRequest, getToken());
        GENERAL_API.checkStatusCode(category,201);
        String categoryID = CATEGORY_API.getCategoryIdFromResponse(category);
        ProductRequest createProductBody = defaultProductReq(categoryID).toBuilder()
                .price(price)
                .build();

        // Act
        Response product = PRODUCT_API.createEcommerceProduct(createProductBody, getToken());
        GENERAL_API.checkStatusCode(product,400);

        // Assert

    }
}
