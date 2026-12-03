package day41;

import java.io.FileInputStream;
import java.io.FileNotFoundException;
import java.io.IOException;
import java.util.Properties;
import java.util.Set;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

public class ReadingDataFromPropertiesFile {

	public static void main(String[] args) throws InterruptedException, IOException {
		
		
		
		//location of propery=ty file
		FileInputStream file = new FileInputStream("H:\\Selenium Webdriver\\seleniumwebdriver\\testdata\\config.properties");
	
		//loading property file
		Properties propertiesobj = new Properties();
		propertiesobj.load(file);
		
		//reading data from property file
		String url = propertiesobj.getProperty("appurl");
		String userid = propertiesobj.getProperty("id");
		String userpassword = propertiesobj.getProperty("password");
		
		System.out.println(url+ " "+userid+" "+userpassword);
		
		Set<String> keys = propertiesobj.stringPropertyNames();
		System.out.println(keys);
		
//		WebDriver driver = new ChromeDriver();
//		driver.get(url);
//		Thread.sleep(3000);
//		driver.findElement(By.name("username")).sendKeys(userid);
//		Thread.sleep(1000);
//		driver.findElement(By.name("password")).sendKeys(userpassword);
//		Thread.sleep(1000);
//		driver.findElement(By.cssSelector("button[type='submit']")).click();
//	
	
	}

}
