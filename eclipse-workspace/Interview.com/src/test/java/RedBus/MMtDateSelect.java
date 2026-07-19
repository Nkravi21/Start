package RedBus;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.interactions.Actions;
import org.testng.annotations.Test;

public class MMtDateSelect {
	
	@Test
	void test() {
		WebDriver driver=new ChromeDriver();
		driver.manage().window().maximize();
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(20));
		driver.get("https://www.makemytrip.com/");
		driver.findElement(By.xpath("//span[@data-cy='closeModal']")).click();
		WebElement Fromdd = driver.findElement(By.xpath("//input[@placeholder='From']"));
		Fromdd.click();
		
		Actions action=new Actions(driver);
		action.sendKeys(Fromdd,"BOM").click();
	}

}
