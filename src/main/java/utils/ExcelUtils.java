package utils;

import java.io.File;
import java.io.FileInputStream;
import java.io.FileOutputStream;
import java.io.IOException;
import java.time.LocalDateTime;

import org.apache.poi.xssf.usermodel.XSSFWorkbook;
import org.apache.poi.ss.usermodel.Row;
import org.apache.poi.ss.usermodel.Sheet;
import org.apache.poi.ss.usermodel.Workbook;

public class ExcelUtils 
{

	public static void writeValueToExcel(String FILE_PATH,String SHEET_NAME ,String val) 
	{
        writeValueToExcel(FILE_PATH, SHEET_NAME, val, -1, -1);

	}
	
	public static void writeValueToExcel(String FILE_PATH, String SHEET_NAME, String val, int rowIndex, int colIndex) {

	{
		Workbook workbook;
		Sheet sheet;
		
		//make a directory to place the file
		File folder = new File("test-data");
		folder.mkdirs();
		
		File file = new File(folder+"/"+FILE_PATH);
		try
		{
		if(file.exists())
		{
			FileInputStream fis = new FileInputStream(file);
			workbook = new XSSFWorkbook(fis);
			sheet=workbook.getSheet(SHEET_NAME);
			fis.close();
		}
	
		else {
            workbook = new XSSFWorkbook();
            sheet = workbook.createSheet(SHEET_NAME);
		}
		
		Row row;
        int targetRow;
        int targetCol;

        if (rowIndex >= 0 && colIndex >= 0) {
            // Case 2: Write to specified cell
            targetRow = rowIndex;
            targetCol = colIndex;
        } else {
            // Case 1: Find first empty row in column 0
            targetCol = 0;
            targetRow = 0;
            while (sheet.getRow(targetRow) != null &&
                   sheet.getRow(targetRow).getCell(0) != null &&
                   !sheet.getRow(targetRow).getCell(0).toString().isEmpty()) {
                targetRow++;
            }
        }

        row = sheet.getRow(targetRow);
        if (row == null) row = sheet.createRow(targetRow);
        row.createCell(targetCol).setCellValue(val);

        // Optional: If appending, write timestamp in next column
        if (rowIndex < 0 && colIndex < 0) {
            row.createCell(1).setCellValue(LocalDateTime.now().toString());
        }

        FileOutputStream fos = new FileOutputStream(file);
        workbook.write(fos);
        workbook.close();
        fos.close();

        System.out.println("📥 Value written at row " + targetRow + ", column " + targetCol);
    } catch (IOException e) {
        e.printStackTrace();
        
    }
	}
	}
}

