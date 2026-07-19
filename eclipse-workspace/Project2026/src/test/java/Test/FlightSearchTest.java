package Test;

import listeners.TestListener;

import org.testng.ITestListener;
import org.testng.annotations.Listeners;
import org.testng.annotations.Test;

import Base.BaseClass;

import modeles.FlightBookingData;
import page.FlightResultPage;
import page.HomePage;
import page.TravellerDetailsPage;
import utilities.DataProviderUtil;
@Listeners(TestListener.class)
public class FlightSearchTest extends BaseClass {

    @Test(
        dataProvider = "flightData",
        dataProviderClass = DataProviderUtil.class
    )
    public void verifyFlightSearch(FlightBookingData data) throws Throwable {

        System.out.println("Executing Test Data : " + data);

        // Home Page
        HomePage homePage = new HomePage(driver);

        // Search Flight
        FlightResultPage flightResultPage = homePage.searchFlight(data);

        // Book OMAN AIR Flight
        flightResultPage.bookNow();
        
        
 

        System.out.println("Flight Search and Booking Completed Successfully");
        
        
        TravellerDetailsPage travellerDetailsPage = new TravellerDetailsPage(driver);

        travellerDetailsPage.enterDestinationPhone(data.getDestinationPhoneNumber());
        travellerDetailsPage.enterLpo(data.getLpo());
    }
}