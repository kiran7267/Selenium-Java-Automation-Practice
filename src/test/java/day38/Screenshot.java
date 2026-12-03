package day38;

import java.io.File;

import org.openqa.selenium.By;
import org.openqa.selenium.OutputType;
import org.openqa.selenium.TakesScreenshot;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class Screenshot {

	public static void main(String[] args) {
		WebDriver driver = new ChromeDriver();

		driver.get("https://testautomationpractice.blogspot.com/");
		driver.manage().window().maximize();
		
		//capture full page ss
//		TakesScreenshot ts = (TakesScreenshot) driver;
//		File sourcefile = ts.getScreenshotAs(OutputType.FILE);
//		File targetfile = new File("H:\\Selenium Webdriver\\seleniumwebdriver\\Screenshots\\homepage.png");
//		sourcefile.renameTo(targetfile);//copy the sourcefile to targetfile
		
		//capture specific part of page
//		WebElement tablesection = driver.findElement(By.xpath("//*[@id=\"HTML1\"]"));
//		File sourcefile = tablesection.getScreenshotAs(OutputType.FILE);
//		File targetfile = new File("H:\\Selenium Webdriver\\seleniumwebdriver\\Screenshots\\partofpage.png");
//		sourcefile.renameTo(targetfile);//copy the sourcefile to targetfile
		
		//capture screenshot of webelement
		WebElement tablesection = driver.findElement(By.xpath("//*[@id=\"Wikipedia1_wikipedia-search-form\"]/div/span[1]/a/img"));
		File sourcefile = tablesection.getScreenshotAs(OutputType.FILE);
		File targetfile = new File("H:\\Selenium Webdriver\\seleniumwebdriver\\Screenshots\\logo.png");
		sourcefile.renameTo(targetfile);//copy the sourcefile to targetfile
		
		driver.quit();
	}

}
