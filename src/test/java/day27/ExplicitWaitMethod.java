package day27;


import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

public class ExplicitWaitMethod {

	public static void main(String[] args) {

			
			WebDriver driver = new ChromeDriver();
			WebDriverWait mywait = new WebDriverWait(driver,Duration.ofSeconds(10));//declaration
			//condiotnal based
			
			//opens url
			driver.get("https://opensource-demo.orangehrmlive.com/web/index.php/auth/login");
			
			WebElement username = mywait.until(ExpectedConditions.visibilityOfElementLocated(By.xpath("(//input[@placeholder='Username'])[1]")));
			username.sendKeys("Admin");
			
			WebElement password = mywait.until(ExpectedConditions.visibilityOfElementLocated(By.xpath("(//input[@placeholder='Password'])[1]")));
			password.sendKeys("admin123");
			
			WebElement login = mywait.until(ExpectedConditions.elementToBeClickable(By.xpath("(//button[normalize-space()='Login'])[1]")));
			login.click();
			//driver.findElement(By.linkText("OrangeHRM, Inc")).click();
	}

}
