package component;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

import Base.BasePage;
import utilities.WebDriverUtility;

public class SupplierComponent extends BasePage {

    private WebDriverUtility webDriverUtility;

    public SupplierComponent(WebDriver driver) {
        super(driver);
        PageFactory.initElements(driver, this);
        webDriverUtility = new WebDriverUtility(driver);
    }

    //=========================================================
    // WebElements
    //=========================================================

    // Select All Checkbox
    @FindBy(id = "chkSelectAll")     // Replace with actual locator
    private WebElement selectAllCheckBox;

    // SABRE
    @FindBy(xpath = "(//label[normalize-space()='SABRE(11GC Cert)'])[1]")
    private WebElement sabreCheckBox;

    // Galileo
    @FindBy(xpath = "(//label[normalize-space()='Galileo(N0R Test)'])[1]")
    private WebElement galileoCheckBox;

    //=========================================================
    // Business Method
    //=========================================================

    public void selectSupplier(String supplier) {

        if (!selectAllCheckBox.isSelected()) {
            webDriverUtility.click(selectAllCheckBox);
        }

        switch (supplier.toUpperCase()) {

        case "SABRE":
            webDriverUtility.click(sabreCheckBox);
            break;

        case "GALILEO":
            webDriverUtility.click(galileoCheckBox);
            break;

        default:
            throw new IllegalArgumentException("Invalid Supplier : " + supplier);
        }
    }
}