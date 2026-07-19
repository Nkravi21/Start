import java.time.Duration;
import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class Launch {

	public static void main(String[] args) {
		WebDriver driver=new ChromeDriver();
		driver.manage().window().maximize();
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
	driver.get("https://www.google.com/");
//	driver.findElement(By.xpath("//textarea[@jsname='yZiJbe']")).sendKeys("Diljit Dosanjh");
//	// searchbox.sendKeys("RaviTeja");
//	 //searchbox.submit();
//	//driver.findElement(By.xpath("//span[text()='Ravi Teja']")).click();
//	 
//	List<WebElement> allsuggestions = driver.findElements(By.xpath("//div[@class='OBMEnb']/descendant::div[@class='lnnVSe']"));
//	int noOfsuggestion=allsuggestions.size();
//	System.out.println(noOfsuggestion);
//	for(WebElement sugesstion:allsuggestions) {
//		System.out.println(sugesstion.getText());
//		
//	}
	
	}

}
