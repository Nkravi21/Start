package driver;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.chrome.ChromeOptions;
import org.openqa.selenium.edge.EdgeDriver;
import org.openqa.selenium.firefox.FirefoxDriver;

public class DriverFactory {

    private DriverFactory() {}

    public static WebDriver initializeDriver(String browser) {

        WebDriver driver;

        switch (browser.toLowerCase()) {

        case "chrome":

            ChromeOptions options = new ChromeOptions();

            // Launch browser in Guest Mode
            options.addArguments("--guest");

            // Optional Arguments
            options.addArguments("--start-maximized");
            options.addArguments("--disable-notifications");
            options.addArguments("--disable-popup-blocking");
            options.addArguments("--disable-infobars");

            driver = new ChromeDriver(options);
            break;

        case "edge":
            driver = new EdgeDriver();
            break;

        case "firefox":
            driver = new FirefoxDriver();
            break;

        default:
            throw new IllegalArgumentException(
                    "Unsupported Browser : " + browser);
        }

        return driver;
    }
}