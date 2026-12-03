package day38;

import java.io.File;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.chrome.ChromeOptions;

public class EnableExtensionAdBlock {

	public static void main(String[] args) {
		
		ChromeOptions options = new ChromeOptions();
		
		File file = new File("H:\\Selenium Webdriver\\seleniumwebdriver\\CRX Files\\uBlock-Origin-Lite-Chrome-Web-Store.crx");
		
		System.out.println("File exists: " + file.exists());

		//options.addArguments("--disable-features=DisableLoadExtensionCommandLineSwitch");
		
		options.addExtensions(file);
		
		WebDriver driver = new ChromeDriver(options);

		driver.get("https://text-compare.com/");
		driver.manage().window().maximize();
		
	}

}
