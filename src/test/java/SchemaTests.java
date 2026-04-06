import io.qameta.allure.Description;
import io.restassured.response.Response;
import models.CategoryRequest;
import models.ProductRequest;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import static io.restassured.module.jsv.JsonSchemaValidator.matchesJsonSchemaInClasspath;
import static org.hamcrest.MatcherAssert.assertThat;
import static utils.AccessToken.getToken;
import static utils.GetCategoryRequest.defaultCategoryReq;
import static utils.GetProductRequest.defaultProductReq;

@DisplayName("Проверка JSON схем")
public class SchemaTests extends BaseTest {

    @Test
    @DisplayName("Проверить json схему ответа запроса получения продукта по ID")
    @Description("Тест проверяет json схему ответа запроса получения продукта по ID")
    void validateGetProductEcommerceByIdSchema() {

        // Arrange
        CategoryRequest categoryRequest = defaultCategoryReq();
        Response category = CATEGORY_API.createCategory(categoryRequest, getToken());
        GENERAL_API.checkStatusCode(category,201);
        String categoryID = CATEGORY_API.getCategoryIdFromResponse(category);
        ProductRequest createProductBody = defaultProductReq(categoryID);
        Response product = PRODUCT_API.createEcommerceProduct(createProductBody, getToken());
        GENERAL_API.checkStatusCode(product,201);
        String productId = PRODUCT_API.getEcomProdIdFromResponse(product);

        // Act
        Response productById = PRODUCT_API.getEcommerceProductById(productId, getToken());
        GENERAL_API.checkStatusCode(product,201);

        // Assert
        String responseBody = productById.getBody().asString();
        assertThat(responseBody,
                matchesJsonSchemaInClasspath("schemas/getProductEcommerceById-schema.json"));
    }
}
