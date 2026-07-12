package Test;

import org.testng.annotations.Test;

import Base.BaseTest;
import Page.FlightResultPage;
import Page.FlightSearchPage;
import Page.HomePage;
import models.FlightBookingData;
import utilities.ExcelUtil;

public class FlightSearchTest extends BaseTest {

    
    @Test
    public void verifyFlightSearch(){

        ExcelUtil.openExcel("FlightBookingData");

        FlightBookingData data =
                ExcelUtil.getFlightBookingData("TC001");

        HomePage homePage = new HomePage(driver);

        FlightSearchPage searchPage =
                homePage.clickFlights();

        searchPage.searchFlight(data);

    

        // Validation
        System.out.println("Flight Search Completed Successfully");

        // Close Excel
        ExcelUtil.closeExcel();
    }
}