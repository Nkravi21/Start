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

    public HomePage(WebDriver driver)  {
        super(driver);
        
        
        webDriverUtility = new WebDriverUtility(driver);
    }

    //=================================================
    // Page Objects
    //=================================================

    // Traveller Name
    @FindBy(xpath = "//input[@placeholder='Search by Traveller Name, Corporate Name, Employee ID, Phone, Email']")
    private WebElement TravellerNametxtbox;
    
    @FindBy(xpath="//tr[@id='54136']/td[text()='Mohit QL']")
    private WebElement Travelsuggestion;

    // Trip Type
    @FindBy(xpath = "//input[@id='optradio1']")
    private WebElement btnOneWay;

    @FindBy(xpath = "//span[@id='lblRoundTrip']")
    private WebElement btnReturn;
    
    @FindBy(xpath = "//span[@id='lblDirectBooking']")
    private WebElement btnDirectbooking;
    
    //policy
    @FindBy(xpath="//select[@id='ddlpolicy']")
    private WebElement policyDropdown;
//    
//    @FindBy(xpath="//option[text()='AIR - AIR Policy']")
//    private WebElement policytext;
   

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

        webDriverUtility.waitForClickable(TravellerNametxtbox);
        
   
        TravellerNametxtbox.sendKeys(travellerName);
        Travelsuggestion.click();
    }

    private void selectTripType(String tripType) {

        // webDriverUtility.switchToHomeFrame();

        if ("OneWay".equalsIgnoreCase(tripType)) {
            btnOneWay.click();

        } else if ("Return".equalsIgnoreCase(tripType)) {
            btnReturn.click();

        } else {
            throw new IllegalArgumentException("Invalid Trip Type: " + tripType);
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

        // switchToHomeFrame();

        if ("Business Travel".equalsIgnoreCase(travelType)) {
            rdbBusiness.click();

        } else {
            throw new IllegalArgumentException("Invalid Travel Type: " + travelType);
        }
    }

    private void selectPassengerType(String passengerType) {

       // webDriverUtility.switchToHomeFrame();

    	if ("Individual".equalsIgnoreCase(passengerType)) {
    	    rdoIndividual.click();

    	} else if ("Dependent".equalsIgnoreCase(passengerType)) {
    		
    		 webDriverUtility.waitForClickable(rdoDependent);
    	    rdoDependent.click();
    	    System.out.println("Dependent Selected : " + rdoDependent.isSelected());
            System.out.println("Individual Selected : " + rdoIndividual.isSelected());


    	} else if ("Multipassenger".equalsIgnoreCase(passengerType)) {
    	    rdoMultipassenger.click();

    	} else {
    	    System.out.println("Invalid Passenger Type: " + passengerType);
    	}    }

    

   

    //=================================================
    // Complete Business Flow
    //=================================================

    public FlightResultPage searchFlight(FlightBookingData data) throws Throwable {
    	
    	
    	enterTravellerName(data.getTravellerName());
    	
    	
    	
    	 selectTravelType(data.getTravelType());
    	 
    	 selectPassengerType(data.getPassengerType());
    	
        selectTripType(data.getTripType());

       
          selectPolicy(data.getPolicy());

        

        FlightSearchPage flightSearchPage = new FlightSearchPage(driver);

        return flightSearchPage.searchFlight(data);
    }
        

       
    
}