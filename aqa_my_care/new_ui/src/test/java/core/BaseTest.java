package core;

import com.codeborne.selenide.WebDriverRunner;
import configuration.DriverConfiguration;
import constants.DriverType;
import org.junit.jupiter.api.AfterAll;
import org.junit.jupiter.api.BeforeAll;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;


public abstract class BaseTest {

    private static final Logger LOGGER = LoggerFactory.getLogger(BaseTest.class);

    @BeforeAll
    public static void setUp() {
        LOGGER.info("Setting up driver configuration...");
        DriverConfiguration.setUpDriverConfiguration(DriverType.CHROME);
    }

    @AfterAll
    public static void tearDown() {
        LOGGER.info("Tearing down driver session...");
        WebDriverRunner.closeWebDriver();

    }
}