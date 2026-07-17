package page;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

import Base.BasePage;
import modeles.FlightBookingData;
import utilities.WebDriverUtility;

public class HomePage extends BasePage {

    private WebDriverUtility webDriverUtility;

    public HomePage(WebDriver driver) {
        super(driver);
        
        webDriverUtility = new WebDriverUtility(driver);
    }

    //=================================================
    // Page Objects
    //=================================================

    // Traveller Name
    @FindBy(xpath = "//input[@placeholder='Search by Traveller Name, Corporate Name, Employee ID, Phone, Email']")
    private WebElement TravellerNametxtbox;

    // Trip Type
    @FindBy(xpath = "//input[@id='optradio1' and @value='BTC']")
    private WebElement btnOneWay;

    @FindBy(xpath = "//span[@id='lblRoundTrip']")
    private WebElement btnReturn;
    
    @FindBy(xpath = "//span[@id='lblDirectBooking']")
    private WebElement btnDirectbooking;
    
    //policy
    @FindBy(xpath="//select[@id='ddlpolicy']")
    private WebElement policyDropdown;

    // Travel Type
    @FindBy(xpath = "//input[@id='optradio' and @value='BTC']")
    private WebElement rdbBusiness;

    @FindBy(xpath = "//input[@id='optradio' and @value='PTC']")
    private WebElement rdbPersonal;

    // Passenger Type
    @FindBy(xpath = "//input[@id='optradio1' and @value='BTC']")
    private WebElement rdoIndividual;

    @FindBy(xpath = "//input[@id='optradio1' and @value='FTC']")
    private WebElement rdoDependent;
    
    @FindBy(xpath = "//input[@id='optradio1' and @value='MTP']")
    private WebElement rdoMultipassenger;

    
    

    

    //=================================================
    // Business Methods
    //=================================================

    public void enterTravellerName(String travellerName) {

        webDriverUtility.switchToHomeFrame();

        webDriverUtility.waitForVisibility(TravellerNametxtbox);

        TravellerNametxtbox.clear();
        TravellerNametxtbox.sendKeys(travellerName);
    }

    private void selectTripType(String tripType) {

       // webDriverUtility.switchToHomeFrame();

        switch (tripType.toLowerCase()) {

        case "oneway":
            btnOneWay.click();
            break;

        case "return":
            btnReturn.click();
            break;

        default:
            throw new IllegalArgumentException("Invalid Trip Type : " + tripType);
        }
    }

    
    /**
     * Select Policy
     */
    public void selectPolicy(String policy) {

        //webDriverUtility.switchToHomeFrame();

        webDriverUtility.selectByVisibleText(policyDropdown, policy);
    }
    
    private void selectTravelType(String travelType) {

       //switchToHomeFrame();

        switch (travelType.toLowerCase()) {

        case "business":
        	rdbBusiness.click();
            break;

      

        default:
            throw new IllegalArgumentException("Invalid Travel Type : " + travelType);
        }
    }

    private void selectPassengerType(String passengerType) {

       // webDriverUtility.switchToHomeFrame();

        switch (passengerType.toLowerCase()) {

        case "individual":
            rdoIndividual.click();
            break;

        case "dependent":
            rdoDependent.click();
            break;
        case "Multipassenger":
        	rdoMultipassenger.click();

        default:
            throw new IllegalArgumentException("Invalid Passenger Type : " + passengerType);
        }
    }

    

   

    //=================================================
    // Complete Business Flow
    //=================================================

    public FlightResultPage searchFlight(FlightBookingData data) {

        selectTripType(data.getTripType());

        enterTravellerName(data.getTravellerName());

        selectPolicy(data.getPolicy());

        selectTravelType(data.getTravelClass());

        selectPassengerType(data.getPassengerType());

        FlightSearchPage flightSearchPage = new FlightSearchPage(driver);

        return flightSearchPage.searchFlight(data);
    }
        

       
    
}