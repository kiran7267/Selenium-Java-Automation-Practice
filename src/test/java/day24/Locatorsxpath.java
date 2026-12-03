package day24;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

public class Locatorsxpath {

	public static void main(String[] args) {
		
		WebDriver driver = new ChromeDriver();
		
		driver.get("https://testautomationpractice.blogspot.com/");
		
		//single attribute
		//driver.findElement(By.xpath("//button[@class='start']")).click();
		
		//multiple attribute
		//driver.findElement(By.xpath("//button[@class='start'][@name='start']")).click();
		
		//xpath with AND OR operators
		//driver.findElement(By.xpath("//button[@class='start' and @name='start']")).click();
		//driver.findElement(By.xpath("//button[@class='start' or @name='strt']")).click();
		
		//xpath with inner text
		//driver.findElement(By.xpath("(//a[text()='Home'])[1]")).click();
		
		//boolean text = driver.findElement(By.xpath("//h2[text()='Dynamic Button']")).isDisplayed();
		//System.out.println(text);
		
		//String text1 = driver.findElement(By.xpath("//h2[text()='Dynamic Button']")).getText();
		//System.out.println(text1);
		
		//xpath with contains
		//driver.findElement(By.xpath("//input[contains(@id,'na')]")).sendKeys("test");
		
		//xpath with starts-with
		//driver.findElement(By.xpath("//input[starts-with(@id,'na')]")).sendKeys("test");
				
		//chained xpath
		//driver.findElement(By.xpath("//div[@class='wikipedia-searchtable']/span/a/img"));
		
		
		
	}

}
