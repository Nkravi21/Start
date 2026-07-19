package Leave;

import java.time.Duration;
import org.junit.Assert;
import org.openqa.selenium.*;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

public class InsertTextBox {

    public static void main(String[] args) {

        WebDriver driver = new ChromeDriver();
        driver.get("https://demoapps.qspiders.com/ui?scenario=1");
        driver.manage().window().maximize();
        driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(20));

        driver.findElement(By.xpath("//input[@placeholder='Enter your name']")).sendKeys("Ravi");
        driver.findElement(By.xpath("//input[@placeholder='Enter Your Email']")).sendKeys("rsravi70@gmail.com");
        driver.findElement(By.xpath("//input[@placeholder='Enter your password']")).sendKeys("ravL24");
        driver.findElement(By.xpath("//button[text()='Register']")).click();

        // EXPLICIT WAIT
        WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));
        WebElement registered = wait.until(
                ExpectedConditions.visibilityOfElementLocated(
                        By.xpath("//div[text()='Registered successfully']")
                )
        );

        Assert.assertEquals("Registered successfully", registered.getText());

        System.out.println("Test Passed!");

       // driver.quit();
    }
}
