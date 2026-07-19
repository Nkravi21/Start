import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.Keys;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.interactions.Actions;

public class Shadowrootclose {

	public static void main(String[] args) throws Throwable {
	  WebDriver driver=new ChromeDriver();
	  driver.get("https://demoapps.qspiders.com/ui/shadow/closed?sublist=1");
	  driver.manage().window().maximize();
	  driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(20));
	  driver.findElement(By.xpath("//h1[text()='Login']")).click();
	  Actions action=new Actions(driver);
	  action.sendKeys(Keys.TAB).perform();
	
	  action.sendKeys("Ravi").perform();
	  action.sendKeys(Keys.TAB).perform();
	  action.sendKeys("1245n").perform();
	  Thread.sleep(20000);
	  driver.findElement(By.xpath("//button[text()='Login']")).click();

	}

}
