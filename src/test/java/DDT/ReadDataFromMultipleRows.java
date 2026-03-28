package DDT;

import java.io.FileInputStream;
import java.io.IOException;

import org.apache.poi.EncryptedDocumentException;
import org.apache.poi.ss.usermodel.Sheet;
import org.apache.poi.ss.usermodel.Workbook;
import org.apache.poi.ss.usermodel.WorkbookFactory;

public class ReadDataFromMultipleRows {

	public static void main(String[] args) throws EncryptedDocumentException, IOException {
	FileInputStream fis5 = new FileInputStream("./src/test/resources/TestScriptData.xlsx");
	Workbook wb = WorkbookFactory.create(fis5);
    Sheet sh = wb.getSheet("mobile");
    int rowcount = sh.getLastRowNum();
   
    for(int i=1;i<=rowcount;i++)
    {
    String prodcat = sh.getRow(i).getCell(0).getStringCellValue();//method chaining
   String prodname = sh.getRow(i).getCell(1).getStringCellValue();
   
   System.out.println(prodcat+"==="+prodname);
    }
	}

}

