package RedBus;

import java.io.FileInputStream;
import java.io.FileNotFoundException;
import java.io.FileOutputStream;
import java.time.Duration;
import java.util.List;

import org.apache.poi.ss.usermodel.Row;
import org.apache.poi.ss.usermodel.Sheet;
import org.apache.poi.ss.usermodel.Workbook;
import org.apache.poi.ss.usermodel.WorkbookFactory;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.annotations.Test;

public class PriceWithName {

	
		@Test
		
		public void PricewithName() throws Throwable  {
			
			FileInputStream fis=new FileInputStream("C:\\Users\\Ravi\\eclipse-workspace\\java.program\\TestData\\MOBILE.xlsx");
			Workbook wb=WorkbookFactory.create(fis);
		    Sheet sh = wb.getSheet("Mobilename");
			
			
			WebDriver driver=new ChromeDriver();
			driver.manage().window().maximize();
			driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(20));
			driver.get("https://www.amazon.in/s?k=mobile&crid=1BMG6XSMW8979&sprefix=mobile%2Caps%2C324&ref=nb_sb_noss_2");
			List<WebElement> Allmobiles = driver.findElements(By.xpath("//a[@class='a-link-normal s-line-clamp-2 s-link-style a-text-normal']"));
				
			for(int i=0;i<Allmobiles.size();i++) {
				String Mobilename=Allmobiles.get(i).getText();
				
				
				 Row row =  sh.createRow(i);
				 row.createCell(0).setCellValue(Mobilename);
				
			}
			 fis.close();
		        
		        FileOutputStream fos = new FileOutputStream("C:\\Users\\Ravi\\eclipse-workspace\\java.program\\TestData\\MOBILE.xlsx");
		        wb.write(fos);
		        fos.close();
		        wb.close();
		        
		        driver.quit();
			
			}
			
		
	

}
