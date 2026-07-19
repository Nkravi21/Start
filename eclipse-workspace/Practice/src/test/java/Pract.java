import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.Dimension;
import org.openqa.selenium.Point;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class Pract {

	public static void main(String[] args) throws Throwable {
		WebDriver driver=new ChromeDriver();
		driver.get("https://demoapps.qspiders.com/ui?scenario=1");
		Thread.sleep(5000);
		 driver.findElement(By.xpath("//input[@id='name']")).sendKeys("amit");
		 driver.findElement(By.xpath("//input[@id='email']")).sendKeys("rsravi@gmail.com");
		 driver.findElement(By.xpath("//input[@type='password']")).sendKeys("rsef56@");
		 driver.findElement(By.xpath("//button[@type='submit']")).click();
		
		//name.sendKeys("amit");
		
		
	}

}
