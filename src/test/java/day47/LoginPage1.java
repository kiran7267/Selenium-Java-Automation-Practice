package day47;

import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

public class LoginPage1 {

	WebDriver driver;

	// constructor
	LoginPage1(WebDriver driver) {
		this.driver = driver;
		PageFactory.initElements(driver, this);
	}

	// locators
//	By username = By.xpath("//input[@placeholder='Username']");
//	By password = By.xpath("//input[@placeholder='Password']");
//	By loginbtn = By.xpath("//button[normalize-space()='Login']");

	@FindBy(xpath = "//input[@placeholder='Username']")
	WebElement txt_username;
	@FindBy(xpath = "//input[@placeholder='Password']")
	WebElement txt_password;
	@FindBy(xpath = "//button[normalize-space()='Login']")
	WebElement loginbtn;
	@FindBy(tagName="a")
	List<WebElement> links;

	// action methods
	public void setUserName(String userid) {
		txt_username.sendKeys(userid);
	}

	public void setPassword(String pwd) {
		txt_password.sendKeys(pwd);
	}

	public void btn() {
		loginbtn.click();
	}
}
