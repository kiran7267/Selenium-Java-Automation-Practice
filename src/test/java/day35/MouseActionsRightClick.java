package day35;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.interactions.Actions;

public class MouseActionsRightClick {

	public static void main(String[] args) throws InterruptedException {
		WebDriver driver = new ChromeDriver();
		//driver.manage().window().maximize();

		//driver.get("https://demoqa.com/buttons");
		driver.get("https://swisnl.github.io/jQuery-contextMenu/demo.html");

		WebElement rclick = driver.findElement(By.xpath("//span[@class='context-menu-one btn btn-neutral']"));
		WebElement lclick = driver.findElement(By.xpath("/html/body/ul/li[1]"));
		Thread.sleep(3000);

		Actions click = new Actions(driver);
		click.contextClick(rclick).build().perform();
		click.moveToElement(lclick).click().build().perform();
		
		driver.switchTo().alert().accept();
	}

}
