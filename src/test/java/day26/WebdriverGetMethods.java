package day26;

import java.util.Set;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

public class WebdriverGetMethods {
	
public static void main(String[] args) throws InterruptedException {
		
		WebDriver driver = new ChromeDriver();
		
		//opens url
		driver.get("https://opensource-demo.orangehrmlive.com/web/index.php/auth/login");
		
		//returns title of the page
		System.out.println(driver.getTitle());
		
		//returns url of the page
		System.out.println(driver.getCurrentUrl());
		
		//returns page source
		//System.out.println(driver.getPageSource());
		
		//returns ID of the single browser window
		//String windowid = driver.getWindowHandle();
		//System.out.println(windowid);
		
		Thread.sleep(2000);
		//opens new browser window
		driver.findElement(By.linkText("OrangeHRM, Inc")).click();
		
		//return ID of multiple browser windows
		//used to close particular browser window or to switch between tabs/window
		Set<String> windowids = driver.getWindowHandles();
		System.out.println(windowids);
		
		
		
		driver.quit();
	}
}
