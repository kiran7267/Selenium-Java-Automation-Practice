package day26;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class ConditionalMethods {

	public static void main(String[] args) throws InterruptedException {

		
		WebDriver driver = new ChromeDriver();
		
		//opens url
		driver.get("https://testautomationpractice.blogspot.com/");
		
		//isdisplayed()
		WebElement logo = driver.findElement(By.className("wikipedia-icon"));
		System.out.println("Logo displayed:" + logo.isDisplayed());
		
		//isenabled()
		boolean searchbox = driver.findElement(By.xpath("//*[@id=\"name\"]")).isEnabled();
		System.out.println("searchbox enabled: " + searchbox);
		
		//isselected()
		driver.findElement(By.xpath("//*[@id=\"male\"]")).click();
		boolean selected = driver.findElement(By.xpath("//*[@id=\"male\"]")).isSelected();
		System.out.println("Selected: " + selected);
	}

}
