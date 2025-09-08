package com.utils;

	import org.apache.poi.ss.usermodel.*;
	import org.apache.poi.xssf.usermodel.XSSFWorkbook;

	import java.io.File;
	import java.io.FileInputStream;

	public class ExcelUtils {
	        private static Sheet sheet;
	        private static Workbook workbook;

	        public static void loadExcel(String filePath, String sheetName) throws Exception {
	            FileInputStream fis = new FileInputStream(new File(filePath));
	            workbook = new XSSFWorkbook(fis);
	            sheet = workbook.getSheet(sheetName);
	            fis.close();  // Close FileInputStream after loading workbook
	        }

	        public static int getRowCount() {
	            return sheet.getLastRowNum();
	        }

	        public static String getCellData(int row, int col) {
	            Row r = sheet.getRow(row);
	            Cell cell = r == null ? null : r.getCell(col);
	            return cell == null ? "" : cell.toString();
	        }

	        public static void closeWorkbook() throws Exception {
	            if (workbook != null) {
	                workbook.close();
	            }
	        }
	    }



