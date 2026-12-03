package day28;

import java.time.Duration;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

public class NavigationalMethods {

	public static void main(String[] args) throws InterruptedException {

		
		WebDriver driver = new ChromeDriver();

		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(5));//implicit
		
		//driver.get("https://opensource-demo.orangehrmlive.com/web/index.php/auth/login");//accepst url only in string method
		
		
		driver.navigate().to("https://opensource-demo.orangehrmlive.com/web/index.php/auth/login");
		Thread.sleep(3000);
		driver.navigate().to("https://testautomationpractice.blogspot.com/");
		Thread.sleep(3000);
		
		driver.navigate().back();
		Thread.sleep(3000);
		System.out.println(driver.getCurrentUrl());
		
		driver.navigate().forward();
		Thread.sleep(3000);
		System.out.println(driver.getCurrentUrl());
		
		driver.navigate().refresh();
		
	}

}
