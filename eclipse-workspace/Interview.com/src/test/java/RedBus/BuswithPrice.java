package RedBus;

import java.time.Duration;
import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class BuswithPrice {

	public static void main(String[] args) {
	
		
		WebDriver driver=new ChromeDriver();
		driver.manage().window().maximize();
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(20));
		driver.get("https://www.redbus.in/search?fromCityName=ISBT%20Kashmiri%20Gate%2C%20Delhi&fromCityId=67062&srcCountry=IND&fromCityType=AREA&toCityName=Lucknow&toCityId=1439&destCountry=India&toCityType=CITY&onward=04-Jun-2025&doj=04-Jun-2025&ref=home");

		List<WebElement> allBuses = driver.findElements(By.xpath("//div[@class='travelsName___d34747']"));
          
		for(WebElement w:allBuses)
		{
			String busName=w.getText();
			WebElement element = driver.findElement(By.xpath("//div[@class='travelsName___d34747']/ancestor::div[@class='timeFareBoWrap___c1adcf']/descendant::p[@class='droppingTime___162d68']"));
			String depTime=element.getText();
			System.out.println(busName+" "+depTime);
		}
//driver.quit();
		
	}

}
