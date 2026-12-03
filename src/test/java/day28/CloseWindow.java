package day28;

import java.time.Duration;
import java.util.Set;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

public class CloseWindow {

	public static void main(String[] args) throws InterruptedException {

		
		WebDriver driver = new ChromeDriver();

		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(5));//implicit		
		
		driver.navigate().to("https://opensource-demo.orangehrmlive.com/web/index.php/auth/login");
		driver.findElement(By.linkText("OrangeHRM, Inc")).click();
		Thread.sleep(2000);
		
		Set<String> windowids = driver.getWindowHandles();
		
		for(String winid:windowids)
		{
			String title = driver.switchTo().window(winid).getTitle();
			System.out.println(title);
			
			if(title.equals("OrangeHRM: All in One HR Software for Businesses | OrangeHRM"))
			{
				driver.close();
			}
		}
	}

}
