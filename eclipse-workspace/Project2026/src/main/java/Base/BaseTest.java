package Base;

import org.openqa.selenium.WebDriver;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.BeforeMethod;

import Driver.Driverfactory;
import Driver.Driverfactory;


public class BaseTest {


    protected WebDriver driver;


    @BeforeMethod(alwaysRun = true)
    public void setup() {

        Driverfactory.initDriver();

        driver = Driverfactory.getDriver();

    }


    @AfterMethod(alwaysRun = true)
    public void tearDown() {

        Driverfactory.quitDriver();

    }

}