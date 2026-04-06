
package models;

import lombok.Builder;
import lombok.Getter;

import java.io.File;
import java.util.ArrayList;
import java.util.List;

@Builder(toBuilder = true)
@Getter
public class ProductRequest {
    private String name;
    private String description;
    private String price;
    private String stock;
    private String category;
    private File mainImage;

    @Builder.Default
    private List<File> subImages = new ArrayList<>();
}
