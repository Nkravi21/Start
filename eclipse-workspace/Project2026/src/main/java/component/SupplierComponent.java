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
    @FindBy(name = "chkAllSuppliers")     // Replace with actual locator
    private WebElement selectAllCheckBox;

    // SABRE
    @FindBy(xpath="(//input[@supplierid='13'])[1]")
    private WebElement sabreh11Gc;
    

    // Galileo
    @FindBy(xpath = "(//input[@supplierid='15'])[1]")
    private WebElement galileoCheckBox;

    @FindBy(xpath="//input[@supplierid='6']")
    private WebElement Airarabiacheckbox;
    
    @FindBy(xpath="//input[@supplierid='9']")
    private WebElement AiriIndiacheckbox;
    
    
    @FindBy(xpath="//input[@supplierid='18']")
    private WebElement flyNas;
    
    @FindBy(xpath="//input[@supplierid='2']")
    private WebElement FlyDubai;
    
   
    @FindBy(xpath="(//input[@supplierid='8'])[1]")
    private WebElement Indigio;
    
    @FindBy(xpath="//input[@supplierid='2000']")
    private WebElement NDC;
    
    @FindBy(xpath="(//input[@supplierid='2006'])[1]")
    private WebElement Sabre13C;
    
   
    @FindBy(xpath="(//input[@supplierid='2005'])[1]")
    private WebElement sabre7c;
    
    
    @FindBy(xpath="(//input[@supplierid='2005'])[1]")
    private WebElement sabrehG5c;
    
    
    
    
    @FindBy(xpath="(//input[@supplierid='7'])[1]")
    private WebElement spicejet;
    // Business Method
    

    public void selectSupplier(String supplier) throws Throwable {
//    	

        if (selectAllCheckBox.isSelected()) {
            webDriverUtility.click(selectAllCheckBox);
           
        }

//        if (supplier.equalsIgnoreCase("SABRE")) {
        if (supplier.toUpperCase().contains("SABRE")) {
            webDriverUtility.click(sabreh11Gc);
            
//        } else if (supplier.equalsIgnoreCase("Galileo")) {
        } else if (supplier.toUpperCase().contains("GALILEO")) {
            webDriverUtility.click(galileoCheckBox);
           
        } else {
            throw new IllegalArgumentException("Invalid Supplier : " + supplier);
        }
    }
}