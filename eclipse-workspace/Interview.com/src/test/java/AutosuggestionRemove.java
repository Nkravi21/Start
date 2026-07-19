import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.Keys;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.annotations.Test;

public class AutosuggestionRemove {
	
	@Test
	public void RemoveTwoCharacter() throws InterruptedException {
		WebDriver driver=new ChromeDriver();
		driver.manage().window().maximize();
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(20));
		driver.get("https://example.com");
		WebElement input = driver.findElement(By.id("search"));
		input.sendKeys("Karnatka");
		Thread.sleep(1000);
		input.sendKeys(Keys.BACK_SPACE);
		input.sendKeys(Keys.BACK_SPACE);
	}

}
