package day40;

import java.io.FileInputStream;
import java.io.IOException;

import org.apache.poi.xssf.usermodel.XSSFCell;
import org.apache.poi.xssf.usermodel.XSSFRow;
import org.apache.poi.xssf.usermodel.XSSFSheet;
import org.apache.poi.xssf.usermodel.XSSFWorkbook;

public class ReadingDataFromExcel {

	public static void main(String[] args) throws IOException {

		FileInputStream file = new FileInputStream("H:\\Selenium Webdriver\\seleniumwebdriver\\testdata\\Book1.xlsx");

		XSSFWorkbook workbook = new XSSFWorkbook(file);

		XSSFSheet sheet = workbook.getSheet("Sheet1");

		int totalrows = sheet.getLastRowNum();

		int totalcells = sheet.getRow(1).getLastCellNum();

		System.out.println("total number of rows: " + totalrows);
		System.out.println("total number of cells: " + totalcells);

		for (int r = 0; r <= totalrows; r++) {
			XSSFRow currentrow = sheet.getRow(r);

			for (int c = 0; c < totalcells; c++) {
				XSSFCell currentcell = currentrow.getCell(c);
				System.out.print(currentcell.toString() + "\t");
			}
			System.out.println();
		}
		workbook.close();
		file.close();
	}

}
