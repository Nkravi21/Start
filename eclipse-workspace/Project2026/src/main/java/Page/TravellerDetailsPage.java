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
    
    @FindBy(id="ctl00_contentMain_chkTerms")
    private WebElement Tremscondition;
    
    @FindBy(id="ctl00_contentMain_btnInstantTicket")
    private WebElement Fullfilment;
    
    @FindBy(name="ctl00$contentMain$btnRec1")
    private WebElement paymentOkbutton;
    
    @FindBy(id="ctl00_contentMain_btnPayment")
    private WebElement proceedbutton;
    
    @FindBy(id="ctl00_contentMain_btnOpenBookings")
    private WebElement Openbookingbtn;
    
    @FindBy(xpath="//span[text()='Documents']")
    private WebElement document;
    
    public void enterDestinationPhone(String phone) {
        webDriverUtility.switchToMainFrame();
        webDriverUtility.clear(destinationphonetxt);
        webDriverUtility.sendKeys(destinationphonetxt, phone);
    }

    public void enterLpo(String lpo) {
        webDriverUtility.switchToMainFrame();
        webDriverUtility.clear(lpotextbox);
        webDriverUtility.sendKeys(lpotextbox, lpo);
        Tremscondition.click();
        Fullfilment.click();
        webDriverUtility.acceptAlert();
        paymentOkbutton.click();
        proceedbutton.click();
        
        webDriverUtility.jsClick(Openbookingbtn);
       
       
        document.click();
        
      
        
        
    }
    
   
    
    
    
}