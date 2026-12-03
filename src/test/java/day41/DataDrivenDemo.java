package day41;

import java.io.IOException;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.chrome.ChromeOptions;
import org.openqa.selenium.support.ui.Select;

public class DataDrivenDemo {

	public static void main(String[] args) throws IOException, InterruptedException {
		ChromeOptions options = new ChromeOptions();
		options.addArguments("--headless=new");// setting for headlessmode of execution

		WebDriver driver = new ChromeDriver();

		driver.get("https://www.sbisecurities.in/calculators/fd-calculator");
		
		String filepath = "H:\\Selenium Webdriver\\seleniumwebdriver\\testdata\\FDTestData.xlsx";
		
		int rows = ExcelUtils.getRowCount(filepath, "Sheet1");
		
		for(int i=1; i<=rows; i++)
		{
			//read data from excel
			String investment = ExcelUtils.getCellData(filepath, "Sheet1", i, 0);
			String noofyears = ExcelUtils.getCellData(filepath, "Sheet1", i, 1);
			String interestrate = ExcelUtils.getCellData(filepath, "Sheet1", i, 2);
			String frequency = ExcelUtils.getCellData(filepath, "Sheet1", i, 3);
			String exp_mvalue = ExcelUtils.getCellData(filepath, "Sheet1", i, 4);
			
			//pass above data into application
			driver.findElement(By.xpath("(//input[@id='input_fd_investment'])[1]")).sendKeys(investment);
			driver.findElement(By.xpath("(//input[@id='input_fd_investment'])[2]")).sendKeys(noofyears);
			driver.findElement(By.xpath("(//input[@id='input_interest'])[1]")).sendKeys(interestrate);
			Select freq = new Select (driver.findElement(By.xpath("(//select[@id='frequency'])[1]")));
			freq.selectByVisibleText(frequency);
			driver.findElement(By.xpath("(//button[normalize-space()='Calculate'])[1]")).click();
			
			//validation
			String act_mvalue = driver.findElement(By.xpath("//p[contains(text(), 'Amount')]//span")).getText();
			
			// Remove currency symbol, commas and spaces
			exp_mvalue = exp_mvalue.replaceAll("[^0-9.]", "");
			act_mvalue = act_mvalue.replaceAll("[^0-9.]", "");
			
			if(Double.parseDouble(exp_mvalue)==Double.parseDouble(act_mvalue))
			{
				System.out.println("Test Passed");
				ExcelUtils.setCellData(filepath, "Sheet1", i, 6, "Pass");
				ExcelUtils.fillGreenColor(filepath, "Sheet1", i, 6);
			}
			else
			{
				System.out.println("Test failed");
				ExcelUtils.setCellData(filepath, "Sheet1", i, 6, "Fail");
				ExcelUtils.fillRedColor(filepath, "Sheet1", i, 6);
			}
			Thread.sleep(3000);
			driver.findElement(By.xpath("(//input[@id='input_fd_investment'])[1]")).clear();
			driver.findElement(By.xpath("(//input[@id='input_fd_investment'])[2]")).clear();
			driver.findElement(By.xpath("(//input[@id='input_interest'])[1]")).clear();
		}
	}

}
