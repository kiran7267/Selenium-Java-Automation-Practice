package day27;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

public class FluentWait {

	public static void main(String[] args) throws InterruptedException {

		WebDriver driver = new ChromeDriver();

		//declaration
		//Wait<WebDriver> mywait = new FluentWait<WebDriver>(driver)
				//.withTimeout(Duration.ofSeconds(30))
				//.pollingEvery(Duration.ofSeconds(5))
				//.ignoring(NoSuchElementException.class);
		
		//opens url
		driver.get("https://opensource-demo.orangehrmlive.com/web/index.php/auth/login");
		
		//opens new browser window
		driver.findElement(By.linkText("OrangeHRM, Inc")).click();
		
		
	}

}
