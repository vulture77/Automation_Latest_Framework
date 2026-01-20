package 	utils;

import java.io.File;
import java.io.FileInputStream;
import java.util.ArrayList;
import java.util.List;
import org.apache.poi.ss.usermodel.Cell;
import org.apache.poi.ss.usermodel.CellType;

import org.apache.poi.ss.usermodel.Row;
import org.apache.poi.ss.usermodel.Sheet;
import org.apache.poi.ss.usermodel.Workbook;
import org.apache.poi.xssf.usermodel.XSSFWorkbook;


public class ExcelReader {
	
	//private static final String FILE_PATH = "test-data/GeneratedEmails.xlsx";
    //private static final String SHEET_NAME = "EmailID";
    
    public static String getExcelData(String FILE_PATH,String SHEET_NAME,int columnIndex)
    
    {
    	File file = new File(FILE_PATH);
    	if(!file.exists())
    	{
    		System.out.println("Excel file not found at"+ FILE_PATH);
    		return null;
    	}
    	
    	try
    	{
    		FileInputStream fis = new FileInputStream(file);
    		Workbook workbook = new XSSFWorkbook(fis);
    		Sheet sheet = workbook.getSheet(SHEET_NAME);
            if (sheet == null) 
            {
                System.out.println("Sheet '" + SHEET_NAME + "' not found.");
                return null;
            }
            
            int lastRowNum = sheet.getLastRowNum();
            if (sheet.getRow(lastRowNum) == null || 
                    sheet.getRow(lastRowNum).getCell(columnIndex) == null) {
                    System.out.println("❗ Data not found in row " + lastRowNum + ", column " + columnIndex);
                    return null;
                }
            String data = sheet.getRow(lastRowNum).getCell(columnIndex).getStringCellValue();
            return data;
        }
    	
    	catch (Exception e) {
			// TODO: handle exception
    		e.printStackTrace();
    		return null;
    		
		}
    	
    }
    public static String[] getUserCredentialsByRow(String filePath, String sheetName, int rowIndex) {
        try {
            FileInputStream fis = new FileInputStream(new File(filePath));
            Workbook workbook = new XSSFWorkbook(fis);
            Sheet sheet = workbook.getSheet(sheetName);

            if (sheet == null || sheet.getRow(rowIndex) == null) {
                System.out.println("❌ Invalid row or sheet");
                return null;
            }

            String email = sheet.getRow(rowIndex).getCell(0).getStringCellValue();
            String password = sheet.getRow(rowIndex).getCell(1).getStringCellValue();

            workbook.close();
            return new String[] { email, password };

        } catch (Exception e) {
            e.printStackTrace();
            return null;
        }
    }
    
    public static String getStringValue(String FILE_PATH,String SHEET_NAME,int row, int columnIndex)
    
    {
    	File file = new File(FILE_PATH);
    	if(!file.exists())
    	{
    		System.out.println("Excel file not found at"+ FILE_PATH);
    		return null;
    	}
    	
    	try
    	{
    		FileInputStream fis = new FileInputStream(file);
    		Workbook workbook = new XSSFWorkbook(fis);
    		Sheet sheet = workbook.getSheet(SHEET_NAME);
            if (sheet == null) 
            {
                System.out.println("Sheet '" + SHEET_NAME + "' not found.");
                return null;
            }
            
            if (sheet.getRow(row) == null || 
                    sheet.getRow(row).getCell(columnIndex) == null) {
                    System.out.println("❗ Data not found in row " + row + ", column " + columnIndex);
                    return null;
                }
            String data = sheet.getRow(row).getCell(columnIndex).getStringCellValue();
            return data;
        }
    	
    	catch (Exception e) {
			// TODO: handle exception
    		e.printStackTrace();
    		return null;
    		
		}
    	
    }
    
    public static Integer getIntegerValueFromSheet(String filePath, String sheetName, int rowIndex, int columnIndex) {
        File file = new File(filePath);

        if (!file.exists()) {
            System.out.println("Excel file not found at: " + filePath);
            return null;
        }

        try (FileInputStream fis = new FileInputStream(file);
             Workbook workbook = new XSSFWorkbook(fis)) {

            Sheet sheet = workbook.getSheet(sheetName);
            if (sheet == null) {
                System.out.println("Sheet '" + sheetName + "' not found.");
                return null;
            }

            Row row = sheet.getRow(rowIndex);
            if (row == null) {
                System.out.println("Row " + rowIndex + " not found.");
                return null;
            }

            Cell cell = row.getCell(columnIndex);
            if (cell == null) {
                System.out.println("Cell at row " + rowIndex + ", column " + columnIndex + " is empty.");
                return null;
            }

            // Handle numeric and string cases
            switch (cell.getCellType()) {
                case NUMERIC:
                    return (int) cell.getNumericCellValue(); // Safe cast to int
                case STRING:
                    String val = cell.getStringCellValue().trim();
                    return Integer.parseInt(val);
                default:
                    System.out.println("Unsupported cell type for integer read: " + cell.getCellType());
                    return null;
            }

        } catch (NumberFormatException e) {
            System.out.println("Cell value is not a valid integer.");
            return null;
        } catch (Exception e) {
            System.out.println("Error reading Excel file:");
            e.printStackTrace();
            return null;
        }
    }
    
    public static int[] getIntegerListFromSheet(String filePath, String sheetName, int rowIndex, int columnIndex) {
        File file = new File(filePath);

        if (!file.exists()) {
            System.out.println("Excel file not found at: " + filePath);
             return new int[0];
        }

        try (FileInputStream fis = new FileInputStream(file);
             Workbook workbook = new XSSFWorkbook(fis)) {

            Sheet sheet = workbook.getSheet(sheetName);
            if (sheet == null) {
                System.out.println("Sheet '" + sheetName + "' not found.");
                return new int[0];
            }

            Row row = sheet.getRow(rowIndex);
            if (row == null) {
                System.out.println("Row " + rowIndex + " not found.");
                return new int[0];
            }

            Cell cell = row.getCell(columnIndex);
            if (cell == null) {
                System.out.println("Cell at row " + rowIndex + ", column " + columnIndex + " is empty.");
                return new int[0];
            }

            // Read the value as string regardless of type
            String cellValue;
            if (cell.getCellType() == CellType.STRING) {
                cellValue = cell.getStringCellValue();
            } else if (cell.getCellType() == CellType.NUMERIC) {
                cellValue = String.valueOf((int) cell.getNumericCellValue()); // convert single number
            } else {
                System.out.println("Unsupported cell type for reading integer list: " + cell.getCellType());
                return new int[0];
            }
            // Convert comma-separated values to list of integers
            List<Integer> result = new ArrayList<>();
            String[] parts = cellValue.split(",");
            for (String part : parts) {
                try {
                    result.add(Integer.parseInt(part.trim()));
                } catch (NumberFormatException e) {
                    System.out.println("Invalid number format for part: " + part);
                }
            }

            int[] resultArray = result.stream().mapToInt(Integer::intValue).toArray();
            return resultArray;

        } catch (Exception e) {
            System.out.println("Error reading Excel file:");
            e.printStackTrace();
            return new int[0];
        }
    }
    
    public static String[] getStringListFromSheet(String filePath, String sheetName, int rowIndex, int columnIndex) {
        File file = new File(filePath);

        if (!file.exists()) {
            System.out.println("Excel file not found at: " + filePath);
            return null;
        }

        try (FileInputStream fis = new FileInputStream(file);
             Workbook workbook = new XSSFWorkbook(fis)) {

            Sheet sheet = workbook.getSheet(sheetName);
            if (sheet == null) {
                System.out.println("Sheet '" + sheetName + "' not found.");
                return null;
            }

            Row row = sheet.getRow(rowIndex);
            if (row == null) {
                System.out.println("Row " + rowIndex + " not found.");
                return null;
            }

            Cell cell = row.getCell(columnIndex);
            if (cell == null) {
                System.out.println("Cell at row " + rowIndex + ", column " + columnIndex + " is empty.");
                return null;
            }

            String cellValue;
            if (cell.getCellType() == CellType.STRING) {
                cellValue = cell.getStringCellValue();
            } else if (cell.getCellType() == CellType.NUMERIC) {
                cellValue = String.valueOf(cell.getNumericCellValue());
            } else {
                System.out.println("Unsupported cell type for string list: " + cell.getCellType());
                return null;
            }

            // Convert comma-separated string to list
            List<String> result = new ArrayList<>();
            String[] parts = cellValue.split(",");
            for (String part : parts) {
                result.add(part.trim());
            }
            String[] resultArray = result.toArray(new String[0]);

            return resultArray;

        } catch (Exception e) {
            System.out.println("Error reading Excel file:");
            e.printStackTrace();
            return null;
        }
    }
    
}
