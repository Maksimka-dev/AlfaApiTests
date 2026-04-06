package configs;

import org.aeonbits.owner.ConfigFactory;

public class ConfigReader {
    public static final ApiCapabilities API_CAP = ConfigFactory.create(ApiCapabilities.class, System.getProperties());
}
