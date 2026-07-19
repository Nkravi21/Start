package FlipCArt;

import java.time.Duration;
import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.Assert;

public class ValidateMobileAndPrice {

	public static void main(String[] args) {
		String mobname = "";
		String mobprice = "";
		ChromeDriver driver = new ChromeDriver();
		driver.get("https://www.flipkart.com/");
		driver.manage().window().maximize();
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(20));
		driver.findElement(By.xpath("//span[@role='button']")).click();
		driver.findElement(By.xpath("//input[@name='q']")).sendKeys("redmi");
		driver.findElement(By.xpath("//button[@type='submit']")).click();
		List<WebElement> allmobiles = driver.findElements(By.xpath("//div[@class='KzDlHZ']"));
         
		List<WebElement> Allprice = driver.findElements(By.xpath("//div[@class='Nx9bqj _4b5DiR']"));

		Assert.assertEquals(allmobiles.size(), Allprice.size(), "Mismatch mobile name with price");
		
		
		for(int i=0;i<allmobiles.size();i++) {
			mobname= allmobiles.get(i).getText();
			mobprice=Allprice.get(i).getText();
			System.out.println(mobname+"<>"+mobprice);
		}
		driver.quit();
	}

	}


