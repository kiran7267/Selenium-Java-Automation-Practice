package day37;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class UploadFiles {

	public static void main(String[] args) {
		WebDriver driver = new ChromeDriver();

		driver.get("https://testautomationpractice.blogspot.com/");
//		driver.findElement(By.xpath("//*[@id='singleFileInput']")).sendKeys("C:\\Users\\DELL\\Desktop\\practice.txt");
//		driver.findElement(By.xpath("//*[@id='singleFileForm']/button")).click();
//		WebElement validation = driver.findElement(By.xpath("//*[@id='singleFileStatus']"));
//		System.out.println(validation.getText());
		
		//upload multiple files
		String file1 = "C:\\\\Users\\\\DELL\\\\Desktop\\\\practice.txt";
		String file2 = "C:\\\\Users\\\\DELL\\\\Desktop\\\\practice2.txt";
		
		driver.findElement(By.xpath("//input[@id='multipleFilesInput']")).sendKeys(file1 + "\n" + file2 );
		driver.findElement(By.xpath("//button[normalize-space()='Upload Multiple Files']")).click();
		

		

	}

}
