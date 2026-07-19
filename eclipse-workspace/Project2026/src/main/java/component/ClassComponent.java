package component;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

import Base.BasePage;
import utilities.WebDriverUtility;

public class ClassComponent extends BasePage {

    private WebDriverUtility webDriverUtility;

    public ClassComponent(WebDriver driver) {
        super(driver);
        PageFactory.initElements(driver, this);
        webDriverUtility = new WebDriverUtility(driver);
    }

    //=========================================
    // WebElements
    //=========================================

    @FindBy(xpath = "//select[@name='ddlClass']")
    private WebElement classDropdown;

    //=========================================
    // Business Method
    //=========================================

    public void selectClass(String travelClass) {
    	classDropdown.click();
        webDriverUtility.selectByVisibleText(classDropdown, travelClass);

    }

}