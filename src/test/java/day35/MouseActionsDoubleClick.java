package day35;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.interactions.Actions;

public class MouseActionsDoubleClick {

	public static void main(String[] args) throws InterruptedException {
		WebDriver driver = new ChromeDriver();
		// driver.manage().window().maximize();

		driver.get("https://testautomationpractice.blogspot.com/");
		WebElement box1 = driver.findElement(By.xpath("//*[@id='field1']"));
		WebElement box2 = driver.findElement(By.xpath("//*[@id='field2']"));
		box1.clear();
		box1.sendKeys("Test");

		WebElement dclick = driver.findElement(By.xpath("//*[@id=\"HTML10\"]/div[1]/button"));

		// Thread.sleep(3000);
		Actions click = new Actions(driver);
		click.doubleClick(dclick).build().perform();

		// will not work as there is no inner text field for box2
		//String text = box2.getText();

		// instead of gettext() use getattribute()
		String text = box2.getAttribute("value");
		System.out.println("Text captured: " + text);

		if (text.equals("Test")) {
			System.out.println("Text copied");
		} else {
			System.out.println("Text not copied");
		}

	}

}
