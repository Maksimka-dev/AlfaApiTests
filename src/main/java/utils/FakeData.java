
package utils;

import com.github.javafaker.Faker;

import java.io.File;
import java.util.List;

public class FakeData {
    static Faker faker = new Faker();

    public static String productName() { return faker.commerce().productName(); }
    public static String price() { return String.valueOf(faker.number().numberBetween(10,1000)); }
    public static String description() { return faker.lorem().sentence(); }
    public static String stock() { return String.valueOf(faker.number().numberBetween(1,100)); }
    public static File mainImage() { return new File("src/test/resources/jpg/test.jpg"); }
    public static List<File> subImages() { return List.of(
            new File("src/test/resources/jpg/test.jpg"),
            new File("src/test/resources/jpg/test.jpg")); }

    public static String categoryName() { return faker.commerce().department(); }

    public static String email() { return faker.internet().emailAddress(); }
    public static String userName() { return faker.name().username(); }
    public static String password() { return "Pass123!"; }
    public static String role() { return "ADMIN"; }
}