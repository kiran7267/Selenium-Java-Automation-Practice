package day36;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.interactions.Actions;

public class SliderDemo {

	public static void main(String[] args) throws InterruptedException {

		WebDriver driver = new ChromeDriver();
		//driver.manage().window().maximize();

		driver.get("https://www.globalsqa.com/demoSite/practice/slider/range.html");
		Thread.sleep(3000);
		Actions act = new Actions(driver);
		WebElement minslider = driver.findElement(By.xpath("(//span[@class='ui-slider-handle ui-corner-all ui-state-default'])[1]"));
		System.out.println("default location of min slider: "+minslider.getLocation());//(151, 47)
		Thread.sleep(2000);
		act.dragAndDropBy(minslider, 160, 47).build().perform();
		System.out.println("location after moving slider: "+minslider.getLocation());
		
		//max slider is also same get the current loction first and move it to desired location
		
		
		
	
		
		
		
	}

}
