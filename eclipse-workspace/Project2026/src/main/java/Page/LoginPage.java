package page;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

import Base.BasePage;
import utilities.ConfigReader;
import utilities.WebDriverUtility;

public class LoginPage extends BasePage {

    private WebDriverUtility webDriverUtility;

    public LoginPage(WebDriver driver) {
        super(driver);
        PageFactory.initElements(driver, this);
        webDriverUtility = new WebDriverUtility(driver);
    }

    //==========================
    // Page Objects
    //==========================

    @FindBy(id = "username")
    private WebElement txtUsername;

    @FindBy(id = "password")
    private WebElement txtPassword;

    @FindBy(id = "companyid")
    private WebElement Company;

    

    @FindBy(id = "btnlogin")
    private WebElement Loginbtn;

    //==========================
    // Business Methods
    //==========================

    private void selectCompany() {
        webDriverUtility.sendKeys(
                Company,
                ConfigReader.getproperty("company"));
    }

    
    
    
    private void enterUsername() {
        webDriverUtility.waitForVisibility(txtUsername);
        txtUsername.clear();
        txtUsername.sendKeys(ConfigReader.getproperty("username"));
    }

    private void enterPassword() {
        txtPassword.clear();
        txtPassword.sendKeys(ConfigReader.getproperty("password"));
    }

   
   

    private void clickLogin() {
    	Loginbtn.click();
    }

    //==========================
    // Business Method
    //==========================

    public void login() {

        enterUsername();
        enterPassword();
        selectCompany();
        
        clickLogin();
    }
}