package testpackage;

import java.time.Duration;
import java.util.Arrays;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.Select;

public class PracticeDay32 {

	public static void main(String[] args) throws InterruptedException {
		WebDriver driver = new ChromeDriver();
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(3));
		driver.get("https://blazedemo.com/");

		WebElement departure = driver.findElement(By.xpath("//select[@name='fromPort']"));
		Select dep = new Select(departure);
		dep.selectByValue("Mexico City");
		WebElement destination = driver.findElement(By.xpath("//select[@name='toPort']"));
		Select des = new Select(destination);
		des.selectByValue("New York");
		driver.findElement(By.xpath("//input[@value='Find Flights']")).click();
		Thread.sleep(2000);

		int rows = driver.findElements(By.xpath("//table[@class='table']//tbody//tr")).size();

		System.out.println("Total rows: " + rows);

		double[] prices = new double[rows];

		for (int r = 1; r <= rows; r++) {
			String price = driver.findElement(By.xpath("//table[@class='table']//tbody//tr[" + r + "]//td[6]")).getText();
			//System.out.println(price);
			// Remove $ symbol and convert String to double
			prices[r - 1] = Double.parseDouble(price.replace("$", ""));
		}

//		// Print original array
//		System.out.println("Original Prices: " + Arrays.toString(prices));
//		// Sort in ascending order
//		Arrays.sort(prices);
//		// Print sorted array
//		System.out.println("Prices in Ascending Order: " + Arrays.toString(prices));

		double minPrice = prices[0];

		for (int i = 1; i < prices.length; i++) {
			if (prices[i] < minPrice) {
				minPrice = prices[i];
			}
		}

		System.out.println("Lowest Price: $" + minPrice);

		// Find the row containing the lowest price
		for (int r = 1; r <= rows; r++) {
			String price = driver.findElement(By.xpath("//table[@class='table']//tbody//tr[" + r + "]//td[6]")).getText();

			double currentPrice = Double.parseDouble(price.replace("$", ""));

			if (currentPrice == minPrice) {
				// Click Choose This Flight in the same row
				driver.findElement(By.xpath("//table[@class='table']//tbody//tr[" + r + "]//input[@type='submit']")).click();
				break;
			}
		}

		//fill other details
		driver.findElement(By.xpath("//*[@id=\"inputName\"]")).sendKeys("John");
		driver.findElement(By.xpath("//*[@id=\"address\"]")).sendKeys("1st street");
		driver.findElement(By.xpath("//*[@id=\"city\"]")).sendKeys("Paris");
		driver.findElement(By.xpath("//*[@id=\"state\"]")).sendKeys("Paris");
		driver.findElement(By.xpath("//*[@id=\"state\"]")).sendKeys("12345");
		driver.findElement(By.xpath("//*[@id=\"creditCardNumber\"]")).sendKeys("55448444");
		driver.findElement(By.xpath("//*[@id=\"nameOnCard\"]")).sendKeys("John Smith");
		driver.findElement(By.xpath("/html/body/div[2]/form/div[11]/div/input")).click();
		
		//verify text
		String actualmsg = driver.findElement(By.xpath("/html/body/div[2]/div/h1")).getText();
		String expectedmsg = "Thank you for your purchase today!";
		if(actualmsg.equals(expectedmsg))
		{
		    System.out.println("PASS: Thank you for your purchase text is displayed");
		}
		else
		{
		    System.out.println("FAIL: Expected message does not match");
		    System.out.println("Actual Message: " + actualmsg);
		}

	}

}
