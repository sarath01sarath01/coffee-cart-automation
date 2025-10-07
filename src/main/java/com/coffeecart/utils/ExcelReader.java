package com.coffeecart.utils;

import org.apache.poi.ss.usermodel.*;
import org.apache.poi.xssf.usermodel.XSSFWorkbook;

import java.io.FileInputStream;
import java.io.IOException;
import java.util.HashMap;
import java.util.Map;

public class ExcelReader {
    private Workbook workbook;
    private Sheet sheet;

    public ExcelReader(String filePath) {
        LoggerUtil.info(ExcelReader.class, "Loading Excel file: " + filePath);
        try {
            FileInputStream fis = new FileInputStream(filePath);
            workbook = new XSSFWorkbook(fis);
            LoggerUtil.info(ExcelReader.class, "Excel file loaded successfully");
        } catch (IOException e) {
            LoggerUtil.error(ExcelReader.class, "Failed to load Excel file", e);
            throw new RuntimeException("Failed to load Excel file: " + e.getMessage());
        }
    }

    public Object[][] getTestData(String sheetName) {
        LoggerUtil.info(ExcelReader.class, "Reading test data from sheet: " + sheetName);
        sheet = workbook.getSheet(sheetName);
        if (sheet == null) {
            LoggerUtil.error(ExcelReader.class, "Sheet not found: " + sheetName);
            throw new RuntimeException("Sheet '" + sheetName + "' not found");
        }

        int rowCount = sheet.getLastRowNum();
        int colCount = sheet.getRow(0).getLastCellNum();

        Object[][] data = new Object[rowCount][colCount];

        for (int i = 1; i <= rowCount; i++) {
            Row row = sheet.getRow(i);
            for (int j = 0; j < colCount; j++) {
                Cell cell = row.getCell(j);
                data[i-1][j] = getCellValue(cell);
            }
        }
        return data;
    }

    public Map<String, String> getCoffeeItems() {
        sheet = workbook.getSheet("CoffeeItems");
        Map<String, String> coffeeItems = new HashMap<>();
        
        for (int i = 1; i <= sheet.getLastRowNum(); i++) {
            Row row = sheet.getRow(i);
            String itemName = getCellValue(row.getCell(0)).toString();
            String price = getCellValue(row.getCell(1)).toString();
            coffeeItems.put(itemName, price);
        }
        return coffeeItems;
    }

    private Object getCellValue(Cell cell) {
        if (cell == null) return "";
        
        switch (cell.getCellType()) {
            case STRING:
                return cell.getStringCellValue();
            case NUMERIC:
                if (DateUtil.isCellDateFormatted(cell)) {
                    return cell.getDateCellValue();
                } else {
                    return cell.getNumericCellValue();
                }
            case BOOLEAN:
                return cell.getBooleanCellValue();
            case FORMULA:
                return cell.getCellFormula();
            default:
                return "";
        }
    }

    public void close() {
        try {
            if (workbook != null) {
                workbook.close();
            }
        } catch (IOException e) {
            e.printStackTrace();
        }
    }
}