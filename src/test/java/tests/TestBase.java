package tests;

import com.codeborne.selenide.Configuration;
import io.restassured.RestAssured;
import org.aeonbits.owner.ConfigFactory;
import org.junit.jupiter.api.BeforeAll;
import org.openqa.selenium.remote.DesiredCapabilities;

import java.util.Map;


public class TestBase {

    static WebConfig config = ConfigFactory.create(WebConfig.class, System.getProperties());

    @BeforeAll
    static void setup() {
        Configuration.baseUrl = "https://demoqa.com";
        RestAssured.baseURI = "https://demoqa.com";
        Configuration.pageLoadStrategy = "eager";

        Configuration.browser = config.browser();
        Configuration.browserVersion = config.browserVersion();

        if ("remote".equalsIgnoreCase(config.runType())) {
            String remoteUrlWithAuth = String.format("https://%s:%s@%s",
                    config.selenoidUser(),
                    config.selenoidPassword(),
                    config.remoteUrl().replaceAll("https?://", ""));

            Configuration.remote = remoteUrlWithAuth;

            DesiredCapabilities capabilities = new DesiredCapabilities();
            capabilities.setCapability("selenoid:options", Map.of(
                    "enableVNC", true,
                    "enableVideo", true
            ));
            Configuration.browserCapabilities = capabilities;
        } else {
            Configuration.remote = null;
            Configuration.browserCapabilities = null;
        }
    }
}