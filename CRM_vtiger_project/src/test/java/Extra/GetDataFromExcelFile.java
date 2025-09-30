
package Extra;
import java.io.IOException;

import org.apache.poi.EncryptedDocumentException;
import org.apache.poi.ss.usermodel.Cell;
import org.apache.poi.ss.usermodel.Row;
import org.apache.poi.ss.usermodel.Sheet;
import org.apache.poi.ss.usermodel.Workbook;
import org.apache.poi.ss.usermodel.WorkbookFactory;

import java.io.FileInputStream;

        public class GetDataFromExcelFile {
	    public static void main(String[] args) throws EncryptedDocumentException, IOException  {
		FileInputStream fis = new FileInputStream("D:\\workspace\\18nov2024\\CRM_vtiger_project\\src\\test\\resources\\Test_Script_data.xlsx");
        Workbook wb = WorkbookFactory.create(fis);
		
		Sheet sh = wb.getSheet("Organisations");
		
        Row row = sh.getRow(3);
		
		Cell cell = row.getCell(0);
		
		String value1 = cell.getStringCellValue();
		
		System.out.println(value1);
		
		wb.close();
	}

}
