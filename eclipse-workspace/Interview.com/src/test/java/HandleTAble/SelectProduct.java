package HandleTAble;

import java.time.Duration;
import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.interactions.Actions;

public class SelectProduct {

	public static void main(String[] args) throws Throwable {
	WebDriver driver=new ChromeDriver();
	driver.get("https://testautomationpractice.blogspot.com/");
	driver.manage().window().maximize();
	driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(20));
	WebElement table1 = driver.findElement(By.id("productTable"));
	Actions action=new Actions(driver);
	action.scrollToElement(table1).perform();
  driver.findElement(By.xpath("//a[text()='4']")).click();
  Thread.sleep(2000);
  List<WebElement> product = driver.findElements(By.xpath("//table[@id='productTable']/tbody/tr"));

  for(WebElement pro : product) {

      String productname = pro.findElement(By.xpath("td[2]")).getText();

      if(productname.equalsIgnoreCase("Soundbar")) {

          String price = pro.findElement(By.xpath("td[3]")).getText();
          System.out.println(price);
      }
  }
	}
}
