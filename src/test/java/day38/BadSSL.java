package day38;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.chrome.ChromeOptions;

public class BadSSL {

	public static void main(String[] args) {
		
		ChromeOptions options = new ChromeOptions();
		options.setAcceptInsecureCerts(true);
		WebDriver driver = new ChromeDriver(options);

		driver.get("https://expired.badssl.com/");
		//driver.manage().window().maximize();
		String txt = driver.getTitle();
		System.out.println(txt);
	}

}
