package DrpdownHandle;

import java.time.Duration;
import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.Keys;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebDriver.Window;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.interactions.Actions;
import org.testng.annotations.Test;

public class Makemytrip {
	@Test
	public void test() throws Throwable {
		
		WebDriver driver = new ChromeDriver();
		driver.manage().window().maximize();
		driver.get("https://www.makemytrip.com/flights/");
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(20));
		// click on cross sign on pop up
		driver.findElement(By.xpath("//span[@data-cy='closeModal']")).click();
		// click on from city text box
		driver.findElement(By.xpath("//label[@for='fromCity']")).click();
		Thread.sleep(2000);

//	List<WebElement> alloptions = driver.findElements(By.xpath("//ul[@class='react-autosuggest__suggestions-list']"));
//	
//	for(WebElement option:alloptions) {
//		if(option.getText().contains("Bangkok, Thailand")) {
//			option.click();

//		}
//	}
		driver.findElement(
				By.xpath("//div[@class='revampedPopularSuggestionItem' and contains(.,'New Delhi, India')]")).click();
//to city text box
		driver.findElement(By.xpath("//label[@for='toCity']")).click();
		// select city
		driver.findElement(By.xpath("//div[@class='revampedPopularSuggestionItem' and contains(.,'Mumbai, India')]"))
				.click();
		// select departure date
		driver.findElement(By.xpath(
				"//div[@class='DayPicker-Month' and contains(.,'June 2026')]//div[@aria-label='Tue Jun 30 2026']"))
				.click();
		// click on no of passengers text box
		driver.findElement(By.xpath("//span[text()='Travellers & Class']")).click();
//select no of passengengers 
		driver.findElement(By.xpath("//div[@class='fltTravellers gbTravellers']/descendant::li[@data-cy='adults-5']"))
				.click();

		// click on class
		driver.findElement(By.xpath("//li[@data-cy='travelClass-2'and contains(.,'Business')]")).click();

		// click on apply
		driver.findElement(By.xpath("//button[text()='APPLY']")).click();

//click on search button
		driver.findElement(By.xpath("//a[text()='Search']")).click();
	}
}
