package testpackage;

import java.time.Duration;
import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.WebDriverWait;

public class PracticeDay33BootstarpTable {

	public static void main(String[] args) throws InterruptedException {
		WebDriver driver = new ChromeDriver();
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(3));
		driver.get("https://opensource-demo.orangehrmlive.com/web/index.php/auth/login");

		driver.findElement(By.xpath("//input[@name='username']")).sendKeys("Admin");
		driver.findElement(By.xpath("//input[@name='password']")).sendKeys("admin123");
		driver.findElement(By.xpath("//button[@type='submit']")).click();
		Thread.sleep(3000);
		driver.findElement(By.xpath("//a[contains(@href,'Admin')]")).click();

		// Locate all table rows
		List<WebElement> rows = driver.findElements(By.xpath("//div[@class='oxd-table-body']//div[@role='row']"));

		System.out.println("Total Rows: " + rows.size());

		// Read Username and User Role
		for (WebElement row : rows) {

			List<WebElement> columns = row.findElements(By.xpath("./div[@role='cell']"));

			String username = columns.get(1).getText();
			String userRole = columns.get(2).getText();

			System.out.println("Username: " + username + " | User Role: " + userRole);
		}

	}

}
