package day36;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WindowType;
import org.openqa.selenium.chrome.ChromeDriver;

public class TabsAndWindows {

	public static void main(String[] args) {
		WebDriver driver = new ChromeDriver();

		driver.get("https://testautomationpractice.blogspot.com/");
		//driver.switchTo().newWindow(WindowType.TAB);//open another link in new tab
		driver.switchTo().newWindow(WindowType.WINDOW);//open another link in new window
		driver.get("https://google.com");
	}

}
