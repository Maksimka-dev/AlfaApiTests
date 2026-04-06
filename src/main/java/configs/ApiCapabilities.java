package configs;

import org.aeonbits.owner.Config;

@Config.LoadPolicy(Config.LoadType.MERGE)
@Config.Sources({
        "system:properties",
        "classpath:api.properties",
})
public interface ApiCapabilities  extends Config {

    @Key("baseUrl")
    String baseUrl();

    @Key("apiVersion")
    String apiVersion();

    @Key("userRegister")
    String userRegister();

    @Key("userLogin")
    String userLogin();

    @Key("ecomProduct")
    String ecomProduct();

    @Key("publicProduct")
    String publicProduct();

    @Key("ecomCategory")
    String ecomCategory();
}
