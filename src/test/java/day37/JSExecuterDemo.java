package day37;

import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class JSExecuterDemo {

	public static void main(String[] args) {
		WebDriver driver = new ChromeDriver();

		driver.get("https://testautomationpractice.blogspot.com/");
		WebElement txtbox = driver.findElement(By.xpath("//*[@id=\"name\"]"));
		
		JavascriptExecutor js = (JavascriptExecutor) driver;
		js.executeScript("arguments[0].setAttribute('value','John')",txtbox);
		
		WebElement rbtn = driver.findElement(By.xpath("//*[@id=\"male\"]"));
		js.executeScript("arguments[0].click()", rbtn);
		
		
	}

}
