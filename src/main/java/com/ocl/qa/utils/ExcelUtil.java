package com.ocl.qa.utils;

import java.io.FileInputStream;
import java.io.FileOutputStream;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Calendar;
import java.util.List;

import org.apache.poi.ss.usermodel.Cell;
import org.apache.poi.ss.usermodel.CellType;
import org.apache.poi.ss.usermodel.DateUtil;
import org.apache.poi.ss.usermodel.Row;
import org.apache.poi.ss.usermodel.Sheet;
import org.apache.poi.ss.usermodel.Workbook;
import org.apache.poi.xssf.usermodel.XSSFCell;
import org.apache.poi.xssf.usermodel.XSSFCellStyle;
import org.apache.poi.xssf.usermodel.XSSFCreationHelper;
import org.apache.poi.xssf.usermodel.XSSFRow;
import org.apache.poi.xssf.usermodel.XSSFSheet;
import org.apache.poi.xssf.usermodel.XSSFWorkbook;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;

public class ExcelUtil {

	public String path;
	public FileInputStream fis = null;
	public FileOutputStream fileOut = null;
	private static XSSFWorkbook workbook = null;
	private static XSSFSheet sheet = null;
	private static XSSFRow row = null;
	private static XSSFCell cell = null;

	public ExcelUtil(String path) {

		this.path = path;
		try {
			fis = new FileInputStream(path);
			workbook = new XSSFWorkbook(fis);
			sheet = workbook.getSheetAt(0);
			fis.close();
		} catch (Exception e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}
	}

	public int getRowCount(String sheetName) {
		int index = workbook.getSheetIndex(sheetName);
		if (index == -1)
			return 0;
		else {
			sheet = workbook.getSheetAt(index);
			int number = sheet.getLastRowNum() + 1;
			return number;
		}

	}

	@SuppressWarnings("static-access")
	public String getCellData(String sheetName, String colName, int rowNum) {
		try {
			if (rowNum <= 0)
				return "Invalid row number";

			int index = workbook.getSheetIndex(sheetName);
			if (index == -1)
				return "Sheet " + sheetName + " does not exist";

			sheet = workbook.getSheetAt(index);
			row = sheet.getRow(0);
			if (row == null)
				return "Header row is empty";

			int col_Num = -1;

			// Find the column index for the specified column name
			for (int i = 0; i < row.getLastCellNum(); i++) {
				if (row.getCell(i) != null && row.getCell(i).getStringCellValue().trim().equals(colName.trim())) {
					col_Num = i;
					break;
				}
			}

			if (col_Num == -1)
				return "Column " + colName + " does not exist";

			// Handle the forward-fill logic for Rolename column
			for (int i = 1; i < sheet.getLastRowNum(); i++) {
				XSSFRow currentRow = sheet.getRow(i);
				if (currentRow == null)
					continue;

				XSSFCell roleNameCell = currentRow.getCell(col_Num);
				if (roleNameCell == null || roleNameCell.getCellType() == CellType.BLANK) {
					// Forward-fill the value from the previous row
					XSSFRow previousRow = sheet.getRow(i - 1);
					if (previousRow != null) {
						XSSFCell previousCell = previousRow.getCell(col_Num);
						if (previousCell != null) {
							currentRow.createCell(col_Num).setCellValue(previousCell.getStringCellValue());
						}
					}
				}
			}

			// Fetch the value for the specified row and column
			row = sheet.getRow(rowNum - 1);
			if (row == null)
				return "Row " + rowNum + " does not exist";

			cell = row.getCell(col_Num);
			if (cell == null)
				return ""; // Empty cell

			// Return cell data based on its type
			switch (cell.getCellType()) {
			case STRING:
				return cell.getStringCellValue();
			case NUMERIC:
				if (DateUtil.isCellDateFormatted(cell)) {
					Calendar cal = Calendar.getInstance();
					cal.setTime(DateUtil.getJavaDate(cell.getNumericCellValue()));
					return cal.get(Calendar.DAY_OF_MONTH) + "/" + (cal.get(Calendar.MONTH) + 1) + "/"
							+ cal.get(Calendar.YEAR);
				}
				return String.valueOf(cell.getNumericCellValue());
			case BOOLEAN:
				return String.valueOf(cell.getBooleanCellValue());
			case BLANK:
				return "";
			default:
				return "Unsupported cell type";
			}
		} catch (Exception e) {
			e.printStackTrace();
			return "Error processing row " + rowNum + " or column " + colName;
		}
	}

	public static String getCellData(String sheetName, int colNum, int rowNum) {
		try {
			if (rowNum <= 0)
				return "";

			int index = workbook.getSheetIndex(sheetName);

			if (index == -1)
				return "";

			sheet = workbook.getSheetAt(index);
			row = sheet.getRow(rowNum - 1);
			if (row == null)
				return "";
			cell = row.getCell(colNum);
			if (cell == null)
				return "";

			//
			if (cell.getCellType().name().equals("STRING"))
				return cell.getStringCellValue();

			//
			// if (cell.getCellType().STRING != null)
			// return cell.getStringCellValue();
			else if ((cell.getCellType().name().equals("NUMERIC")) || (cell.getCellType().name().equals("FORMULA"))) {

				String cellText = String.valueOf(cell.getNumericCellValue());
				if (DateUtil.isCellDateFormatted(cell)) {
					// format in form of M/D/YY
					double d = cell.getNumericCellValue();

					Calendar cal = Calendar.getInstance();
					cal.setTime(DateUtil.getJavaDate(d));
					cellText = (String.valueOf(cal.get(Calendar.YEAR))).substring(2);
					cellText = cal.get(Calendar.MONTH) + 1 + "/" + cal.get(Calendar.DAY_OF_MONTH) + "/" + cellText;

					// System.out.println(cellText);

				}

				return cellText;
			} else if (cell.getCellType().BLANK != null)
				return "";
			else
				return String.valueOf(cell.getBooleanCellValue());
		} catch (Exception e) {

			e.printStackTrace();
			return "row " + rowNum + " or column " + colNum + " does not exist  in xls";
		}
	}

	// returns true if data is set successfully else false
	public boolean setCellData(String sheetName, String colName, int rowNum, String data) {
		try {
			fis = new FileInputStream(path);
			workbook = new XSSFWorkbook(fis);

			if (rowNum <= 0)
				return false;

			int index = workbook.getSheetIndex(sheetName);
			int colNum = -1;
			if (index == -1)
				return false;

			sheet = workbook.getSheetAt(index);

			row = sheet.getRow(0);
			for (int i = 0; i < row.getLastCellNum(); i++) {
				// System.out.println(row.getCell(i).getStringCellValue().trim());
				if (row.getCell(i).getStringCellValue().trim().equals(colName))
					colNum = i;
			}
			if (colNum == -1)
				return false;

			sheet.autoSizeColumn(colNum);
			row = sheet.getRow(rowNum - 1);
			if (row == null)
				row = sheet.createRow(rowNum - 1);

			cell = row.getCell(colNum);
			if (cell == null)
				cell = row.createCell(colNum);

			// cell style
			// CellStyle cs = workbook.createCellStyle();
			// cs.setWrapText(true);
			// cell.setCellStyle(cs);
			cell.setCellValue(data);

			fileOut = new FileOutputStream(path);

			workbook.write(fileOut);

			fileOut.close();

		} catch (Exception e) {
			e.printStackTrace();
			return false;
		}
		return true;
	}
	// returns true if data is set successfully else false
	// public boolean setCellData(String sheetName,String colName,int rowNum,
	// String data,String url){
	// //System.out.println("setCellData setCellData******************");
	// try{
	// fis = new FileInputStream(path);
	// workbook = new XSSFWorkbook(fis);
	//
	// if(rowNum<=0)
	// return false;
	//
	// int index = workbook.getSheetIndex(sheetName);
	// int colNum=-1;
	// if(index==-1)
	// return false;
	//
	//
	// sheet = workbook.getSheetAt(index);
	// //System.out.println("A");
	// row=sheet.getRow(0);
	// for(int i=0;i<row.getLastCellNum();i++){
	// //System.out.println(row.getCell(i).getStringCellValue().trim());
	// if(row.getCell(i).getStringCellValue().trim().equalsIgnoreCase(colName))
	// colNum=i;
	// }
	//
	// if(colNum==-1)
	// return false;
	// sheet.autoSizeColumn(colNum);
	// row = sheet.getRow(rowNum-1);
	// if (row == null)
	// row = sheet.createRow(rowNum-1);
	//
	// cell = row.getCell(colNum);
	// if (cell == null)
	// cell = row.createCell(colNum);
	//
	// cell.setCellValue(data);
	// XSSFCreationHelper createHelper = workbook.getCreationHelper();
	//
	// //cell style for hyperlinks
	// //by default hypelrinks are blue and underlined
	// CellStyle hlink_style = workbook.createCellStyle();
	// XSSFFont hlink_font = workbook.createFont();
	// hlink_font.setUnderline(XSSFFont.U_SINGLE);
	// hlink_font.setColor(IndexedColors.BLUE.getIndex());
	// hlink_style.setFont(hlink_font);
	// //hlink_style.setWrapText(true);
	//
	// XSSFHyperlink link = createHelper.createHyperlink(Xls_Reader.LINK_FILE);
	// link.setAddress(url);
	// cell.setHyperlink(link);
	// cell.setCellStyle(hlink_style);
	//
	// fileOut = new FileOutputStream(path);
	// workbook.write(fileOut);
	//
	// fileOut.close();
	//
	// }
	// catch(Exception e){
	// e.printStackTrace();
	// return false;
	// }
	// return true;
	// }

	// returns true if sheet is created successfully else false
	public boolean addSheet(String sheetname) {

		FileOutputStream fileOut;
		try {
			workbook.createSheet(sheetname);
			fileOut = new FileOutputStream(path);
			workbook.write(fileOut);
			fileOut.close();
		} catch (Exception e) {
			e.printStackTrace();
			return false;
		}
		return true;
	}

	// returns true if sheet is removed successfully else false if sheet does
	// not exist
	public boolean removeSheet(String sheetName) {
		int index = workbook.getSheetIndex(sheetName);
		if (index == -1)
			return false;

		FileOutputStream fileOut;
		try {
			workbook.removeSheetAt(index);
			fileOut = new FileOutputStream(path);
			workbook.write(fileOut);
			fileOut.close();
		} catch (Exception e) {
			e.printStackTrace();
			return false;
		}
		return true;
	}

	// returns true if column is created successfully
	public boolean addColumn(String sheetName, String colName) {
		// System.out.println("**************addColumn*********************");

		try {
			fis = new FileInputStream(path);
			workbook = new XSSFWorkbook(fis);
			int index = workbook.getSheetIndex(sheetName);
			if (index == -1)
				return false;

			XSSFCellStyle style = workbook.createCellStyle();
			// style.setFillForegroundColor(HSSFColor.GREY_40_PERCENT.index);
			// style.setFillPattern(HSSFCellStyle.SOLID_FOREGROUND);

			sheet = workbook.getSheetAt(index);

			row = sheet.getRow(0);
			if (row == null)
				row = sheet.createRow(0);

			// cell = row.getCell();
			// if (cell == null)
			// System.out.println(row.getLastCellNum());
			if (row.getLastCellNum() == -1)
				cell = row.createCell(0);
			else
				cell = row.createCell(row.getLastCellNum());

			cell.setCellValue(colName);
			cell.setCellStyle(style);

			fileOut = new FileOutputStream(path);
			workbook.write(fileOut);
			fileOut.close();

		} catch (Exception e) {
			e.printStackTrace();
			return false;
		}

		return true;

	}

	// removes a column and all the contents
	public boolean removeColumn(String sheetName, int colNum) {
		try {
			if (!isSheetExist(sheetName))
				return false;
			fis = new FileInputStream(path);
			workbook = new XSSFWorkbook(fis);
			sheet = workbook.getSheet(sheetName);
			XSSFCellStyle style = workbook.createCellStyle();
			// style.setFillForegroundColor(HSSFColor.GREY_40_PERCENT.index);
			XSSFCreationHelper createHelper = workbook.getCreationHelper();
			// style.setFillPattern(XSSFCellStyle.NO_FILL);
			for (int i = 0; i < getRowCount(sheetName); i++) {
				row = sheet.getRow(i);
				if (row != null) {
					cell = row.getCell(colNum);
					if (cell != null) {
						cell.setCellStyle(style);
						row.removeCell(cell);
					}
				}
			}
			fileOut = new FileOutputStream(path);
			workbook.write(fileOut);
			fileOut.close();
		} catch (Exception e) {
			e.printStackTrace();
			return false;
		}
		return true;

	}

	// find whether sheets exists
	public boolean isSheetExist(String sheetName) {
		int index = workbook.getSheetIndex(sheetName);
		if (index == -1) {
			index = workbook.getSheetIndex(sheetName.toUpperCase());
			if (index == -1)
				return false;
			else
				return true;
		} else
			return true;
	}

	// returns number of columns in a sheet
	public int getColumnCount(String sheetName) {
		// check if sheet exists
		if (!isSheetExist(sheetName))
			return -1;

		sheet = workbook.getSheet(sheetName);
		row = sheet.getRow(0);

		if (row == null)
			return -1;

		return row.getLastCellNum();

	}

	// String sheetName, String testCaseName,String keyword ,String URL,String
	// message
	// public boolean addHyperLink(String sheetName,String
	// screenShotColName,String testCaseName,int index,String url,String
	// message){
	// //System.out.println("ADDING addHyperLink******************");
	//
	// url=url.replace('\\', '/');
	// if(!isSheetExist(sheetName))
	// return false;
	//
	// sheet = workbook.getSheet(sheetName);
	//
	// for(int i=2;i<=getRowCount(sheetName);i++){
	// if(getCellData(sheetName, 0, i).equalsIgnoreCase(testCaseName)){
	// //System.out.println("**caught "+(i+index));
	// setCellData(sheetName, screenShotColName, i+index, message,url);
	// break;
	// }
	// }
	//
	//
	// return true;
	// }

	public int getCellRowNum(String sheetName, String colName, String cellValue) {

		for (int i = 2; i <= getRowCount(sheetName); i++) {
			if (getCellData(sheetName, colName, i).equalsIgnoreCase(cellValue)) {
				return i;
			}
		}
		return -1;

	}

	@SuppressWarnings("static-access")
	public List<String> getColumnData(String sheetName, String colName, int startRow, int endRow) {
		List<String> columnData = new ArrayList<>();

		try {
			if (startRow <= 0 || endRow < startRow)
				throw new IllegalArgumentException("Invalid row range");

			int index = workbook.getSheetIndex(sheetName);
			int col_Num = -1;

			if (index == -1)
				throw new IllegalArgumentException("Sheet not found: " + sheetName);

			sheet = workbook.getSheetAt(index);
			row = sheet.getRow(0);

			// Identify the column index by column name
			for (int i = 0; i < row.getLastCellNum(); i++) {
				if (row.getCell(i).getStringCellValue().trim().equals(colName.trim())) {
					col_Num = i;
					break;
				}
			}

			if (col_Num == -1)
				throw new IllegalArgumentException("Column not found: " + colName);

			// Fetch data for the specified range of rows
			for (int rowNum = startRow; rowNum <= endRow; rowNum++) {
				row = sheet.getRow(rowNum - 1);
				if (row == null) {
					columnData.add(""); // Add empty value for blank rows
					continue;
				}

				cell = row.getCell(col_Num);

				if (cell == null) {
					columnData.add(""); // Add empty value for blank cells
					continue;
				}

				switch (cell.getCellType().name()) {
				case "STRING":
					columnData.add(cell.getStringCellValue());
					break;
				case "NUMERIC":
				case "FORMULA":
					if (DateUtil.isCellDateFormatted(cell)) {
						Calendar cal = Calendar.getInstance();
						cal.setTime(DateUtil.getJavaDate(cell.getNumericCellValue()));
						String cellText = (cal.get(Calendar.MONTH) + 1) + "/" + cal.get(Calendar.DAY_OF_MONTH) + "/"
								+ cal.get(Calendar.YEAR);
						columnData.add(cellText);
					} else {
						columnData.add(String.valueOf(cell.getNumericCellValue()));
					}
					break;
				case "BOOLEAN":
					columnData.add(String.valueOf(cell.getBooleanCellValue()));
					break;
				case "BLANK":
					columnData.add("");
					break;
				default:
					columnData.add("");
				}
			}

		} catch (Exception e) {
			e.printStackTrace();
			columnData.add("Error: " + e.getMessage());
		}

		return columnData;
	}

	public List<String> getHeaders(String sheetName) {
		List<String> headers = new ArrayList<>();
		FileInputStream fis = null;
		XSSFWorkbook workbook = null;

		try {
			// Load the workbook
			fis = new FileInputStream(path); // 'path' should be the file path of the Excel file
			workbook = new XSSFWorkbook(fis);

			// Get the sheet by name
			int index = workbook.getSheetIndex(sheetName);
			if (index == -1)
				return headers; // Sheet not found, return empty list

			XSSFSheet sheet = workbook.getSheetAt(index);

			// Get the first row (headers)
			Row headerRow = sheet.getRow(0);
			if (headerRow == null)
				return headers; // No header row, return empty list

			// Extract headers from the first row
			for (Cell cell : headerRow) {
				if (cell.getCellType() == CellType.STRING) {
					String headerName = cell.getStringCellValue().trim();
					if (!headerName.isEmpty()) {
						headers.add(headerName);
					}
				}
			}

		} catch (Exception e) {
			e.printStackTrace();
		} finally {
			try {
				if (fis != null)
					fis.close();
				if (workbook != null)
					workbook.close();
			} catch (Exception ex) {
				ex.printStackTrace();
			}
		}
		return headers;
	}
	public void performActionsBasedOnExcel(String sheetName, WebDriver driver) {
	    List<String> validPermissions = Arrays.asList("Read", "Write", "View", "Delete");
	    FileInputStream fis = null;
	    Workbook workbook = null;

	    try {
	        // Load the workbook and sheet
	        fis = new FileInputStream(path);
	        workbook = new XSSFWorkbook(fis);
	        Sheet sheet = workbook.getSheet(sheetName);

	        // Get headers from the first row
	        Row headerRow = sheet.getRow(0);
	        if (headerRow == null) {
	            System.out.println("No headers found!");
	            return;
	        }

	        // Iterate over each header (feature) in the Excel sheet
	        for (int colIndex = 0; colIndex < headerRow.getLastCellNum(); colIndex++) {
	            Cell headerCell = headerRow.getCell(colIndex);
	            if (headerCell == null || headerCell.getCellType() != CellType.STRING)
	                continue;

	            String featureName = headerCell.getStringCellValue().trim();

	            // Locate the feature in the web application
	            String featureXpath = "//tbody/tr[td[1][text()='" + featureName + "']]";
	            WebElement featureRow;
	            try {
	                featureRow = driver.findElement(By.xpath(featureXpath));
	            } catch (Exception e) {
	                System.out.println("Feature not found in web table: " + featureName);
	                continue; // Skip to the next feature
	            }

	            // Reset labelIndex for each feature
	            int labelIndex = 1;

	            // Iterate over permissions for this feature
	            for (String permission : validPermissions) {
	                try {
	                    // Construct XPath for the specific permission label checkbox
	                    String permissionXpath = featureXpath + "//div/label[" + labelIndex + "]/input";
	                    System.out.println("Constructed XPath: " + permissionXpath);

	                    // Locate and interact with the checkbox
	                    WebElement checkbox = driver.findElement(By.xpath(permissionXpath));
	                    if (!checkbox.isSelected()) {
	                        checkbox.click();
	                        System.out.println("Clicked checkbox for: " + featureName + " -> " + permission);
	                    } else {
	                        System.out.println("Checkbox already selected for: " + featureName + " -> " + permission);
	                    }

	                    // Increment label index for the next permission
	                    labelIndex++;

	                } catch (Exception e) {
	                    System.out.println("Checkbox not found for: " + featureName + " -> " + permission);
	                }
	            }
	        }

	    } catch (Exception e) {
	        e.printStackTrace();
	    } finally {
	        try {
	            if (fis != null)
	                fis.close();
	            if (workbook != null)
	                workbook.close();
	        } catch (Exception ex) {
	            ex.printStackTrace();
	        }
	    }
	}

}
