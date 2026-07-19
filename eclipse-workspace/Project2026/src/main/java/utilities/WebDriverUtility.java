package utilities;

import java.time.Duration;
import java.util.Set;

import org.openqa.selenium.Alert;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.Keys;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.interactions.Actions;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.Select;
import org.openqa.selenium.support.ui.WebDriverWait;

public class WebDriverUtility {

    private WebDriver driver;
    private WebDriverWait wait;
    private Actions action;

    public WebDriverUtility(WebDriver driver) {
        this.driver = driver;
        wait = new WebDriverWait(driver, Duration.ofSeconds(20));
        action = new Actions(driver);
    }

    // **************** WAIT METHODS ****************

    public void waitForVisibility(WebElement element) {
        wait.until(ExpectedConditions.visibilityOf(element));
    }

    public void waitForClickable(WebElement element) {
        wait.until(ExpectedConditions.elementToBeClickable(element));
    }

    public void waitForInvisibility(WebElement element) {
        wait.until(ExpectedConditions.invisibilityOf(element));
    }

    public void waitForTitleContains(String title) {
        wait.until(ExpectedConditions.titleContains(title));
    }

    // **************** ELEMENT METHODS ****************

    public void click(WebElement element) {
        waitForClickable(element);
        element.click();
    }

    public void sendKeys(WebElement element, String value) {
        waitForVisibility(element);
        element.clear();
        element.sendKeys(value);
    }

    public void clear(WebElement element) {
        element.clear();
    }

    public String getText(WebElement element) {
        waitForVisibility(element);
        return element.getText();
    }

    public boolean isDisplayed(WebElement element) {
        return element.isDisplayed();
    }

    public boolean isSelected(WebElement element) {
        return element.isSelected();
    }

    // **************** DROPDOWN ****************

    public void selectByVisibleText(WebElement element, String text) {
        new Select(element).selectByVisibleText(text);
    }

    public void selectByValue(WebElement element, String value) {
        new Select(element).selectByValue(value);
    }

    public void selectByIndex(WebElement element, int index) {
        new Select(element).selectByIndex(index);
    }

    // **************** ACTIONS ****************

    public void moveToElement(WebElement element) {
        action.moveToElement(element).perform();
    }

    public void doubleClick(WebElement element) {
        action.doubleClick(element).perform();
    }

    public void clickdropdown(WebElement element) {
        action.sendKeys(element);
    }
    
    
    
    public void rightClick(WebElement element) {
        action.contextClick(element).perform();
    }

    public void dragAndDrop(WebElement source, WebElement target) {
        action.dragAndDrop(source, target).perform();
    }

    public void pressEnter() {
        action.sendKeys(Keys.ENTER).perform();
    }

    public void pressTab() {
        action.sendKeys(Keys.TAB).perform();
    }

    public void pressArrowDown() {
        action.sendKeys(Keys.ARROW_DOWN).perform();
    }

    // **************** JAVASCRIPT ****************

    public void jsClick(WebElement element) {
        ((JavascriptExecutor) driver)
                .executeScript("arguments[0].click();", element);
    }

    public void scrollIntoView(WebElement element) {
        ((JavascriptExecutor) driver)
                .executeScript("arguments[0].scrollIntoView(true);", element);
    }

    public void scrollToBottom() {
        ((JavascriptExecutor) driver)
                .executeScript("window.scrollTo(0,document.body.scrollHeight)");
    }

    public void scrollToTop() {
        ((JavascriptExecutor) driver)
                .executeScript("window.scrollTo(0,0)");
    }

    // **************** ALERT ****************

    public void acceptAlert() {
        Alert alert = wait.until(ExpectedConditions.alertIsPresent());
        alert.accept();
    }

   
    
    // **************** FRAME ****************

    public void switchToHomeFrame() {

       driver.switchTo().defaultContent();

        driver.switchTo().frame("login");
        driver.switchTo().frame("main");
       driver.switchTo().frame("frm2");
    }

    public void switchToMainFrame() {
        driver.switchTo().defaultContent();
        driver.switchTo().frame("login");
        driver.switchTo().frame("main");
    }
    

    // ----- PAGE ---

    public String getTitle() {
        return driver.getTitle();
    }

   
}