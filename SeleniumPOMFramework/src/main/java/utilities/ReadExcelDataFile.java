package utilities;

import java.io.FileInputStream;
import java.io.FileNotFoundException;
import java.io.FileOutputStream;
import java.io.IOException;
import java.util.Iterator;

import org.apache.poi.ss.usermodel.CellType;
import org.apache.poi.xssf.usermodel.XSSFCell;
import org.apache.poi.xssf.usermodel.XSSFCellStyle;
import org.apache.poi.xssf.usermodel.XSSFRow;
import org.apache.poi.xssf.usermodel.XSSFSheet;
import org.apache.poi.xssf.usermodel.XSSFWorkbook;
import org.apache.poi.ss.usermodel.CellStyle;

public class ReadExcelDataFile {

	public String path;
	public FileInputStream fis = null;
	public FileOutputStream fileOut=null;
	public XSSFWorkbook workbook = null;
	public XSSFSheet sheet = null;
	public XSSFRow row = null;
	public XSSFCell cell = null;

	public ReadExcelDataFile(String path) {
		try {
			fis = new FileInputStream(path);
			workbook = new XSSFWorkbook(fis);

		} catch (Exception e) {
			e.printStackTrace();
		}
	}

	// Get Cell Data in numeric

	public String getCellData(String sheetName, int colNumber, int rowNumber) {

		int sheetIndex = workbook.getSheetIndex(sheetName);

		if (sheetIndex == -1) {
			return "";
		}

		if (rowNumber <= 0) {
			return "";
		}

		if (colNumber < 0) {
			return "";
		}

		sheet = workbook.getSheetAt(sheetIndex);
		row = sheet.getRow(0);

		row = sheet.getRow(rowNumber - 1);

		if (row == null) {
			return "";
		}

		cell = row.getCell(colNumber);
		if (cell == null) {
			return "";
		}

		if (cell.getCellType() == CellType.STRING) {
			return cell.getStringCellValue();
		} else if (cell.getCellType() == CellType.NUMERIC || cell.getCellType() == CellType.FORMULA) {
			String cellText = String.valueOf(cell.getNumericCellValue());
			return cellText;
		} else if (cell.getCellType() == CellType.BLANK) {
			return "";
		} else {
			return String.valueOf(cell.getBooleanCellValue());
		}

	}

	// Get cell data

	public String getCellData(String sheetName, String colName, int rowNumber) {

		int sheetIndex = workbook.getSheetIndex(sheetName);

		if (sheetIndex == -1) {
			return "";
		}

		if (rowNumber <= 0) {
			return "";
		}

		sheet = workbook.getSheetAt(sheetIndex);
		row = sheet.getRow(0);

		int colum_Num = -1;

		for (int i = 0; i < row.getLastCellNum(); i++) {
			if (row.getCell(i).getStringCellValue().trim().equals(colName.trim())) {
				colum_Num = i;
			}

		}

		if (colum_Num == -1) {
			return "";

		}

		row = sheet.getRow(rowNumber - 1);

		if (row == null) {
			return "";
		}

		cell = row.getCell(colum_Num);
		if (cell == null) {
			return "";
		}

		if (cell.getCellType() == CellType.STRING) {
			return cell.getStringCellValue();
		} else if (cell.getCellType() == CellType.NUMERIC || cell.getCellType() == CellType.FORMULA) {
			String cellText = String.valueOf(cell.getNumericCellValue());
			return cellText;
		} else if (cell.getCellType() == CellType.BLANK) {
			return "";
		} else {
			return String.valueOf(cell.getBooleanCellValue());
		}

	}

	// To get number of column
	public int getColumnCount(String sheetName) {

		int sheetIndex = workbook.getSheetIndex(sheetName);
		if (sheetIndex == -1) {
			return 0;
		} else {
			sheet = workbook.getSheetAt(sheetIndex);
			row = sheet.getRow(0);
			return row.getLastCellNum();

		}
	}

	// To get number of rows
	public int getRowCount(String sheetName) {

		int sheetIndex = workbook.getSheetIndex(sheetName);
		if (sheetIndex == -1) {
			return 0;
		} else {
			sheet = workbook.getSheetAt(sheetIndex);
			System.out.println(sheet.getLastRowNum() + 1);
			return sheet.getLastRowNum() + 1;
		}
	}
	
	
	public boolean setCellData(String sheetName, String colName, int rowNum, String data) {
        // ****************** Returns true if data is set successfully else false ******************
        try {
            // 1. Open the file input stream and load the workbook
            fis = new FileInputStream(path);
            workbook = new XSSFWorkbook(fis);

            // Row number must be positive (since it's 1-based)
            if (rowNum <= 0) {
                return false;
            }

            // 2. Find the sheet index and column number
            int index = workbook.getSheetIndex(sheetName);
            int colNum = -1;

            if (index == -1) {
                return false; // Sheet name not found
            }

            sheet = workbook.getSheetAt(index);

            // Find the column number (colNum) by iterating through the header row (row 0)
            row  = sheet.getRow(0);
           // if (row != null) {
                for (int i = 0; i < row.getLastCellNum(); i++) {
                    //cell headerCell = row.getCell(i);
                    // Ensure cell is not null and content matches the column name
                    if (row.getCell(i).getStringCellValue().trim().equals(colName)) {
                        colNum = i;
                        break;
                    }
                }
//             else {
//                // If header row (Row 0) does not exist, we cannot determine the column
//                System.out.println("Header row (Row 0) does not exist in sheet: " + sheetName);
//                return false;
//            }

            // If column name is not found, return false
            if (colNum == -1) {
                System.out.println("Column '" + colName + "' not found in header.");
                return false;
            }

            // 3. Prepare the cell for writing
            // Auto size the column (as seen in the image)
            sheet.autoSizeColumn(colNum);

            // Get or Create the row (rowNum is 1-based, index is rowNum - 1)
            row = sheet.getRow(rowNum - 1);
            if (row == null) {
                row = sheet.createRow(rowNum - 1);
            }

            // Get or Create the cell
            cell = row.getCell(colNum);
            if (cell == null) {
                cell = row.createCell(colNum);
            }

            // 4. Apply cell style (WrapText) and set the value
           CellStyle cs = workbook.createCellStyle();
            cs.setWrapText(true);
            cell.setCellStyle(cs);

            cell.setCellValue(data);

            // 5. Write the changes back to the file
            fis.close(); // Close the input stream before writing
            fileOut = new FileOutputStream(path);
            workbook.write(fileOut);
            fileOut.close();

        } catch (FileNotFoundException e) {
            System.err.println("Error: File not found at path: " + path);
            e.printStackTrace();
            return false;
        } catch (IOException e) {
            System.err.println("Error: IO exception during file access.");
            e.printStackTrace();
            return false;
        } catch (Exception e) {
            // General catch block as seen in the image
            e.printStackTrace();
            return false;
        }
        return true;
    }
}
