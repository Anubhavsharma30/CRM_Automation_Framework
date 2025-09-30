package Extra;

import java.io.FileInputStream;
import java.io.IOException;
import java.sql.Driver;

import org.apache.poi.EncryptedDocumentException;
import org.apache.poi.ss.usermodel.Cell;
import org.apache.poi.ss.usermodel.Row;
import org.apache.poi.ss.usermodel.Sheet;
import org.apache.poi.ss.usermodel.Workbook;
import org.apache.poi.ss.usermodel.WorkbookFactory;

public class GetDataFromPropertiesEXCELFile {
  public static void main(String[] args) throws EncryptedDocumentException, IOException {
	FileInputStream fis = new FileInputStream("C:\\Users\\anubhav\\git\\Selenium_Project\\CRM_vtiger_project\\src\\test\\resources\\Test_Script_data.xlsx");
	Workbook wb = WorkbookFactory.create(fis);
	Sheet sh = wb.getSheet("Organisations");
	Row row = sh.getRow(4);
	Cell cell = row.getCell(1);
	
	String data = cell.getStringCellValue();
	
	System.out.println(data);
	wb.close();
	
}

}
