package com.givingforce.automation.util;

import java.io.FileOutputStream;
import java.io.IOException;
import java.util.ArrayList;
import java.util.List;

import org.apache.poi.ss.usermodel.Cell;
import org.apache.poi.ss.usermodel.CellStyle;
import org.apache.poi.ss.usermodel.CreationHelper;
import org.apache.poi.ss.usermodel.Font;
import org.apache.poi.ss.usermodel.IndexedColors;
import org.apache.poi.ss.usermodel.Row;
import org.apache.poi.ss.usermodel.Sheet;
import org.apache.poi.ss.usermodel.Workbook;
import org.apache.poi.xssf.usermodel.XSSFWorkbook;
import org.openqa.selenium.WebDriver;

import com.accessibility.AccessibilityScanner;

public class ExcelWriter {

    public void createExcelSheet(List<AccessabilityData> list, String fileName, String urlName) throws IOException {
        String[] columns = { "Sr No", "Type", "Rules", "Violations", "Elements", "Error_ScreenShot URL", "Page URL" };
        List<AccessabilityData> acc = new ArrayList<>();
        for (AccessabilityData l : list) {
            acc.addAll(list);
        }
        ExcelWriter r = new ExcelWriter();
        Workbook workbook = new XSSFWorkbook();
        CreationHelper createHelper = workbook.getCreationHelper();
        Sheet sheet = workbook.createSheet("Accessability");
        Font headerFont = workbook.createFont();
        headerFont.setBold(true);
        headerFont.setFontHeightInPoints((short) 14);
        headerFont.setColor(IndexedColors.RED.getIndex());
        CellStyle headerCellStyle = workbook.createCellStyle();
        headerCellStyle.setFont(headerFont);
        Row headerRow = sheet.createRow(0);
        for (int i = 0; i < columns.length; i++) {
            Cell cell = headerRow.createCell(i);
            cell.setCellValue(columns[i]);
            cell.setCellStyle(headerCellStyle);
        }
        int rowNum = 1;
        for (AccessabilityData data : acc) {
            Row row = sheet.createRow(rowNum++);
            row.createCell(0).setCellValue(data.getSrNo());
            row.createCell(1).setCellValue(data.getType());
            row.createCell(2).setCellValue(data.getRule());
            row.createCell(3).setCellValue(data.getUrl());
            row.createCell(4).setCellValue(data.getElement());
            row.createCell(5).setCellValue(data.getImage_path());
            row.createCell(6).setCellValue(data.getPageUrl());
        }
        for (int i = 0; i < columns.length; i++) {
            sheet.autoSizeColumn(i);
        }
        FileOutputStream fileOut = new FileOutputStream("D:/AccessabilityData/" + fileName + ".xlsx");
        workbook.write(fileOut);
        fileOut.close();
        workbook.close();
    }

    public void writeErrorsAndWarningsToExcel(WebDriver driver, String fileName, String urlName) {
        AccessibilityScanner scanner;
        try {
            scanner = new AccessibilityScanner(driver);
            List<AccessabilityData> errorData = scanner.getAccessabilityErrorsAndwarnings(urlName);
            this.createExcelSheet(errorData, fileName, urlName);
        } catch (IOException e) {
            e.printStackTrace();
        }
    }
}
