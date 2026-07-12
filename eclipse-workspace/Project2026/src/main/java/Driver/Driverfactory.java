package Driver;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

import utilities.ConfigReader;

public class Driverfactory {

    private static WebDriver driver;


    public static void initDriver() {

        driver = new ChromeDriver();

        driver.manage().window().maximize();
        
        driver.get(ConfigReader.getproperty("url"));

    }


    public static WebDriver getDriver() {

        return driver;
    }


    public static void quitDriver() {

        if(driver != null) {
            driver.quit();
            driver = null;
        }
    }
}