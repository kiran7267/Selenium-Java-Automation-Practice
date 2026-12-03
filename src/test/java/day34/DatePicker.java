package day34;

import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class DatePicker {

	// select future date
	static void selectFutureDate(WebDriver driver, String month, String year, String date) {

		while (true) {
			String currentmonth = driver.findElement(By.xpath("//*[@id=\"ui-datepicker-div\"]/div/div/span[1]"))
					.getText();
			String currentyear = driver.findElement(By.xpath("//*[@id=\"ui-datepicker-div\"]/div/div/span[2]"))
					.getText();

			if (currentmonth.equals(month) && currentyear.equals(year)) {
				break;
			}
			driver.findElement(By.xpath("//*[@id=\"ui-datepicker-div\"]/div/a[2]/span")).click();
		}

		List<WebElement> alldates = driver
				.findElements(By.xpath("//*[@id=\"ui-datepicker-div\"]/table//tbody//tr//td//a"));

		for (WebElement dt : alldates) {
			if (dt.getText().equals(date)) {
				dt.click();
				break;
			}

		}

	}

	// select past date
	static void selectPastDate(WebDriver driver, String month, String year, String date) {
		while (true) {
			String currentmonth = driver.findElement(By.xpath("//*[@id=\"ui-datepicker-div\"]/div/div/span[1]"))
					.getText();
			String currentyear = driver.findElement(By.xpath("//*[@id=\"ui-datepicker-div\"]/div/div/span[2]"))
					.getText();

			if (currentmonth.equals(month) && currentyear.equals(year)) {
				break;
			}
			driver.findElement(By.xpath("//*[@id=\"ui-datepicker-div\"]/div/a[1]/span")).click();
		}

		List<WebElement> alldates = driver
				.findElements(By.xpath("//*[@id=\"ui-datepicker-div\"]/table//tbody//tr//td//a"));

		for (WebElement dt : alldates) {
			if (dt.getText().equals(date)) {
				dt.click();
				break;
			}

		}
	}

	public static void main(String[] args) {
		WebDriver driver = new ChromeDriver();
		// driver.manage().window().maximize();

		driver.get("https://jqueryui.com/datepicker/");
		driver.switchTo().frame(0);

		// 1. using sendkeys
		// driver.findElement(By.xpath("//*[@id=\"datepicker\"]")).sendKeys("11/05/2026");

		// 2. using date picker
		String year = "2025";
		String month = "December";
		String date = "26";

		driver.findElement(By.xpath("//*[@id=\"datepicker\"]")).click();

		selectPastDate(driver, month, year, date);

	}

}
