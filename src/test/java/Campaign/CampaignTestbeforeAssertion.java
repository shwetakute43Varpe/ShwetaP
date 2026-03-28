package Campaign;

import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import org.testng.annotations.Test;
import org.testng.asserts.SoftAssert;

import BaseTest.BaseClass;
import ObjectRepository.CampaignPage;
import ObjectRepository.HomePage;
import genericUtility.ExcelUtility;
import genericUtility.JavaUtility;

public class CampaignTestbeforeAssertion extends BaseClass {

	//1 st test case
	
	@Test(groups = "regression")
	public void tocreateCampaignwithMandetoryfildTest() throws Throwable
	{
		
		ExcelUtility eutil= new ExcelUtility();
		JavaUtility jutil= new JavaUtility();
		
		
		
//read data from excel
		String campname = eutil.toReadDataFromExcel("Campaign", 1, 2);
		String target = eutil.toReadDataFromExcel("Campaign", 1, 3);
		

//create campaign
	HomePage hp = new HomePage(driver);
	CampaignPage cp = new CampaignPage(driver);
		
hp.getCreatecampBtn().click();

cp.getCampnameTF().sendKeys(campname);
WebElement size = cp.getTargetTF();
size.clear();
size.sendKeys(target);

driver.findElement(By.name("targetAudience")).sendKeys("men");
driver.findElement(By.xpath("//textarea[@name=\"description\"]")).sendKeys("Hand and craft with best quality.");
cp.getCreateCampSubmitBtn().click();

//validation
WebElement toastmsg = cp.getToastmsg();
wutil.waitForVisibilityofWebElement(toastmsg, driver);
String msg = toastmsg.getText();

if(msg.contains(campname)) {
	  System.out.println("Campaign Created"); 
 }
 
 else {
	   System.out.println("Campaign not Created");  
 }
cp.getClosemsg().click();


	}
	
	//test case 2 1st will execute
	@Test (groups = "smoke")
	public void tocreateCampaignwithExpectedDateTest() throws Throwable
	{
		//object created for generic utility
				
				ExcelUtility eutil= new ExcelUtility();
				JavaUtility jutil= new JavaUtility();
			
			

				//read data from excel
						String campaign2 = eutil.toReadDataFromExcel("Campaign", 1, 2);
						String target2 = eutil.toReadDataFromExcel("Campaign", 1, 3);
				//future date
				String datereq = jutil.toGetReqDate(30);
				
				//create campaign
				HomePage hp = new HomePage(driver);
				CampaignPage cp = new CampaignPage(driver);
				
				hp.getCreatecampBtn().click();
				cp.getCampnameTF().sendKeys(campaign2);
				WebElement size = cp.getTargetTF();
				size.clear();
				size.sendKeys(target2);
				
				cp.getDateTF().sendKeys(datereq);
				Thread.sleep(2000);
				
				
		        cp.getCreateCampSubmitBtn().click();
			
		        //validation
		       WebElement toastmsg = cp.getToastmsg();
		       wutil.waitForVisibilityofWebElement(toastmsg, driver);
		       String msg = toastmsg.getText();
		        
		       if(msg.contains(campaign2)) {
		     	  System.out.println("Campaign Created"); 
		        }
		        
		        else {
		     	   System.out.println("Campaign not Created");  
		        }
		       cp.getClosemsg().click();
		      
			}	
		
	
	@Test(groups = "smoke")
	public void tocreateCampaignwithStatusTest() throws Throwable
	{
		
		//object created for generic utility
	
		ExcelUtility eutil= new ExcelUtility();
		JavaUtility jutil= new JavaUtility();
		
	
	
		//read data from excel
		String campaign3 = eutil.toReadDataFromExcel("Campaign", 1, 2);
		String target3 = eutil.toReadDataFromExcel("Campaign", 1, 3);
		String status = eutil.toReadDataFromExcel("Campaign", 1, 4);
		
		//future date
		String datereq = jutil.toGetReqDate(30);
		
		
		//create campaign
		HomePage hp = new HomePage(driver);
		CampaignPage cp = new CampaignPage(driver);
		
		hp.getCreatecampBtn().click();
		cp.getCampnameTF().sendKeys(campaign3);
		WebElement size = cp.getTargetTF();
		size.clear();
		size.sendKeys(target3);
		cp.getDateTF().sendKeys(datereq);
		Thread.sleep(2000);
		
		cp.getStatusTF().sendKeys(status);
		
        cp.getCreateCampSubmitBtn().click();
	
        //validation
       WebElement toastmsg = cp.getToastmsg();
       wutil.waitForVisibilityofWebElement(toastmsg, driver);
       String msg = toastmsg.getText();
        
       if(msg.contains(campaign3)) {
     	  System.out.println("Campaign Created"); 
        }
        
        else {
     	   System.out.println("Campaign not Created");  
        }
       cp.getClosemsg().click();
      
       //logout
   
	}
}
