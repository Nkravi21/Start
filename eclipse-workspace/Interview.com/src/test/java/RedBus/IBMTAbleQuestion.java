package RedBus;
import java.util.*;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class IBMTAbleQuestion {
	public static void main(String[] args) {
		WebDriver driver=new ChromeDriver();
		driver.manage().window().maximize();
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(20));
		driver.get("example.com");
		List<WebElement>rows=driver.findElements(By.tagName("tr"));
		
		//Step 1: Outer Map → Row key
		Map<String,Map<String,String>>tablemap=new HashMap<>();
		List<WebElement>headercells=rows.get(0).findElements(By.tagName("th"));
		List<String>headers=new ArrayList<>();
		for(WebElement h: headercells) {
			headers.add(h.getText());
			
		}
		for(int i=0;i<rows.size();i++) {
		   List<WebElement> cells = rows.get(i).findElements(By.tagName("td"));
		   //Step 2: Inner Map → Column → Value
		   Map<String,String>rowmap=new HashMap<>();
		   for(int j=0;j<cells.size();j++) {
			   rowmap.put(headers.get(j),cells.get(j).getText());
		   }
		   tablemap.put(cells.get(0).getText(), rowmap);
		}
		
	}

}
