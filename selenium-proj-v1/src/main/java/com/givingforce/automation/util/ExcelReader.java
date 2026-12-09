package com.givingforce.automation.util;

import java.io.File;
import java.io.FileInputStream;
import java.io.IOException;

import org.apache.poi.hssf.usermodel.HSSFWorkbook;
import org.apache.poi.ss.usermodel.Cell;
import org.apache.poi.ss.usermodel.CellType;
import org.apache.poi.ss.usermodel.DateUtil;
import org.apache.poi.ss.usermodel.Sheet;
import org.apache.poi.ss.usermodel.Workbook;
import org.apache.poi.xssf.usermodel.XSSFWorkbook;
import org.apache.poi.ss.usermodel.*;

public class ExcelReader {
	private FileInputStream inputStream;
    private Workbook workbook;
    private final String excelfilepath;
	/*
	public ExcelReader(String string) throws IOException {
		FileInputStream inputStream = new FileInputStream(string);
		if (string.getName().endsWith(".xlsx")) {
			try {
				workbook = new XSSFWorkbook(inputStream);
			} catch (Exception e) {
				e.printStackTrace();
			}
		} else {
			workbook = new HSSFWorkbook(inputStream);
		}
	}
	*/
	
	public ExcelReader(String excelFilePath) throws IOException {
		inputStream = new FileInputStream(new File(excelFilePath));
        if(excelFilePath.endsWith(".xlsx")) {
            try {
                workbook = new XSSFWorkbook(inputStream);
            }catch(Exception e){
                e.printStackTrace();
            }
        }else{
            workbook = new HSSFWorkbook(inputStream);
        }
        excelfilepath = excelFilePath;
        HSSFWorkbook x = new HSSFWorkbook();
    }
	
	public void close() throws IOException {
        inputStream.close();
        workbook = null;
    }

	@SuppressWarnings("deprecation")
	public String getCellStringData(String SheetName, int RowNum, int ColNum) {
		try {
			Sheet sheet = workbook.getSheet(SheetName);
			Cell cell = sheet.getRow(RowNum).getCell(ColNum);
			switch (sheet.getRow(RowNum).getCell(ColNum).getCellTypeEnum()) {
			case STRING:
				return cell.getRichStringCellValue().getString();
			case NUMERIC:
				if (DateUtil.isCellDateFormatted(cell)) {
					return cell.getDateCellValue().toString();
				} else {
					cell.setCellType(CellType.STRING);
					return cell.getStringCellValue();
				}
			case BOOLEAN:
				return Boolean.toString(cell.getBooleanCellValue());
			case FORMULA:
				return cell.getCellFormula();
			case BLANK:
				return "";
			default:
				return cell.getStringCellValue();
			}
		} catch (Exception e) {
			return "";
		}
	}

	public int getRowCount(String SheetName) {
		Sheet sheet;
		try {
			sheet = workbook.getSheet(SheetName);
			return sheet.getPhysicalNumberOfRows();
		} finally {
			sheet = null;
		}
	}

	public int getColumnCount(String SheetName, int RowNum) {
		Sheet sheet;
		try {
			sheet = workbook.getSheet(SheetName);
			return sheet.getRow(RowNum).getPhysicalNumberOfCells();
		} finally {
			sheet = null;
		}
	}
	
	
}
