import java.time.Duration;
import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.annotations.Test;

import dev.failsafe.internal.util.Durations;

public class scriptsToClickOnParticularLink {

	@Test
	public void ClickOnLink(){
		WebDriver driver=new ChromeDriver();
		driver.manage().window().maximize();
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(20));
		driver.get("https://example.com");
		List<WebElement> allLinks = driver.findElements(By.tagName("a"));
		
		for(WebElement link:allLinks) {
			System.out.println(link.getText());
			if(link.getText().equalsIgnoreCase("contact")) {
				link.click();
				break;
			}
		}
		}
	
}
