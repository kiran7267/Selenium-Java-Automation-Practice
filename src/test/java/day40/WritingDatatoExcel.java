package day40;

import java.io.FileOutputStream;
import java.io.IOException;

import org.apache.poi.xssf.usermodel.XSSFRow;
import org.apache.poi.xssf.usermodel.XSSFSheet;
import org.apache.poi.xssf.usermodel.XSSFWorkbook;

public class WritingDatatoExcel {

	public static void main(String[] args) throws IOException {

		FileOutputStream file = new FileOutputStream("H:\\Selenium Webdriver\\seleniumwebdriver\\testdata\\Book2.xlsx");

		XSSFWorkbook workbook = new XSSFWorkbook();

		XSSFSheet sheet = workbook.createSheet("Sheet1");

		XSSFRow row1 = sheet.createRow(0);
			row1.createCell(0).setCellValue("hello");
			row1.createCell(1).setCellValue(123);
			row1.createCell(2).setCellValue("world");
			row1.createCell(3).setCellValue(456);

		XSSFRow row2 = sheet.createRow(1);
			row2.createCell(0).setCellValue("hello");
			row2.createCell(1).setCellValue(123);
			row2.createCell(2).setCellValue("world");
			row2.createCell(3).setCellValue(456);

		XSSFRow row3 = sheet.createRow(2);
			row3.createCell(0).setCellValue("hello");
			row3.createCell(1).setCellValue(123);
			row3.createCell(2).setCellValue("world");
			row3.createCell(3).setCellValue(456);
			
		workbook.write(file);
		workbook.close();
		file.close();
		
		System.out.println("file is created....");
		
		
	}

}
