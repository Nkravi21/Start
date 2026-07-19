package page;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

import Base.BasePage;
import utilities.WebDriverUtility;

public class FlightResultPage extends BasePage {

    private WebDriverUtility webDriverUtility;

    public FlightResultPage(WebDriver driver) {
        super(driver);

        

        webDriverUtility = new WebDriverUtility(driver);
    }

    
    // WebElements
   

    @FindBy(xpath = "//li[@class='airline_sepret_row fl ng-scope' and contains(.,'OMAN AIR')]")
    private WebElement airwaysCompany;

    @FindBy(id ="BookedText_01UAP1_F1")
    private WebElement bookNowBtn;

    
    // Business Methods
    
    
    public void bookNow() {

        webDriverUtility.switchToMainFrame();

        //webDriverUtility.waitForVisibility(airwaysCompany);

        webDriverUtility.waitForClickable(bookNowBtn);

        bookNowBtn.click();
    }

}