package tests;

import org.junit.jupiter.api.Test;

import static com.codeborne.selenide.Condition.text;
import static com.codeborne.selenide.Selenide.*;

public class GitHubTest {

    @Test
    void shouldBeThePageEnterprizeTest() {
        open("/");
        $x("//button[contains(text(),'Solutions')]").hover();
        $x("//a[contains(text(),'Enterprise')]").click();
        $("h1#hero-section-brand-heading").shouldHave(text("The AI-powered developer platform"));
    }
}
