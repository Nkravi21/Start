package components;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;

import Base.BasePage;
import actions.ElementActions;


public class CitySearchComponent extends BasePage {

    private final ElementActions elementActions;

    public CitySearchComponent(WebDriver driver) {
        super(driver);
        elementActions = new ElementActions(driver);
    }

    // Locators
    private final By fromCity = By.xpath("//label[@for='fromCity']");

    private final By fromCityInput = By.xpath("//input[@placeholder='From']");

    private final By toCity = By.xpath("//label[@for='toCity']");

    private final By toCityInput = By.xpath("//input[@placeholder='To']");

    /**
     * Select From and To Cities
     */
    public void selectCities(String from, String to) {

        selectFromCity(from);
        selectToCity(to);

    }

    /**
     * Select From City
     */
    private void selectFromCity(String city) {

        elementActions.click(fromCity);

        elementActions.type(fromCityInput, city);

        By cityOption =
                By.xpath("//p[normalize-space()='" + city + "']");

        elementActions.click(cityOption);

    }

    /**
     * Select To City
     */
    private void selectToCity(String city) {

        elementActions.click(toCity);

        elementActions.type(toCityInput, city);

        By cityOption =
                By.xpath("//p[normalize-space()='" + city + "']");

        elementActions.click(cityOption);

    }

}