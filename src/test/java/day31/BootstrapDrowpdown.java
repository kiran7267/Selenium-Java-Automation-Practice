package day31;

import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class BootstrapDrowpdown {

	public static void main(String[] args) throws InterruptedException {

		
		WebDriver driver = new ChromeDriver();
		driver.get("https://www.jqueryscript.net/demo/Drop-Down-Combo-Tree/");
		driver.manage().window().maximize();
		
		Thread.sleep(3000);
		driver.findElement(By.xpath("//input[@id='justAnInputBox']")).click();
		//driver.findElement(By.xpath("(//input[@type='checkbox'])[3]")).click();
		
		List<WebElement> options = driver.findElements(By.xpath("(//div[@class=\"comboTreeDropDownContainer\"])[1]"));
		System.out.println("no of  options: " + options.size());
		
		for(WebElement op:options)
		{
			System.out.println(op.getText());
		}
	}

}
