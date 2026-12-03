package day29;

import org.openqa.selenium.Alert;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

public class AlertsOrPopups {

	public static void main(String[] args) throws InterruptedException {

		
		
		WebDriver driver = new ChromeDriver();

		driver.get("https://testautomationpractice.blogspot.com/");
		driver.manage().window().maximize();
		
		//simple alert
//		driver.findElement(By.xpath("//button[@id='alertBtn']")).click();
//		Thread.sleep(2000);
//		Alert myalert = driver.switchTo().alert();
//		System.out.println(myalert.getText());
//		myalert.accept();
		
		//confirmation alert
//		driver.findElement(By.xpath("//button[@id='confirmBtn']")).click();
//		Thread.sleep(2000);
//		driver.switchTo().alert().dismiss();
		
		//prompt alert having input box
		driver.findElement(By.xpath("//button[@id='promptBtn']")).click();
		Thread.sleep(2000);
		Alert myalert = driver.switchTo().alert();
		myalert.sendKeys("Test");
		Thread.sleep(2000);
		myalert.accept();
		
		
		
		
	}

}
