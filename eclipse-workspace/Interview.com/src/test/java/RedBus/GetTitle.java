package RedBus;

import java.time.Duration;
import java.util.Set;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

public class GetTitle {

	public static void main(String[] args) {
		WebDriver driver=new ChromeDriver();
		driver.get("https://www.spicejet.com/");
		driver.manage().window().maximize();
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(20));
		WebDriverWait wait=new WebDriverWait(driver, Duration.ofSeconds(20));
		 wait.until(ExpectedConditions.elementToBeClickable(
				  By.xpath("//div[@class='css-1dbjc4n r-1awozwy r-18u37iz r-bpynri' and contains(.,'Deals')]"))).click();
				  
				  wait.until(ExpectedConditions.elementToBeClickable(By.xpath("//img[@src='images/HotDeals/christmas/addons30offer.jpg']"))).click();

				  
				  //parentwindow
				  String parentwindow = driver.getWindowHandle();
				  //switch to new window
				  Set<String> allids = driver.getWindowHandles();
				  for(String windowid:allids) {
					  driver.switchTo().window(windowid);
					  if(!windowid.equals(parentwindow))
					  {
					System.out.println( driver.getTitle());	 
						  
						  }
					  }
				  driver.close();
				  driver.switchTo().window(parentwindow);
				  driver.quit();
				  
				  
				  
	}

}
