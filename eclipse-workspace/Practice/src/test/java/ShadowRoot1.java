import java.time.Duration;
import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.SearchContext;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class ShadowRoot1 {

	public static void main(String[] args) throws Throwable {
		WebDriver driver=new ChromeDriver();
		driver.manage().window().maximize();
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(20));
		driver.get("https://demoapps.qspiders.com/ui/shadow?sublist=0");
		
		List<WebElement> hosts = driver.findElements(By.cssSelector(".my-3"));
		
		SearchContext usernameRoot = hosts.get(0).getShadowRoot();
		usernameRoot.findElement(By.cssSelector("input[placeholder='Enter your username']")).sendKeys("nikhil");
		
		SearchContext passwordRoot = hosts.get(1).getShadowRoot();
		passwordRoot.findElement(By.cssSelector("input[placeholder='Enter your password']")).sendKeys("nikhil@123");
	Thread.sleep(2000);
		driver.findElement(By.xpath("//button[text()='Login']")).click();
	
	}
}