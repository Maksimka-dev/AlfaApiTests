
package specs;

import io.qameta.allure.restassured.AllureRestAssured;
import io.restassured.builder.RequestSpecBuilder;
import io.restassured.filter.log.LogDetail;
import io.restassured.filter.log.ResponseLoggingFilter;
import io.restassured.specification.RequestSpecification;
import io.restassured.http.ContentType;

import static configs.ConfigReader.API_CAP;

public class Specs {
    public static RequestSpecification req(ContentType contentType) {
        return new RequestSpecBuilder()
                .log(LogDetail.ALL)
                .addFilter(new ResponseLoggingFilter())
                .addFilter(new AllureRestAssured())
                .setContentType(contentType)
                .setBaseUri(API_CAP.baseUrl() + API_CAP.apiVersion())
                .build();
    }
}
