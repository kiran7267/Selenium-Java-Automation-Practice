package day39;

import org.openqa.selenium.By;
import org.openqa.selenium.Keys;
import org.openqa.selenium.SearchContext;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.chrome.ChromeOptions;
import org.openqa.selenium.interactions.Actions;

public class ShadowDOM {

	public static void main(String[] args) throws InterruptedException {
		ChromeOptions options = new ChromeOptions();
		options.addArguments("--headless=new");// setting for headlessmode of execution

		WebDriver driver = new ChromeDriver();

		driver.get("https://letcode.in/shadow/");
		//driver.manage().window().maximize();
			
		//This Element is inside single shadow DOM.
		String cssSelectorForHost1 = "#open-shadow"; 
		Thread.sleep(1000); 
		SearchContext shadow = driver.findElement(By.cssSelector("#open-shadow")).getShadowRoot(); 
		Thread.sleep(1000); 
		shadow.findElement(By.cssSelector("#fname")).sendKeys("hello");
		
		//to perform any action on the closed type of shadow dom first 
		//click on any near by element and using keyboard actions you can navigate to the required element
		Actions act = new Actions(driver);
		act.sendKeys(Keys.TAB).perform();
		Thread.sleep(1000);
		act.sendKeys("world").perform();
		
		
	}

}
