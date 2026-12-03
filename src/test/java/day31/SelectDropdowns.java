package day31;

import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.Select;

public class SelectDropdowns {

	public static void main(String[] args) throws InterruptedException {
		
		WebDriver driver = new ChromeDriver();
		driver.get("https://testautomationpractice.blogspot.com/");
		driver.manage().window().maximize();
		
		WebElement dde = driver.findElement(By.xpath("(//select[@id='country'])[1]"));
		Select dd = new Select(dde);
		
		//select option from the dd
		//dd.selectByValue("usa");
		//dd.selectByVisibleText("France");
		//dd.selectByIndex(2);
		
		//capture options from the dd
		List<WebElement> options = dd.getOptions();
		System.out.println("no of options in dd are " + options.size());
		
		//printing the options
//		for(int i=0; i<options.size(); i++)
//		{
//			System.out.println(options.get(i).getText());
//		}
//		
//		for(WebElement op:options)
//		{
//			System.out.println(op.getText());
//		}
		
		
		
	}
	
}
