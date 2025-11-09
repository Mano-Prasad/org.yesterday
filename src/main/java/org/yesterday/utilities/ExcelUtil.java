package org.yesterday.utilities;

import java.io.File;
import java.io.FileInputStream;
import java.io.IOException;

import org.apache.poi.xssf.usermodel.XSSFSheet;
import org.apache.poi.xssf.usermodel.XSSFWorkbook;

public class ExcelUtil {

	File f;
	FileInputStream fis;
	XSSFWorkbook wb;
	XSSFSheet sh;
	
	public ExcelUtil(String path, String sheetname) throws IOException {
		f = new File(path);
        fis = new FileInputStream(f);
        wb = new XSSFWorkbook(fis);
		sh = wb.getSheet(sheetname);
	}
	
	public int rowCount() {
		int num = sh.getLastRowNum()+1;
		return num;
	}

	public int columnCount() {
		short cellNum = sh.getRow(0).getLastCellNum();
		return cellNum;
	}
	
	public String getData(int row, int column) {
		String value = sh.getRow(row).getCell(column).getStringCellValue();
		return value;
	}
	
}
