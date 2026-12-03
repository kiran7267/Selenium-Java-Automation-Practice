package day27;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

public class ImplicitWaitMethod {

	public static void main(String[] args) {

		
		WebDriver driver = new ChromeDriver();

		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(5));//implicit
		//5 seconds is the maximum timeout but if the webelement is visible within 2 seconds it will not wait and execute the next statement
		//but even the webelement is not visible after 5 seconds it will throw an error then explicitwait is used
		
		//opens url
		driver.get("https://opensource-demo.orangehrmlive.com/web/index.php/auth/login");
		
		//opens new browser window
		driver.findElement(By.linkText("OrangeHRM, Inc")).click();
		
		
		
		
	}

}
