package Practicee;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.Select;
import org.testng.annotations.Test;

public class Interview {
	@Test
	public static  void HandleDropdown() throws Throwable{
		WebDriver driver=new ChromeDriver();
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(20));
		driver.get("https://demoapps.qspiders.com/ui/dropdown?sublist=0");
		
	WebElement countrydropdown=	driver.findElement(By.id("select3"));
	countrydropdown.click();
		
		Select select=new Select(countrydropdown);
		select.selectByVisibleText("India");
		
	}

}
