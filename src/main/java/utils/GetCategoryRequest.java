package utils;

import models.CategoryRequest;

public class GetCategoryRequest {
    public static CategoryRequest defaultCategoryReq() {
        return CategoryRequest.builder()
                .name(FakeData.categoryName())
                .build();
    }
}
