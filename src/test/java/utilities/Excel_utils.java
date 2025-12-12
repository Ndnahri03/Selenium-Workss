package utilities;

import java.io.FileInputStream;

import org.apache.poi.ss.usermodel.CellType;
import org.apache.poi.xssf.usermodel.XSSFCell;
import org.apache.poi.xssf.usermodel.XSSFWorkbook;

public class Excel_utils {

	public static int getRowCount(String xl, String sheet) {
		try {
			FileInputStream fi=new FileInputStream(xl);
			XSSFWorkbook wb=new XSSFWorkbook(fi);
			
			return wb.getSheet(sheet).getLastRowNum();
		}
		catch(Exception e)
		{
		
		return 0;
	}
	}

	public static String getCellValString(String xl, String sheet, int r, int s) {
		try {
			FileInputStream fi=new FileInputStream(xl);
			XSSFWorkbook wb=new XSSFWorkbook(fi);
			XSSFCell cell=wb.getSheet(sheet).getRow(r).getCell(s);
			
			if(cell.getCellType()==CellType.STRING)
			{
				return cell.getStringCellValue();
			}
			else {
				return cell.getRawValue();
			}
		}
		catch(Exception e)
		{
		
		return null;
	}
	

}}
