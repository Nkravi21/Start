package component;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

import Base.BasePage;
import utilities.WebDriverUtility;

public class TravellerComponent extends BasePage {

    private WebDriverUtility webDriverUtility;

    public TravellerComponent(WebDriver driver) {
        super(driver);
        PageFactory.initElements(driver, this);
        webDriverUtility = new WebDriverUtility(driver);
    }

    //=========================================================
    // WebElements
    //=========================================================

    @FindBy(xpath = "//span[@class='dd_poplink']")
    private WebElement travellerPopup;

    @FindBy(id = "ddlAdult")
    private WebElement adultDropdown;

    @FindBy(id = "ddlChild")
    private WebElement childDropdown;

    @FindBy(id = "ddlInfant")
    private WebElement infantDropdown;

    //=========================================================
    // Business Methods
    //=========================================================

    public void clickTravellerPopup() {
        webDriverUtility.click(travellerPopup);
    }

    public void selectPassenger(String passengerType, String value) {

        switch (passengerType.toUpperCase()) {

        case "ADULT":
            webDriverUtility.selectByValue(adultDropdown, value);
            break;

        case "CHILD":
            webDriverUtility.selectByValue(childDropdown, value);
            break;

        case "INFANT":
            webDriverUtility.selectByValue(infantDropdown, value);
            break;

        default:
            throw new IllegalArgumentException("Invalid Passenger Type : " + passengerType);
        }
    }

    public void selectTravellers(String adults, String children, String infants) {

        // Open Popup
        clickTravellerPopup();

        // Select Values
        selectPassenger("ADULT", adults);
        selectPassenger("CHILD", children);
        selectPassenger("INFANT", infants);

        // Close Popup
        clickTravellerPopup();
    }
}