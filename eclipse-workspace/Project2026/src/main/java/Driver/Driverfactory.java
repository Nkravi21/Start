//package driver;
//
//import org.openqa.selenium.WebDriver;
//import org.openqa.selenium.chrome.ChromeDriver;
//import org.openqa.selenium.chrome.ChromeOptions;
//import org.openqa.selenium.edge.EdgeDriver;
//import org.openqa.selenium.firefox.FirefoxDriver;
//
//public class DriverFactory {
//
//    private DriverFactory() {}
//
//    public static WebDriver initializeDriver(String browser) {
//
//        WebDriver driver;
//
//        switch (browser.toLowerCase()) {
//
//        case "chrome":
//
//            ChromeOptions options = new ChromeOptions();
//
//            // Launch browser in Guest Mode
//            options.addArguments("--guest");
//
//            // Optional Arguments
//            options.addArguments("--start-maximized");
//            options.addArguments("--disable-notifications");
//            options.addArguments("--disable-popup-blocking");
//            options.addArguments("--disable-infobars");
//
//            driver = new ChromeDriver(options);
//            break;
//
//        case "edge":
//            driver = new EdgeDriver();
//            break;
//
//        case "firefox":
//            driver = new FirefoxDriver();
//            break;
//
//        default:
//            throw new IllegalArgumentException(
//                    "Unsupported Browser : " + browser);
//        }
//
//        return driver;
//    }
//}



package driver;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.chrome.ChromeOptions;
import org.openqa.selenium.edge.EdgeDriver;
import org.openqa.selenium.firefox.FirefoxDriver;

public class DriverFactory {

    private DriverFactory() {}

    private static ThreadLocal<WebDriver> driver = new ThreadLocal<>();

    public static void initializeDriver(String browser) {

        WebDriver webDriver;

        if (browser.equalsIgnoreCase("chrome")) {

            ChromeOptions options = new ChromeOptions();
            options.addArguments("--guest");
            options.addArguments("--start-maximized");
            options.addArguments("--disable-notifications");
            options.addArguments("--disable-popup-blocking");
            options.addArguments("--disable-infobars");

            webDriver = new ChromeDriver(options);

        } else if (browser.equalsIgnoreCase("edge")) {

            webDriver = new EdgeDriver();

        } else if (browser.equalsIgnoreCase("firefox")) {

            webDriver = new FirefoxDriver();

        } else {

            throw new IllegalArgumentException("Unsupported Browser : " + browser);
        }

        driver.set(webDriver);
    }

    public static WebDriver getDriver() {
        return driver.get();
    }

    public static void quitDriver() {

        if (driver.get() != null) {
            driver.get().quit();
            driver.remove();
        }
    }
}