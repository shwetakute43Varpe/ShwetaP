package Product;

import java.util.HashMap;
import java.util.Map;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.chrome.ChromeOptions;
import org.openqa.selenium.edge.EdgeDriver;
import org.openqa.selenium.firefox.FirefoxDriver;
import org.testng.Reporter;
import org.testng.annotations.Test;

import BaseTest.BaseClass;
import ObjectRepository.HomePage;
import ObjectRepository.LoginPage;
import ObjectRepository.ProductPage;
import genericUtility.ExcelUtility;
import genericUtility.JavaUtility;
import genericUtility.PropertiesFileUtility;
import genericUtility.WebDriverUtility;

public class ProductTest extends BaseClass {

	@Test(groups = "regression" )
	public void toCreateProdTest() throws Throwable 
	{
		//object created for generic utility
	
		ExcelUtility eutil= new ExcelUtility();
		JavaUtility jutil= new JavaUtility();
		
		//reading data from properties file
		
		

//actual script





//read data from excel
String proname = eutil.toReadDataFromExcel("mobile", 3, 1);


//create product
HomePage hp = new HomePage(driver);
ProductPage pp = new ProductPage(driver);

hp.getProduct().click();
hp.getaddprodBtn().click();
pp.getProdnameTF().sendKeys(proname);

//dropdown1
WebElement cat = pp.getProdcatgryTF();

wutil.select(cat, "Electronics");


WebElement qun = pp.getQuntTF();
qun.clear();
qun.sendKeys("12");
WebElement price = pp.getPriceTF();
price.clear();
price.sendKeys("23");

//DropDown2
WebElement ven = pp.getVenidTF();
wutil.select("Vendor_46116 - (Electronics)", ven);


pp.getAddBtn().click();
Thread.sleep(2000);
////validation
//WebElement toastmsg = pp.gettoastingMsg();
//  wutil.waitForVisibilityofWebElement(toastmsg, driver);
//String msg = toastmsg.getText();
// 
//if(msg.contains("Mob4567")) {
//	  System.out.println("Product Created"); 
//}
//
//else {
//	   System.out.println("Product not Created");  
//}


pp.getcloseMsg().click();


//logout



	}
}
