package day38;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.chrome.ChromeOptions;

public class HeadlessMode {

	public static void main(String[] args) {
		
		ChromeOptions options = new ChromeOptions();
		options.addArguments("--headless=new");//setting for headlessmode of execution
		WebDriver driver = new ChromeDriver(options);
		
		
		driver.get("https://testautomationpractice.blogspot.com/");
		driver.manage().window().maximize();
		String title = driver.getTitle();
		if (title.equals("Automation Testing Practice")) 
		{
			System.out.println("Test passed");
		} else 
		{
			System.out.println("Test failed");
		}
	}

}
