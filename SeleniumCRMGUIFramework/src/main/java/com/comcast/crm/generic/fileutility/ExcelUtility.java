package com.comcast.crm.generic.fileutility;

import java.io.FileInputStream;
import java.io.FileOutputStream;
import java.io.IOException;

import org.apache.poi.EncryptedDocumentException;


import org.apache.poi.ss.usermodel.Workbook;
import org.apache.poi.ss.usermodel.WorkbookFactory;

public class ExcelUtility {

	public String getDataFromExcel(String sheetname, int rowNum, int celNum)
			throws EncryptedDocumentException, IOException {

		FileInputStream fis1 = new FileInputStream("./testData/Testscriptdata3.xlsx");
		Workbook wb = WorkbookFactory.create(fis1);
		String data = wb.getSheet(sheetname).getRow(rowNum).getCell(celNum).getStringCellValue();

		wb.close();
		return data;

	}

	public int getRowcount(String sheetname) throws EncryptedDocumentException, IOException {

		FileInputStream fis1 = new FileInputStream("./testData/Testscriptdata3.xlsx");
		Workbook wb = WorkbookFactory.create(fis1);
		int rowcount = wb.getSheet(sheetname).getLastRowNum();

		wb.close();
		return rowcount;

	}

	public void setDataIntoExcel(String sheetname, int rowNum, int celNum)
			throws EncryptedDocumentException, IOException {

		FileInputStream fis1 = new FileInputStream("./testData/Testscriptdata3.xlsx");
		Workbook wb = WorkbookFactory.create(fis1);
		wb.getSheet(sheetname).getRow(rowNum).createCell(celNum);

		FileOutputStream fos = new FileOutputStream("./testData/Testscriptdata3.xlsx");
		wb.write(fos);

		wb.close();

	}
}
