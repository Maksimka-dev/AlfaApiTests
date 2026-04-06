package models;

import lombok.Builder;
import lombok.Getter;

@Builder
@Getter
public class CategoryRequest {
    private String name;
}
