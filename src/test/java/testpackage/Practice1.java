package testpackage;

import java.time.Duration;
import java.util.ArrayList;
import java.util.List;
import java.util.Set;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class Practice1 {

	public static void main(String[] args) throws InterruptedException {
		WebDriver driver = new ChromeDriver();

		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(5));// implicit

		driver.get("https://testautomationpractice.blogspot.com/");

		driver.findElement(By.id("Wikipedia1_wikipedia-search-input")).sendKeys("Seltos");
		driver.findElement(By.cssSelector("input[type='submit']")).click();

		// Capture all search result links
		List<WebElement> results = driver.findElements(By.xpath("//div[@id='wikipedia-search-result-link']/a"));
		System.out.println("Total search results count: " + results.size());

		// Print each result
//        for (WebElement result : results) {
//            System.out.println(result.getText());
//        }

		// click on each link using for loop
		for (int i = 0; i < results.size(); i++) {
			results.get(i).click();
		}

		// get window ids for every browser window
		Set<String> windowIDs = driver.getWindowHandles();
		// List<String> windowsList = new ArrayList<>(windowIDs);

		for (String winID : windowIDs) {

			driver.switchTo().window(winID);

			String title = driver.getTitle();

			System.out.println(winID);
			System.out.println(title);
			
			Thread.sleep(2000);
			
			if (title.contains("Matthew Selt") || title.contains("Seltos")) {

				driver.close();
			}
		}

	}

}
