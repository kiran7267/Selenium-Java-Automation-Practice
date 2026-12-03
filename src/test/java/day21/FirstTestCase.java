package day21;

import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.WebDriver;


public class FirstTestCase {

	public static void main(String[] args) {

		// launch browser
		//ChromeDriver driver = new ChromeDriver();
		WebDriver driver = new ChromeDriver();
		//WebDriver driver = new EdgeDriver();
		driver.manage().window().maximize();
		
		//open url
		driver.get("https://testautomationpractice.blogspot.com/");
		
		//validate title
		String title=driver.getTitle();
		if(title.equals("Automation Testing Practice"))
		{
			System.out.println("Test passed");
		}
		else
		{
			System.out.println("Test failed");
		}
		
		//close browser
		driver.quit();
	}
	

}
