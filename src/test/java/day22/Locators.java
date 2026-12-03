package day22;
import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class Locators {

	public static void main(String[] args) {
		
		WebDriver driver = new ChromeDriver();
		//driver.manage().window().maximize();
		
		driver.get("https://testautomationpractice.blogspot.com/");
		
		//boolean titledisplaystatus = driver.findElement(By.className("title")).isDisplayed();
		//System.out.println(titledisplaystatus);
		
		//driver.findElement(By.id("name")).sendKeys("Hello");
		
		//driver.findElement(By.linkText("Blog")).click();
		
		//List<WebElement> headerlinks = driver.findElements(By.className("widget-content"));
		//System.out.println(headerlinks.size());
		
		//List<WebElement> images = driver.findElements(By.tagName("img"));
		//System.out.println(images.size());
		
		

		
		driver.quit();

	}

}
