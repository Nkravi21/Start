package components;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;

import Base.BasePage;
import actions.ElementActions;


public class TravellerComponent extends BasePage {

    private final ElementActions elementActions;

    public TravellerComponent(WebDriver driver) {
        super(driver);
        elementActions = new ElementActions(driver);
    }

    // ===========================
    // Locators
    // ===========================

    private final By travellerButton =
            By.xpath("//label[@for='travellers']");

    private final By adultPlus =
            By.xpath("//li[@data-cy='adults-2']");

    private final By childPlus =
            By.xpath("//li[@data-cy='children-1']");

    private final By infantPlus =
            By.xpath("//li[@data-cy='infants-1']");

    private final By applyButton =
            By.xpath("//button[text()='APPLY']");

    // ===========================
    // Public Methods
    // ===========================

    public void openTravellerPopup() {
        elementActions.click(travellerButton);
    }

    public void selectAdults(int adults) {

        for (int i = 1; i < adults; i++) {
            elementActions.click(adultPlus);
        }

    }

    public void selectChildren(int children) {

        for (int i = 0; i < children; i++) {
            elementActions.click(childPlus);
        }

    }

    public void selectInfants(int infants) {

        for (int i = 0; i < infants; i++) {
            elementActions.click(infantPlus);
        }

    }

    public void selectCabinClass(String cabinClass) {

        By cabinLocator = By.xpath("//li[text()='" + cabinClass + "']");

        elementActions.click(cabinLocator);

    }

    public void clickApply() {

        elementActions.click(applyButton);

    }

    /**
     * Complete Traveller Selection
     */
    public void selectTravellers(int adults,
                                 int children,
                                 int infants,
                                 String cabinClass) {

        openTravellerPopup();

        selectAdults(adults);

        selectChildren(children);

        selectInfants(infants);

        selectCabinClass(cabinClass);

        clickApply();

    }

}