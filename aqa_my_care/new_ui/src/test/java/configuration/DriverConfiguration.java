package configuration;

import com.codeborne.selenide.Configuration;
import constants.DriverConstants;
import constants.DriverType;
import org.openqa.selenium.chrome.ChromeOptions;
import org.openqa.selenium.firefox.FirefoxOptions;
import org.openqa.selenium.safari.SafariOptions;

import java.awt.*;

public class DriverConfiguration {

    public static void setUpDriverConfiguration(DriverType driverType) {
        Configuration.headless = DriverConstants.HEADLESS_MODE;
        Configuration.timeout = DriverConstants.TIMEOUT;
        Configuration.downloadsFolder = DriverConstants.DOWNLOAD_FOLDER;
        Configuration.browserSize = "1920x1080";

//        if (DriverConstants.START_MAXIMIZED && !DriverConstants.HEADLESS_MODE) {
//            Configuration.browserSize = 1920х1080ж
////            Configuration.browserSize = getScreenResolution();
//        }

        switch (driverType) {
            case CHROME:
                Configuration.browser = DriverConstants.CHROME_DRIVER;
                Configuration.browserCapabilities = new ChromeOptions()
                        .addArguments(DriverConstants.ENABLE_AUTOMATION)
                        .addArguments(DriverConstants.START_MAXIMIZED)
                        .addArguments(DriverConstants.NO_SANDBOX)
                        .addArguments(DriverConstants.REMOTE_ALLOW_ORIGINS)
                        .addArguments(DriverConstants.DISABLE_DEV_SHM_USAGE)
                        .addArguments(DriverConstants.DISABLE_NOTIFICATIONS)
                        .addArguments(DriverConstants.DISABLE_GPU)
                        .addArguments(DriverConstants.DISABLE_WEB_SECURITY)
                        .addArguments(DriverConstants.IGNORE_CERTIFICATE_ERRORS)
                        .addArguments(DriverConstants.SILENT)
                        .addArguments(DriverConstants.INCOGNITO_MODE_ON)
                        .setAcceptInsecureCerts(true);
                break;
            case FIREFOX:
                Configuration.browser = DriverConstants.FIREFOX_DRIVER;
                Configuration.browserCapabilities = new FirefoxOptions()
                        .addArguments(DriverConstants.ENABLE_AUTOMATION)
                        .addArguments(DriverConstants.NO_SANDBOX)
                        .addArguments(DriverConstants.DISABLE_DEV_SHM_USAGE)
                        .addArguments(DriverConstants.DISABLE_NOTIFICATIONS)
                        .addArguments(DriverConstants.DISABLE_GPU)
                        .addArguments(DriverConstants.DISABLE_WEB_SECURITY)
                        .addArguments(DriverConstants.IGNORE_CERTIFICATE_ERRORS)
                        .addArguments(DriverConstants.SILENT);
                break;
            case SAFARI:
                Configuration.browser = DriverConstants.SAFARI_DRIVER;
                SafariOptions safariOptions = new SafariOptions();
                safariOptions.setCapability(DriverConstants.SAFARI_CLEAN_SESSION, true);
                Configuration.browserCapabilities = safariOptions;
                break;
            default:
                throw new IllegalArgumentException("DriverType [" + driverType + "] is not supported.");
        }
    }

    private static String getScreenResolution() {
        Dimension screenSize = Toolkit.getDefaultToolkit().getScreenSize();
        String resolution = screenSize.width + "x" + screenSize.height;
        return resolution;
    }
}