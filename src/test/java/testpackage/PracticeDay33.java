package testpackage;

import java.time.Duration;
import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

public class PracticeDay33 {

	public static void main(String[] args) throws InterruptedException {
		WebDriver driver = new ChromeDriver();
		// driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(3));
		driver.get("https://testautomationpractice.blogspot.com/");
		WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(5));

		// Count total number of pages
		List<WebElement> pageNumbers = driver.findElements(By.xpath("//ul[@id='pagination']/li"));
		int totalPages = pageNumbers.size();
		System.out.println("Total number of pages: " + totalPages);

		// Loop through all 4 pages
		for (int page = 1; page <= 4; page++) {

			System.out.println("Processing Page: " + page);

			// Get all table rows
			List<WebElement> rows = wait.until(ExpectedConditions
					.presenceOfAllElementsLocatedBy(By.xpath("//table[@id='productTable']/tbody/tr")));

			// Read each row
			for (WebElement row : rows) {

				List<WebElement> columns = row.findElements(By.tagName("td"));

				// Read column values
				String id = columns.get(0).getText();
				String name = columns.get(1).getText();
				String price = columns.get(2).getText();

				System.out.println("ID: " + id + " | Name: " + name + " | Price: " + price);

				// Find checkbox in current row
				WebElement checkbox = row.findElement(By.xpath(".//input[@type='checkbox']"));

				// Click checkbox
				if (!checkbox.isSelected()) {
					checkbox.click();
				}

				System.out.println("Checkbox selected for ID: " + id);
			}

			// Navigate to next page
			if (page < 4) {

				WebElement firstRow = rows.get(0);

				WebElement nextPage = wait.until(ExpectedConditions.elementToBeClickable(
						By.xpath("//ul[@id='pagination']//li[normalize-space()='" + (page + 1) + "']")));

				nextPage.click();

				// Wait until previous page is replaced
				wait.until(ExpectedConditions.stalenessOf(firstRow));
			}
		}

		System.out.println("All 4 pages completed!");

		// driver.quit();

	}

}
