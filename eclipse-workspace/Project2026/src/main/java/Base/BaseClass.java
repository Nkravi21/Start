package Base;

import java.time.Duration;

import org.openqa.selenium.WebDriver;
import org.testng.annotations.AfterClass;
import org.testng.annotations.BeforeClass;

import driver.DriverFactory;
import page.LoginPage;
import utilities.ConfigReader;

public class BaseClass {

    protected WebDriver driver;
    protected LoginPage loginPage;

//    @BeforeClass
//    public void setUp() {
//
//        driver = DriverFactory.initializeDriver(
//                ConfigReader.getproperty("browser"));
//        
//
//        driver.manage().window().maximize();
//        driver.manage().deleteAllCookies();
//        driver.manage().timeouts()
//              .implicitlyWait(Duration.ofSeconds(10));
//
//        driver.get(ConfigReader.getproperty("url"));
//
//        loginPage = new LoginPage(driver);
//        loginPage.login();
//    }
    
    @BeforeClass
    public void setUp() {

        DriverFactory.initializeDriver(
                ConfigReader.getproperty("browser"));

        driver = DriverFactory.getDriver();

        driver.manage().window().maximize();
        driver.manage().deleteAllCookies();
        driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));

        driver.get(ConfigReader.getproperty("url"));

        loginPage = new LoginPage(driver);
        loginPage.login();
    }

    @AfterClass(alwaysRun = true)
    public void tearDown() {

        if (driver != null) {
          //  driver.quit();
        }
    }
}