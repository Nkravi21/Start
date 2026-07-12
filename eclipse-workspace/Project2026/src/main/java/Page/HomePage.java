package Page;
import Page.FlightSearchPage;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;

import Base.BasePage;
import actions.ElementActions;

public class HomePage extends BasePage {

    private final ElementActions elementActions;

    public HomePage(WebDriver driver) {
        super(driver);
        elementActions = new ElementActions(driver);
    }

    // ============================
    // Locators
    // ============================

    private final By flightsTab = By.xpath("//li[@data-cy='menu_Flights']");

    private final By fromCity = By.xpath("//label[@for='fromCity']");

    private final By toCity = By.xpath("//label[@for='toCity']");

    private final By departureDate = By.xpath("//label[@for='departure']");

    private final By travellers = By.xpath("//label[@for='travellers']");

    private final By searchButton = By.xpath("//a[normalize-space()='Search']");

    // ============================
    // Getter Methods
    // ============================

    public By getFlightsTab() {
        return flightsTab;
    }

    public By getFromCity() {
        return fromCity;
    }

    public By getToCity() {
        return toCity;
    }

    public By getDepartureDate() {
        return departureDate;
    }

    public By getTravellers() {
        return travellers;
    }

    public By getSearchButton() {
        return searchButton;
    }

    // ============================
    // Action Methods
    // ============================

    public FlightSearchPage clickFlights() {

        elementActions.click(flightsTab);

        return new FlightSearchPage(driver);
    }

    public void clickFromCity() {
        elementActions.click(fromCity);
    }

    public void clickToCity() {
        elementActions.click(toCity);
    }

    public void clickDepartureDate() {
        elementActions.click(departureDate);
    }

    public void clickTravellers() {
        elementActions.click(travellers);
    }

    public void clickSearch() {
        elementActions.click(searchButton);
    }
}