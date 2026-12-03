package day33;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import java.util.List;

public class PaginatedWebTable {
    public static void main(String[] args) {
        WebDriver driver = new ChromeDriver();
        driver.manage().window().maximize();
        
        // 1. Navigate to the practice page
        driver.get("https://practice.expandtesting.com/dynamic-pagination-table");
        
        String targetName = "Ethan Thomas"; 
        boolean itemFound = false;

        // 2. Loop through pages dynamically
        while (true) {
            // Fetch all rows on the current page
            List<WebElement> rows = driver.findElements(By.xpath("//table/tbody/tr"));
            
            for (WebElement row : rows) {
                // Check the text of the first column (Student Name)
                String studentName = row.findElement(By.xpath("./td[1]")).getText();
                if (studentName.equals(targetName)) {
                    System.out.println("Match Found! Student: " + studentName);
                    // Extract other data from the same row if needed
                    String major = row.findElement(By.xpath("./td[5]")).getText();
                    System.out.println("Major: " + major);
                    itemFound = true;
                    break;
                }
            }

            if (itemFound) break; // Exit loop if item is found

            // 3. Locate the 'Next' pagination button
            WebElement nextButton = driver.findElement(By.xpath("//a[contains(text(),'Next')]"));
            
            // Check if the 'Next' button is disabled or unavailable
            // Depending on the site, check the "disabled" class or attribute
            String classes = nextButton.findElement(By.xpath("..")).getAttribute("class"); 
            if (classes.contains("disabled")) {
                System.out.println("Target not found. Reached the end of the table.");
                break;
            } else {
                nextButton.click();
                // Brief pause or explicit wait to let the new table content load
                try { Thread.sleep(1000); } catch (InterruptedException e) { e.printStackTrace(); }
            }
        }
        
        driver.close();
    }
}
