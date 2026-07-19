package RedBus;

import java.time.Duration;

import org.junit.Assert;
import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class AddTwoPhonesInCart {

	public static void main(String[] args) throws Throwable {
		WebDriver driver = new ChromeDriver();
		driver.manage().window().maximize();
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(20));
		driver.get("https://www.amazon.in/s?k=iphone&crid=C6XX96MC0RQ9&sprefix=iphone%2Caps%2C258&ref=nb_sb_noss_2");
		driver.findElement(By.xpath("//h2[@aria-label='Sponsored Ad - Apple iPhone 15 (128 GB) - Black']/ancestor::div[@class='puisg-col puisg-col-0-of-4 puisg-col-0-of-8 puisg-col-4-of-12 puisg-col-8-of-16 puisg-col-12-of-20 puisg-col-12-of-24 puis-list-col-right']/descendant::button[text()='Add to cart']"))
				.click();
		JavascriptExecutor js = (JavascriptExecutor) driver;
		js.executeScript("window.scrollBy(0, 500);");

		driver.findElement(By.xpath(
				"//span[text()='iPhone 16 128 GB: 5G Mobile Phone with Camera Control, A18 Chip and a Big Boost in Battery Life. Works with AirPods; Black']/ancestor::div[@class='a-section a-spacing-small a-spacing-top-small']/descendant::button[text()='Add to cart']"))
				.click();

		Thread.sleep(2000);

		driver.findElement(By.xpath("//span[@class='a-button a-button-span11 a-button-base a-button-small']")).click();
		WebElement priceApplei15 = driver.findElement(By.xpath("//span[@class='a-truncate-full a-offscreen'and contains(.,'Apple iPhone 15 (128 GB) - Black')]/ancestor::div[@class='sc-item-content-group']/descendant::span[@class='a-offscreen']/following-sibling::span[text()='₹59,400.00']"));
		WebElement iPhone16128GB = driver.findElement(By.xpath("//span[@class='a-truncate-full a-offscreen'and contains(.,'iPhone 16 128 GB: 5G Mobile Phone with Camera Control, A18 Chip and a Big Boost in Battery Life. Works with AirPods; Black')]/ancestor::div[@class='sc-item-content-group']/descendant::span[@class='a-offscreen']/following-sibling::span[text()='₹73,500.00']"));

		String price1 = priceApplei15.getText();
		String price2 = iPhone16128GB.getText();

		price1 = price1.replaceAll("[^0-9]", "");
		price2 = price2.replaceAll("[^0-9]", "");

		int price1M = Integer.parseInt(price1);
		int price2M = Integer.parseInt(price2);
		int expectedprice = price1M + price2M;
		WebElement subtotal = driver.findElement(By.xpath("//div[@class='a-row a-spacing-mini sc-subtotal sc-subtotal-activecart sc-java-remote-feature']/descendant::span[@class='a-color-price sc-price-container a-text-bold']"));
		String Total = subtotal.getText();
		Total = Total.replaceAll("[^0-9]", "");
		int ActualPrice = Integer.parseInt(Total);
		boolean result = (ActualPrice == expectedprice);
		System.out.println("Validation result: " + result);
		Assert.assertEquals(result, true);

	}

}
