package DrpdownHandle;

import java.time.Duration;
import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class SelectDropdown {

	public static void main(String[] args) {
	 WebDriver driver=new ChromeDriver();
	 driver.manage().window().maximize();
	 driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(20));

	 driver.get("https://demoapps.qspiders.com/ui/dropdown/search?sublist=2");
	 driver.findElement(By.xpath("//input[@id='selectPhone']")).sendKeys("8789395155");
	
	 driver.findElement(By.xpath("//input[contains(@id,'react-select-3-input')]")).sendKeys("Male");

     // select male option
     driver.findElement(By.xpath("//div[text()='male']")).click();
     driver.findElement(By.xpath("//input[@id='react-select-4-input']")).sendKeys("china");
     driver.findElement(By.xpath("")).click();
	}

}
