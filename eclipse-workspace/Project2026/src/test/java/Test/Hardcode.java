package Test;

import java.time.Duration;
import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.Keys;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.chrome.ChromeOptions;
import org.openqa.selenium.interactions.Actions;
import org.openqa.selenium.support.ui.ExpectedCondition;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.testng.annotations.Test;

public class Hardcode {
	@Test
	public void test() throws InterruptedException {
		
		ChromeOptions option=new ChromeOptions();
		option.addArguments("--guest");
		
		WebDriver driver=new ChromeDriver(option);
		driver.manage().window().maximize();
		driver.get("https://aceuat.dnata.com/backoffice/loginggn.aspx");
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(20));
		driver.findElement(By.xpath("//input[@name='companyid']")).sendKeys("DT");
		driver.findElement(By.xpath("//input[@name='username']")).sendKeys("Mohit");
		driver.findElement(By.xpath("//input[@name='password']")).sendKeys("Mohit@1234");
		driver.findElement(By.xpath("//input[@name='btnlogin']")).click();
	driver.switchTo().frame("login");
		driver.switchTo().frame("main");
	driver.switchTo().frame("frm2");
		
		
  driver.findElement
  (By.xpath("//input[@placeholder='Search by Traveller Name, Corporate Name, Employee ID, Phone, Email']"));
  WebElement txtTraveller = driver.findElement(
	        By.xpath("//input[@placeholder='Search by Traveller Name, Corporate Name, Employee ID, Phone, Email']"));

	txtTraveller.sendKeys("Mukesh kumar");

	Thread.sleep(1000); // Replace with an explicit wait if possible

	txtTraveller.sendKeys(Keys.ARROW_DOWN);
	txtTraveller.sendKeys(Keys.ARROW_DOWN);
	txtTraveller.sendKeys(Keys.ENTER);
	}
}
