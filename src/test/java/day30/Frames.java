package day30;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class Frames {

	public static void main(String[] args) {

		
		WebDriver driver = new ChromeDriver();
		driver.get("https://ui.vision/demo/webtest/frames/");
		driver.manage().window().maximize();

//		//frame1
//		WebElement frame1 = driver.findElement(By.xpath("//frame[@src='frame_1.html']"));
//		driver.switchTo().frame(frame1);
//		driver.findElement(By.xpath("//input[@name='mytext1']")).sendKeys("test");
//		
//		//frame2
//		driver.switchTo().defaultContent();// to comeout of the frame1
//		
//		WebElement frame2 = driver.findElement(By.xpath("//frame[@src='frame_2.html']"));
//		driver.switchTo().frame(frame2);
//		driver.findElement(By.xpath("//input[@name='mytext2']")).sendKeys("frame2");

		//frame3 iframe
		WebElement frame3 = driver.findElement(By.xpath("//frame[@src='frame_3.html']"));
		driver.switchTo().frame(frame3);
		driver.findElement(By.xpath("//input[@name='mytext3']")).sendKeys("frame3");

		//go to innerframe
		driver.switchTo().frame(0); //switching to iframe using index as there is only one frame inside fram3
		driver.findElement(By.xpath("//div[@id='i9']//div[@class='AB7Lab Id5V1']")).click();
		
		
		
		
	}

}
