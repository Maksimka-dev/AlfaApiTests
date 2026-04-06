import api.CategoryApi;
import api.GeneralApi;
import api.ProductApi;

public class BaseTest {
    protected static final ProductApi PRODUCT_API = new ProductApi();
    protected static final CategoryApi CATEGORY_API = new CategoryApi();
    protected static final GeneralApi GENERAL_API = new GeneralApi();
}
