package day35;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.interactions.Actions;

public class MouseActionsHover {

	public static void main(String[] args) {
		WebDriver driver = new ChromeDriver();
		driver.manage().window().maximize();

		driver.get("https://practice.expandtesting.com/hovers");
		//driver.get("https://rahulshettyacademy.com/AutomationPractice/");
		WebElement img = driver.findElement(By.xpath("//img[@data-testid='img-user-1']"));
		WebElement link = driver.findElement(By.xpath("//a[contains(@href,'users/1')]"));
		
		Actions action = new Actions(driver);
		action.moveToElement(img).build().perform();
		action.moveToElement(link).click().build().perform();
		
	}

}
