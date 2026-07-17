package component;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

import Base.BasePage;
import utilities.WebDriverUtility;

public class CityComponent extends BasePage {

    private WebDriverUtility webDriverUtility;

    public CityComponent(WebDriver driver) {
        super(driver);
        PageFactory.initElements(driver, this);
        webDriverUtility = new WebDriverUtility(driver);
    }

    //=========================================================
    // Page Objects
    //=========================================================

    // From City TextBox
    @FindBy(name = "txtDepartureCity")
    private WebElement txtFromCity;

    // To City TextBox
    @FindBy(name = "txtDestinationCity")
    private WebElement txtToCity;

    // Common Suggestion
    @FindBy(id = "dynaSpan0")
    private WebElement citySuggestion;

    //=========================================================
    // Business Methods
    //=========================================================

    
    public void selectCity(String fromCity, String toCity) {

        selectCity(txtFromCity, fromCity);

        selectCity(txtToCity, toCity);
    }

    private void selectCity(WebElement cityTextBox, String city) {

        webDriverUtility.switchToHomeFrame();

        webDriverUtility.waitForVisibility(cityTextBox);

        cityTextBox.clear();

        cityTextBox.sendKeys(city);

        webDriverUtility.waitForClickable(citySuggestion);
        
        
       // 
        if (citySuggestion.isDisplayed()) {
        	
            citySuggestion.click();
        } else {
            throw new RuntimeException("City Suggestion not displayed for : " + city);
        }
    }
}