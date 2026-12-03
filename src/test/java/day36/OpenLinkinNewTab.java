package day36;

import java.util.ArrayList;
import java.util.List;
import org.openqa.selenium.By;
import org.openqa.selenium.Keys;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.interactions.Actions;

public class OpenLinkinNewTab {

	public static void main(String[] args) throws InterruptedException {
		WebDriver driver = new ChromeDriver();
		// driver.manage().window().maximize();

		driver.get("https://testautomationpractice.blogspot.com/");
		WebElement link = driver.findElement(By.xpath("//*[@id=\'PageList2']/div/ul/li[2]/a"));
		Actions act = new Actions(driver);
		// act.sendKeys(Keys.TAB).sendKeys(Keys.TAB).keyDown(Keys.CONTROL).sendKeys(Keys.ENTER).keyUp(Keys.CONTROL).build().perform();
		act.keyDown(Keys.CONTROL).click(link).keyUp(Keys.CONTROL).build().perform();

		List<String> ids = new ArrayList<>(driver.getWindowHandles());
		// switch to child page
		driver.switchTo().window(ids.get(1));
		Thread.sleep(3000);
		String txt = driver.findElement(By.xpath("//*[@id=\"udemy\"]/div/div[1]/h2")).getText();
		System.out.println(txt);

		// switch to homepage
		driver.switchTo().window(ids.get(0));
		String title = driver.getTitle();
		System.out.println(title);
	}

}
