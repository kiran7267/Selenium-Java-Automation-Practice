package day28;

import java.time.Duration;
import java.util.ArrayList;
import java.util.List;
import java.util.Set;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

public class HandleBrowserWindows {

	public static void main(String[] args) throws InterruptedException {

		
		WebDriver driver = new ChromeDriver();

		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(5));//implicit		
		
		driver.navigate().to("https://opensource-demo.orangehrmlive.com/web/index.php/auth/login");
		driver.findElement(By.linkText("OrangeHRM, Inc")).click();
		Thread.sleep(2000);
		
		Set<String> windowids = driver.getWindowHandles();
		
		//approach1
//		List<String> windowlist = new ArrayList<>(windowids);
//		
//		String parentid = windowlist.get(0);
//		String childid = windowlist.get(1);
//		
//		//switch to childid
//		driver.switchTo().window(childid);
//		System.out.println(driver.getTitle());
		
		//approach 2
		for (String winid:windowids)
		{
			String title = driver.switchTo().window(winid).getTitle();
			
			if(title.equals("OrangeHRM")) 
			{
				System.out.println(driver.getCurrentUrl());
			}
			
		}
		
		
		
		
		
	}

}
