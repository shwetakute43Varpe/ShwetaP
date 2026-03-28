package HelperAttributes;

import java.io.FileInputStream;

import java.io.IOException;
import java.time.Duration;

import org.apache.poi.EncryptedDocumentException;
import org.apache.poi.ss.usermodel.Sheet;
import org.apache.poi.ss.usermodel.Workbook;
import org.apache.poi.ss.usermodel.WorkbookFactory;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.edge.EdgeDriver;
import org.testng.annotations.Test;


public class DataProviderforMultiRows {

	@Test(dataProvider = "logindetails")
	public void login(String username, String pwd) throws InterruptedException
	{
		WebDriver driver= new EdgeDriver();
		driver.manage().window().maximize();
		
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
		
		
		//login to Ninza CRM
		driver.get("http://49.249.28.218:8098/");
		driver.findElement(By.id("username")).sendKeys(username);
		driver.findElement(By.id("inputPassword")).sendKeys(pwd);
		driver.findElement(By.xpath("//button[text()=\"Sign In\"]")).click();
		Thread.sleep(2000);
		driver.quit();
		
	}
	
	
	//step1
	@org.testng.annotations.DataProvider//instead of @DataProvider
	public Object[][] logindetails() throws EncryptedDocumentException, IOException
	{
		FileInputStream fis = new FileInputStream("./src/test/resources/TestScriptDataforDP.xlsx");
		Workbook wb = WorkbookFactory.create(fis);
	    Sheet sh = wb.getSheet("login");
	    int rowCount= sh.getLastRowNum();
	    
	    Object[][] objarr = new Object[rowCount][2];
	    for(int i =0;i<rowCount;i++)
	    {
	    	objarr[i][0]=sh.getRow(i+1).getCell(0).getStringCellValue();
	    	objarr[i][1]=sh.getRow(i+1).getCell(1).getStringCellValue();
	    }	
	    return 	objarr;
	    	
	}
	
}
