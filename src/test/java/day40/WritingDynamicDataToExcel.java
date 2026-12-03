package day40;

import java.io.FileOutputStream;
import java.io.IOException;
import java.util.Scanner;

import org.apache.poi.xssf.usermodel.XSSFCell;
import org.apache.poi.xssf.usermodel.XSSFRow;
import org.apache.poi.xssf.usermodel.XSSFSheet;
import org.apache.poi.xssf.usermodel.XSSFWorkbook;

public class WritingDynamicDataToExcel {

	public static void main(String[] args) throws IOException {
		FileOutputStream file = new FileOutputStream("H:\\Selenium Webdriver\\seleniumwebdriver\\testdata\\Book3.xlsx");

		XSSFWorkbook workbook = new XSSFWorkbook();

		XSSFSheet sheet = workbook.createSheet("Dynamic Sheet");

		Scanner sc = new Scanner(System.in);

		System.out.println("Enter Required Rows: ");
		int noOfRows = sc.nextInt();

		System.out.println("Enter Required Cells: ");
		int noOfCells = sc.nextInt();

		for (int r = 0; r < noOfRows; r++) {
			XSSFRow currentrow = sheet.createRow(r);

			for (int c = 0; c < noOfCells; c++) {
				XSSFCell currentcell = currentrow.createCell(c);
				currentcell.setCellValue(sc.next());
			}
		}

		workbook.write(file);
		workbook.close();
		file.close();
		System.out.println("New Workbook Created....");
	}

}
