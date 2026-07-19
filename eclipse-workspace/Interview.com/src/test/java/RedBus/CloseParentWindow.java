package RedBus;

import java.time.Duration;
import java.util.Set;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class CloseParentWindow {

	public static void main(String[] args) {
		
		WebDriver driver=new ChromeDriver();
		driver.manage().window().maximize();
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(20));
		driver.get("https://the-internet.herokuapp.com/windows");
		 driver.findElement(By.linkText("Click Here")).click();
       
		    Set<String> windowids = driver.getWindowHandles();
		    for(String windowid:windowids) {
		    	driver.switchTo().window(windowid);
		    	String currenturl = driver.getCurrentUrl();
		    	
		    	if(currenturl.contains("new")) {
		    		break;
		    	}
		    	
		    }
		    String childTitle = driver.getTitle();
		    System.out.println(childTitle);
		    for(String windowid:windowids) {
		    	driver.switchTo().window(windowid);
		    	String currenturl = driver.getCurrentUrl();
		    	if(currenturl.contains("new")) {
		    		break;
		    	}
		    }
		    
		
		
		driver.close();
	}

}
