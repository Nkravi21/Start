package page;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;

import Base.BasePage;
import utilities.WebDriverUtility;

public class TravellerDetailsPage extends BasePage {

    private WebDriverUtility webDriverUtility;

    public TravellerDetailsPage(WebDriver driver) {
        super(driver);
        webDriverUtility = new WebDriverUtility(driver);
    }

    @FindBy(id = "ctl00_contentMain_txt_adtDesPhone")
    private WebElement destinationphonetxt;

    @FindBy(id = "ctl00_contentMain_dynamicdatacaptureLPO_09")
    private WebElement lpotextbox;
    public void enterDestinationPhone(String phone) {
        webDriverUtility.switchToMainFrame();
        webDriverUtility.clear(destinationphonetxt);
        webDriverUtility.sendKeys(destinationphonetxt, phone);
    }

    public void enterLpo(String lpo) {
        webDriverUtility.switchToMainFrame();
        webDriverUtility.clear(lpotextbox);
        webDriverUtility.sendKeys(lpotextbox, lpo);
    }
    
   
    
    
    
}