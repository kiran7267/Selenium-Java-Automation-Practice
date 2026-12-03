package day23;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

public class CSSLocators {

	public static void main(String[] args) throws InterruptedException {
		WebDriver driver = new ChromeDriver();
		//driver.manage().window().maximize();
		
		driver.get("https://testautomationpractice.blogspot.com/");
		
		//tag id
		//driver.findElement(By.cssSelector("input#Wikipedia1_wikipedia-search-input")).sendKeys("testdata");
		
		//tag classname
		//driver.findElement(By.cssSelector("input.wikipedia-search-input")).sendKeys("testdata");
		
		//tag attribute
		//driver.findElement(By.cssSelector("input[placeholder='Enter Name']")).sendKeys("testdata");

		//tag  classname attribute
		//driver.findElement(By.cssSelector("input.form-control[id='name']")).sendKeys("testdata");
		
		
		
		Thread.sleep(2000);
		driver.quit();
	
	
	}

}
