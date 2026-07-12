package Page;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;

import Base.BasePage;
import actions.ElementActions;

import components.CalendarComponent;
import components.CitySearchComponent;
import components.TravellerComponent;
import models.FlightBookingData;

public class FlightSearchPage extends BasePage {

    private final ElementActions elementActions;

    private final CitySearchComponent citySearchComponent;
    private final CalendarComponent calendarComponent;
    private final TravellerComponent travellerComponent;

    public FlightSearchPage(WebDriver driver) {
        super(driver);

        elementActions = new ElementActions(driver);
        System.out.println("Current URL : " + driver.getCurrentUrl());
        System.out.println("Current Title : " + driver.getTitle());

        citySearchComponent = new CitySearchComponent(driver);
        calendarComponent = new CalendarComponent(driver);
        travellerComponent = new TravellerComponent(driver);
    }

    // ===========================
    // Locators
    // ===========================

    private final By oneWay = By.xpath("//li[text()='One Way']");

    private final By roundTrip = By.xpath("//li[text()='Round Trip']");

    private final By multiCity = By.xpath("//li[text()='Multi City']");

    private final By searchButton =
            By.xpath("//a[normalize-space()='Search']");

    // ===========================
    // Trip Type
    // ===========================

    public void selectTripType(String tripType) {

        switch (tripType.trim().toLowerCase()) {

        case "one way":
            elementActions.click(oneWay);
            break;

        case "round trip":
            elementActions.click(roundTrip);
            break;

        case "multi city":
            elementActions.click(multiCity);
            break;

        default:
            throw new IllegalArgumentException(
                    "Invalid Trip Type : " + tripType);
        }

    }

    // ===========================
    // Get Components
    // ===========================

    public CitySearchComponent getCitySearchComponent() {
        return citySearchComponent;
    }

    public CalendarComponent getCalendarComponent() {
        return calendarComponent;
    }

    public TravellerComponent getTravellerComponent() {
        return travellerComponent;
    }

    // ===========================
    // Search Flight
    // ===========================

    public FlightResultPage clickSearch() {

        elementActions.click(searchButton);

        return new FlightResultPage(driver);

    }
    
    public FlightResultPage searchFlight(FlightBookingData data) {

        // Select Trip Type
        selectTripType(data.getTripType());

        // Select Cities
        citySearchComponent.selectCities(
                data.getFromCity(),
                data.getToCity());

        // Select Departure Date
        calendarComponent.selectDepartureDate(
                data.getDepartureDate());

        // Select Return Date only for Round Trip
        if (data.getTripType().equalsIgnoreCase("Round Trip")) {

            calendarComponent.selectReturnDate(
                    data.getReturnDate());
        }

        // Select Travellers
        travellerComponent.selectTravellers(
                data.getAdults(),
                data.getChildren(),
                data.getInfants(),
                data.getCabinClass());

        // Click Search
        return clickSearch();
    

}
}