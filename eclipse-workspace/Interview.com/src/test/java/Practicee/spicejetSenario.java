package Practicee;

import java.time.Duration;
import java.util.Set;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

public class spicejetSenario {

	public static void main(String[] args) throws Throwable {
	  WebDriver driver=new ChromeDriver();
	  driver.get("https://www.spicejet.com/");
	  driver.manage().window().maximize();
	  driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(200));
	  WebDriverWait wait=new WebDriverWait(driver, Duration.ofSeconds(20));
	  wait.until(ExpectedConditions.elementToBeClickable(
	  By.xpath("//div[@class='css-1dbjc4n r-1awozwy r-18u37iz r-bpynri' and contains(.,'Deals')]"))).click();
	  
	  Set<String> allId = driver.getWindowHandles();
	  for (String id : allId) {
		String title = driver.switchTo().window(id).getTitle();
		if(title.contains("Red Hot Offers")) {
			break;
		}
	} 
	  
	  WebElement ele = driver.findElement(By.xpath("//img[@src='images/HotDeals/christmas/addons30offer.jpg']"));
	  Thread.sleep(2000);
	  ele.click();
	}

}
