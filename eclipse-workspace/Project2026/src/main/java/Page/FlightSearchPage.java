package page;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

import Base.BasePage;
import component.CalendarComponent;
import component.CityComponent;
import component.ClassComponent;
import component.SupplierComponent;
import component.TravellerComponent;
import modeles.FlightBookingData;
import utilities.WebDriverUtility;

public class FlightSearchPage extends BasePage {

    private WebDriverUtility webDriverUtility;

    // Components
    private CityComponent cityComponent;
    private CalendarComponent calendarComponent;
    private TravellerComponent travellerComponent;
    private ClassComponent classComponent;
    private SupplierComponent supplierComponent;


    public FlightSearchPage(WebDriver driver) {
        super(driver);

        
    
        webDriverUtility = new WebDriverUtility(driver);

        cityComponent = new CityComponent(driver);
        calendarComponent = new CalendarComponent(driver);
        travellerComponent = new TravellerComponent(driver);
        classComponent = new ClassComponent(driver);
        supplierComponent = new SupplierComponent(driver);
    }


    //=========================================================
    // WebElements
    //=========================================================

    @FindBy(id = "btnSearch")
    private WebElement searchFlightButton;



    //=========================================================
    // Business Method
    //=========================================================

    public FlightResultPage searchFlight(FlightBookingData data) {


        // Select From and To City
        cityComponent.selectCity(
                data.getFromCity(),
                data.getToCity()
        );


        // Select Departure Date
        calendarComponent.selectDepartureDate(
                data.getDepartureDate()
        );


        // Select Return Date
        if (data.getReturnDate() != null
                && !data.getReturnDate().trim().isEmpty()) {

            calendarComponent.selectReturnDate(
                    data.getReturnDate()
            );
        }


        // Select Traveller Details
        travellerComponent.selectTravellers(
                data.getAdults(),
                data.getChildren(),
                data.getInfants()
        );


        // Select Class
        classComponent.selectClass(
                data.getTravelClass()
        );


        // Select Supplier
        supplierComponent.selectSupplier(
                data.getSupplier()
        );


        // Click Search Button
        webDriverUtility.click(searchFlightButton);


        return new FlightResultPage(driver);
    }

}