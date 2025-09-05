package tests;

import config.ProjectConfiguration;
import org.junit.jupiter.api.BeforeAll;

public class TestBase {

    @BeforeAll
    public static void setUp() {
        ProjectConfiguration.configure();
    }
}
