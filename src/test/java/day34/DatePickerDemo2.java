package day34;

import java.time.Month;
import java.util.HashMap;
import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.Select;

public class DatePickerDemo2 {

	static Month convertMonth(String month) {
		HashMap<String, Month> monthMap = new HashMap<String, Month>();

		monthMap.put("Jan", Month.JANUARY);
		monthMap.put("Feb", Month.FEBRUARY);
		monthMap.put("Mar", Month.MARCH);
		monthMap.put("Apr", Month.APRIL);
		monthMap.put("May", Month.MAY);
		monthMap.put("Jun", Month.JUNE);
		monthMap.put("Jul", Month.JULY);
		monthMap.put("Aug", Month.AUGUST);
		monthMap.put("Sep", Month.SEPTEMBER);
		monthMap.put("Oct", Month.OCTOBER);
		monthMap.put("Nov", Month.NOVEMBER);
		monthMap.put("Dec", Month.DECEMBER);

		Month vmonth = monthMap.get(month);

		if (vmonth == null) {
			System.out.println("Invalid month...");
		}
		return vmonth;
	}

	public static void main(String[] args) {
		WebDriver driver = new ChromeDriver();
		driver.manage().window().maximize();

		driver.get("https://testautomationpractice.blogspot.com/");

		String requiredYear = "2025";
		String requiredMonth = "Dec";
		String requiredDate = "26";

		driver.findElement(By.xpath("//*[@id=\"txtDate\"]")).click();
		// select requiredYear
		WebElement yeardd = driver.findElement(By.xpath("//*[@id=\"ui-datepicker-div\"]/div/div/select[2]"));
		Select selectYear = new Select(yeardd);
		selectYear.selectByVisibleText(requiredYear);

		while (true)

		{
			// get displayMonth
			String displayMonth = driver.findElement(By.xpath("//*[@id=\"ui-datepicker-div\"]/div/div/select[1]"))
					.getText();

			// convert required and display month to month objects
			Month expectedMonth = convertMonth(requiredMonth);
			Month currentMonth = convertMonth(displayMonth);

			// compare
			int result = expectedMonth.compareTo(currentMonth);
			// 0 months are equal
			// >0 future month
			// <0 past month

			if (result < 0) {
				driver.findElement(By.xpath("//*[@id=\"ui-datepicker-div\"]/div/a[1]/span")).click();
			} else if (result > 0) {
				driver.findElement(By.xpath("//*[@id=\"ui-datepicker-div\"]/div/a[2]/span")).click();
			} else {
				break;
			}

		}
		
		//select required date
		List <WebElement> alldate = driver.findElements(By.xpath("//*[@id=\"ui-datepicker-div\"]/table//tbody//tr//td//a"));
		
		for(WebElement dt:alldate)
		{
			if(dt.getText().equals(requiredDate))
			{
				dt.clear();
				break;
			}
		}

	}

}
