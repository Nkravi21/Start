package actions;



import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import constants.FrameworkConstants;

public class WaitActions {

    private final WebDriver driver;
    private final WebDriverWait wait;

    public WaitActions(WebDriver driver) {
        this.driver = driver;
        this.wait = new WebDriverWait(driver,
                Duration.ofSeconds(FrameworkConstants.EXPLICIT_WAIT));
    }

    
     // Wait until element is visible
     
    public void waitForVisibility(By locator) {

        wait.until(ExpectedConditions.visibilityOfElementLocated(locator));

    }

    
     // Wait until element is clickable
    
    public void waitForClickable(By locator) {

        wait.until(ExpectedConditions.elementToBeClickable(locator));

    }

    
    // Wait until element is present
      void waitForPresence(By locator) {

        wait.until(ExpectedConditions.presenceOfElementLocated(locator));

    }

    
    //  Wait until element disappears
     
    public void waitForInvisibility(By locator) {

        wait.until(ExpectedConditions.invisibilityOfElementLocated(locator));

    }

    
     // Wait until title contains text
     
    public void waitForTitleContains(String title) {

        wait.until(ExpectedConditions.titleContains(title));

    }

    
    // Wait until URL contains text
     
    public void waitForUrlContains(String url) {

        wait.until(ExpectedConditions.urlContains(url));

    }

    
     //Wait until page is completely loaded
   
    public void waitForPageLoad() {

        wait.until(driver ->
                ((JavascriptExecutor) driver)
                        .executeScript("return document.readyState")
                        .equals("complete"));

    }

}