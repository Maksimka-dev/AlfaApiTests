package utils;

import models.ProductRequest;

public class GetProductRequest {
    public static ProductRequest defaultProductReq(String categoryId) {
        return ProductRequest.builder()
                .name(FakeData.productName())
                .description(FakeData.description())
                .price(FakeData.price())
                .stock(FakeData.stock())
                .category(categoryId)
                .mainImage(FakeData.mainImage())
                .subImages(FakeData.subImages())
                .build();
    }
}
