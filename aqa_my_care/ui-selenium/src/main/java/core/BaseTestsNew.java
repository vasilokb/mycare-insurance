package core;

import org.junit.jupiter.api.AfterAll;
import org.junit.jupiter.api.BeforeAll;
import utils.DriverSingleton;

public class BaseTestsNew {

    @BeforeAll
    public static void setUp() {
        DriverSingleton.getDriver().get("http://172.17.1.36/");
    }

    @AfterAll
    public static void tearDown() {
        DriverSingleton.quitDriver();
    }
}
