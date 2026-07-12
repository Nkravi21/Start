package actions;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;

public class ElementActions {

    private final WebDriver driver;
    private final WaitActions waitActions;

    public ElementActions(WebDriver driver) {

        this.driver = driver;
        this.waitActions = new WaitActions(driver);

    }

    /**
     * Click Element
     */
    public void click(By locator) {

        waitActions.waitForClickable(locator);
        driver.findElement(locator).click();

    }

    /**
     * Enter Text
     */
    public void type(By locator, String text) {

        waitActions.waitForVisibility(locator);

        WebElement element = driver.findElement(locator);

        element.clear();
        element.sendKeys(text);

    }

    /**
     * Clear Text
     */
    public void clear(By locator) {

        waitActions.waitForVisibility(locator);
        driver.findElement(locator).clear();

    }

    /**
     * Get Text
     */
    public String getText(By locator) {

        waitActions.waitForVisibility(locator);
        return driver.findElement(locator).getText();

    }

    /**
     * Get Attribute
     */
    public String getAttribute(By locator, String attribute) {

        waitActions.waitForVisibility(locator);
        return driver.findElement(locator).getAttribute(attribute);

    }

    /**
     * Check Displayed
     */
    public boolean isDisplayed(By locator) {

        waitActions.waitForVisibility(locator);
        return driver.findElement(locator).isDisplayed();

    }

    /**
     * Check Enabled
     */
    public boolean isEnabled(By locator) {

        waitActions.waitForVisibility(locator);
        return driver.findElement(locator).isEnabled();

    }

    /**
     * Check Selected
     */
    public boolean isSelected(By locator) {

        waitActions.waitForVisibility(locator);
        return driver.findElement(locator).isSelected();

    }

    /**
     * Find Element
     */
    public WebElement findElement(By locator) {

        waitActions.waitForPresence(locator);
        return driver.findElement(locator);

    }

}