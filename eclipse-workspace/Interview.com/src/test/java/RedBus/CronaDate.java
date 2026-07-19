package RedBus;

import java.time.Duration;
import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.interactions.Actions;

public class CronaDate {

	public static void main(String[] args) {
		WebDriver driver=new ChromeDriver();
		driver.manage().window().maximize();
		//driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(5));
		driver.get("https://www.worldometers.info/coronavirus/");
		List<WebElement> alldata = driver.findElements(By.xpath("//*[name()='rect'and@class='highcharts-point']"));
		
		for(WebElement Data:alldata) {
		Actions action=new Actions(driver);
		action.moveToElement(Data).perform();
		try {
		WebElement graphdata = driver.findElement(By.xpath("//*[name()='g' and @class='highcharts-label highcharts-tooltip highcharts-color-undefined']"));
		System.out.println(graphdata.getText());
		}catch(Exception e) {
			
		}
		
		}

	}

}
