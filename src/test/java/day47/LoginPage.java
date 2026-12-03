package day47;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;

public class LoginPage {

	WebDriver driver;

	// constructor
	LoginPage(WebDriver driver) {
		this.driver = driver;
	}

	// locators
	By username = By.xpath("//input[@placeholder='Username']");
	By password = By.xpath("//input[@placeholder='Password']");
	By loginbtn = By.xpath("//button[normalize-space()='Login']");

	// action methods
	public void setUserName(String userid) {
		driver.findElement(username).sendKeys(userid);
	}

	public void setPassword(String pwd) {
		driver.findElement(password).sendKeys(pwd);
	}

	public void btn() {
		driver.findElement(loginbtn).click();
	}
}
