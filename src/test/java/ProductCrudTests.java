import io.qameta.allure.Description;
import io.restassured.response.Response;
import models.CategoryRequest;
import models.ProductRequest;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import utils.FakeData;

import java.util.List;

import static org.assertj.core.api.Assertions.assertThat;
import static utils.AccessToken.getToken;
import static utils.GetCategoryRequest.defaultCategoryReq;
import static utils.GetProductRequest.defaultProductReq;

@DisplayName("CRUD продукта")
public class ProductCrudTests extends BaseTest {

    @Test
    @DisplayName("Получить список случайных продуктов")
    @Description("Тест проверяет успешное получение списка случайных продуктов")
    void getAllProduct() {

        // Arrange

        // Act
        Response getProducts = PRODUCT_API.getAllProduct();
        GENERAL_API.checkStatusCode(getProducts,200);

        // Assert
        List<Object> arr = PRODUCT_API.getArrOfProducts(getProducts);
        PRODUCT_API.saveToResources(arr, "products.json");
        assertThat(arr).isInstanceOf(List.class);
    }

    @Test
    @DisplayName("Создать екоммерс продукт")
    @Description("Тест проверяет успешное создание продукта и проверку наличия id продукта в ответе")
    void createProduct() {

        // Arrange
        CategoryRequest categoryRequest = defaultCategoryReq();
        Response category = CATEGORY_API.createCategory(categoryRequest, getToken());
        GENERAL_API.checkStatusCode(category,201);
        String categoryID = CATEGORY_API.getCategoryIdFromResponse(category);
        ProductRequest createProductBody = defaultProductReq(categoryID);

        // Act
        Response product = PRODUCT_API.createEcommerceProduct(createProductBody, getToken());
        GENERAL_API.checkStatusCode(product,201);

        // Assert
        String productId = PRODUCT_API.getEcomProdIdFromResponse(product);
        assertThat(productId).isNotNull();
    }

    @Test
    @DisplayName("Получить екоммерс продукт по ID")
    @Description("Тест проверяет получение продукта по ID")
    void findProductById() {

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
        String resultProductName = PRODUCT_API.getEcomProdNameFromResponse(productById);
        assertThat(resultProductName).isEqualTo(createProductBody.getName());
    }

    @Test
    @DisplayName("Обновление цены екомерс продукта по ID")
    @Description("Тест проверяет изменение цены екоммерс продукта")
    void updatePriceProduct() {

        // Arrange
        CategoryRequest categoryRequest = defaultCategoryReq();
        Response category = CATEGORY_API.createCategory(categoryRequest, getToken());
        GENERAL_API.checkStatusCode(category,201);
        String categoryID = CATEGORY_API.getCategoryIdFromResponse(category);
        ProductRequest createProductBody = defaultProductReq(categoryID);
        Response product = PRODUCT_API.createEcommerceProduct(createProductBody, getToken());
        GENERAL_API.checkStatusCode(product,201);
        String productId = PRODUCT_API.getEcomProdIdFromResponse(product);

        ProductRequest updateProductBody = ProductRequest.builder()
                .price(FakeData.price())
                .category(createProductBody.getCategory())
                .build();

        // Act
        Response updateProduct = PRODUCT_API.updateEcommerceProduct(updateProductBody, getToken(), productId);
        GENERAL_API.checkStatusCode(updateProduct,200);
        Response updatedProduct = PRODUCT_API.getEcommerceProductById(productId, getToken());
        GENERAL_API.checkStatusCode(updatedProduct,200);

        // Assert
        String resultProductPrice = PRODUCT_API.getPriceEcomProdFromResponse(updatedProduct);
        assertThat(resultProductPrice).isNotEqualTo(createProductBody.getPrice());
    }

    @Test
    @DisplayName("Удаление екомерсе продукта по ID")
    @Description("Тест проверяет удаление екоммерс продукта")
    void deleteProduct() {

        // Arrange
        CategoryRequest categoryRequest = defaultCategoryReq();
        Response category = CATEGORY_API.createCategory(categoryRequest, getToken());
        String categoryID = CATEGORY_API.getCategoryIdFromResponse(category);
        ProductRequest createProductBody = defaultProductReq(categoryID);
        Response product = PRODUCT_API.createEcommerceProduct(createProductBody, getToken());
        String productId = PRODUCT_API.getEcomProdIdFromResponse(product);

        // Act
        Response deleteEcomProd = PRODUCT_API.deleteEcommerceProduct(productId, getToken());
        GENERAL_API.checkStatusCodeInVariant(deleteEcomProd, 200, 204);

        // Assert

    }
}
