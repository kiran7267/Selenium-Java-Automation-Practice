package day39;

import java.io.IOException;
import java.net.HttpURLConnection;
import java.net.URI;
import java.net.URL;
import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.chrome.ChromeOptions;

public class BrokenLinks {

	public static void main(String[] args) throws IOException {

		ChromeOptions options = new ChromeOptions();
		options.addArguments("--headless=new");// setting for headlessmode of execution

		WebDriver driver = new ChromeDriver(options);

		driver.get("https://testautomationpractice.blogspot.com/");
		driver.manage().window().maximize();

		List<WebElement> links = (List<WebElement>) driver.findElements(By.tagName("a"));
		System.out.println("total no of links: " + links.size());
		
		int noOfBrokenLinks=0;

		for (WebElement linkElement : links) {
			String hrefattvalue = linkElement.getAttribute("href");

			if (hrefattvalue == null || hrefattvalue.isEmpty()) {
				System.out.println("href attribute value is emtpy or null");
				continue;
			}

			// hit url to server
			try {
				URI uri = URI.create(hrefattvalue);
				URL linkURL = uri.toURL();// converted href value from string to URl format
				HttpURLConnection connlinkURL = (HttpURLConnection) linkURL.openConnection(); // open connection to
																								// server
				connlinkURL.connect();// connect to server and send request to the server

				if (connlinkURL.getResponseCode() >= 400) {
					System.out.println(hrefattvalue + "====>broken link");
					noOfBrokenLinks++;
				} else {
					System.out.println(hrefattvalue + "====>not a broken link");
				}
			} catch (Exception e) {
			}

		}
		System.out.println("No of broken links: "+noOfBrokenLinks);

	}

}
