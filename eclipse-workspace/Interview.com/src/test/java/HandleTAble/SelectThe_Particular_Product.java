package HandleTAble;

import java.time.Duration;
import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.interactions.Actions;
import org.testng.annotations.Test;

public class SelectThe_Particular_Product {

	@Test
	public void SelectTheProduct() {
	
	WebDriver driver=new ChromeDriver();
	driver.manage().window().maximize();
	driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(20));
	driver.get("https://testautomationpractice.blogspot.com/");
	WebElement table1 = driver.findElement(By.id("productTable"));
	Actions action=new Actions(driver);
	action.scrollToElement(table1).perform();
	
	boolean flag=false;
	while(flag==false) {
	List<WebElement> name = driver.findElements(By.xpath("//table[@id='productTable']/tbody/tr/td[2]"));
	for(WebElement we:name) {
		
		String product=we.getText();
		System.out.println(product);
		if(product.equals("soundbar")) {
			WebElement price = driver.findElement(By.xpath("//td[contains(.,'"+ product +"')]/following-sibling::td[1]"));
			System.out.println(price.getText());
			flag=true;
		}
	}
		if(flag==false) {
		
			//driver.findElement(By.xpath("//a[@class='active']/parent::li/following-sibling::li")).click();
			
			driver.findElement(By.xpath("//a[@class='active']")).click();
		}
		
		
	}
	 driver.quit();
}
}
