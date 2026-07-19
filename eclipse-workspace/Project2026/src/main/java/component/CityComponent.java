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
    private WebElement cityFromSuggestion;
    
    @FindBy(xpath="//p[text()='Muscat, Oman - Seeb (MCT)']")
    private WebElement cityToSuggestion;
        

    //=========================================================
    // Business Methods
    //=========================================================

    
    public void selectCity(String fromCity) {

        selectCity1(txtFromCity, fromCity);

       // selectCity(txtToCity, toCity);
    }

    private void selectCity1(WebElement txtFromCity, String city) {

        webDriverUtility.switchToHomeFrame();

        webDriverUtility.waitForVisibility(txtFromCity);

        txtFromCity.clear();

        txtFromCity.sendKeys(city);

        webDriverUtility.waitForClickable(cityFromSuggestion);
        
        
       // 
        if (cityFromSuggestion.isDisplayed()) {
        	
        	cityFromSuggestion.click();
        } else {
            throw new RuntimeException("City Suggestion not displayed for : " + city);
        }
    }
    public void selectTOCity(String toCity) {

        selectToCity1(txtToCity, toCity);
    }
    
    private void selectToCity1(WebElement txtToCity, String city1) {

        webDriverUtility.switchToHomeFrame();

        webDriverUtility.waitForVisibility(txtToCity);

        txtToCity.clear();

        txtToCity.sendKeys(city1);

        webDriverUtility.waitForClickable(cityToSuggestion);
        
        
       // 
        if (cityToSuggestion.isDisplayed()) {
        	
        	cityToSuggestion.click();
        } else {
            throw new RuntimeException("City Suggestion not displayed for : " + city1);
        }
    }
}