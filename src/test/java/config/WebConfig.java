import org.aeonbits.owner.Config;
import org.aeonbits.owner.Config.Sources;
import org.aeonbits.owner.ConfigFactory;

public interface WebConfig extends Config {

    @Key("runType")
    @DefaultValue("local")
    String runType();

    @Key("browser")
    String browser();

    @Key("browserVersion")
    String browserVersion();

    @Key("remoteUrl")
    String remoteUrl();

    @Key("selenoidUser")
    String selenoidUser();

    @Key("selenoidPassword")
    String selenoidPassword();

    static WebConfig load() {
        String runType = System.getProperty("runType", "local");
        if ("remote".equalsIgnoreCase(runType)) {
            return ConfigFactory.create(WebConfig.class, System.getProperty("user.dir") + "/src/test/resources/remote.properties");
        } else {
            return ConfigFactory.create(WebConfig.class, System.getProperty("user.dir") + "/src/test/resources/local.properties");
        }
    }
}