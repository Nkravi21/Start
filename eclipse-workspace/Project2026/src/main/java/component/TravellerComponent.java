package component;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

import Base.BasePage;
import modeles.FlightBookingData;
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

    private void selectPassenger(String passengerType, String value) {

        if (passengerType.equalsIgnoreCase("ADULT")) {

            webDriverUtility.selectByValue(adultDropdown, value);

        } else if (passengerType.equalsIgnoreCase("CHILD")) {

            webDriverUtility.selectByValue(childDropdown, value);

        } else if (passengerType.equalsIgnoreCase("INFANT")) {

            webDriverUtility.selectByValue(infantDropdown, value);

        } else {

            throw new IllegalArgumentException("Invalid Passenger Type : " + passengerType);
        }
    }

//    public void selectTravellers(String adults, String children, String infants) {
//
//        // Open Popup
//        clickTravellerPopup();
//
//        // Select Values
////        selectPassenger("ADULT", adults);
////        selectPassenger("CHILD", children);
////        selectPassenger("INFANT", infants);
//
//        // Close Popup
//        clickTravellerPopup();
//    }
    
    public void selectPassengers(FlightBookingData data) {

        clickTravellerPopup();

        if ("Individual".equalsIgnoreCase(data.getPassengerType())) {

            // Only click 1 Traveller. Do not select any dropdowns.
            return;

        } else if ("Multipassenger".equalsIgnoreCase(data.getPassengerType())) {

            webDriverUtility.selectByValue(adultDropdown, data.getAdults());

            if (driver.findElements(By.id("ddlChild")).size() > 0) {
                webDriverUtility.selectByValue(childDropdown, data.getChildren());
            }

            if (driver.findElements(By.id("ddlInfant")).size() > 0) {
                webDriverUtility.selectByValue(infantDropdown, data.getInfants());
            }

    }
    
    
    
    }
}
    
    
