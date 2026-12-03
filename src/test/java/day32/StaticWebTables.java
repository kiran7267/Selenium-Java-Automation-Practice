package day32;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

public class StaticWebTables {

	public static void main(String[] args) {
		WebDriver driver = new ChromeDriver();
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(3));
		driver.get("https://testautomationpractice.blogspot.com/");
		//driver.manage().window().maximize();
		
		//find total no of rows
		int rows = driver.findElements(By.xpath("//table[@name='BookTable']//tr")).size();
		
		//int rows = driver.findElements(By.tagName("tr")).size();
		System.out.println("number of rows: "+rows);
		
		//find total no of columns
		int columns = driver.findElements(By.xpath("//table[@name='BookTable']//th")).size();
		
		//int columns = driver.findElements(By.tagName("th")).size();
		System.out.println("number of columns: "+columns);
		
		//read data from specific row and column
		String text = driver.findElement(By.xpath("//table[@name='BookTable']//tr[5]//td[1]")).getText();
		System.out.println(text);
		
		//read data from all the rows and columns
//		System.out.println("Bookname"+"\t"+"Author"+"\t"+"Subject"+"\t"+"Price"+"\t");
//		
//		for(int r=2;r<=rows;r++)
//		{
//			for(int c=1;c<=columns;c++)
//			{
//				String data = driver.findElement(By.xpath("//table[@name='BookTable']//tr["+r+"]//td["+c+"]")).getText();
//				System.out.print(data+"\t");
//			}
//			System.out.println();
//		}
//		
		//print book names whose author name is mukesh
//		for(int r=2;r<=rows;r++)
//		{
//			String author = driver.findElement(By.xpath("//table[@name='BookTable']//tr["+r+"]//td[2]")).getText();
//			if(author.equals("Mukesh"))
//			{
//			String bookname = driver.findElement(By.xpath("//table[@name='BookTable']//tr["+r+"]//td[1]")).getText();
//			System.out.println(bookname+"\t"+author);
//			}
//		}
		
		//find total price
		int total=0;
		for(int r=2;r<=rows;r++)
			{
				String price = driver.findElement(By.xpath("//table[@name='BookTable']//tr["+r+"]//td[4]")).getText();
				total = total+Integer.parseInt(price);
			}	
		System.out.println("total price of the book: "+ total);
		
	}

}
