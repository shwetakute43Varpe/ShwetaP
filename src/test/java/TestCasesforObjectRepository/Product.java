package TestCasesforObjectRepository;

import java.io.FileInputStream;
import java.io.IOException;
import java.time.Duration;
import java.util.HashMap;
import java.util.Map;
import java.util.Properties;

import org.apache.poi.ss.usermodel.Row;
import org.apache.poi.ss.usermodel.Sheet;
import org.apache.poi.ss.usermodel.Workbook;
import org.apache.poi.ss.usermodel.WorkbookFactory;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.chrome.ChromeOptions;
import org.openqa.selenium.edge.EdgeDriver;
import org.openqa.selenium.firefox.FirefoxDriver;
import org.openqa.selenium.interactions.Actions;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.Select;
import org.openqa.selenium.support.ui.WebDriverWait;

import ObjectRepository.HomePage;
import ObjectRepository.LoginPage;
import ObjectRepository.ProductPage;
import genericUtility.ExcelUtility;
import genericUtility.JavaUtility;
import genericUtility.PropertiesFileUtility;
import genericUtility.WebDriverUtility;

public class Product {
	public static void main(String[] args) throws Throwable  {
		//object created for generic utility
				PropertiesFileUtility putil= new PropertiesFileUtility();
				ExcelUtility eutil= new ExcelUtility();
				JavaUtility jutil= new JavaUtility();
				WebDriverUtility wutil= new WebDriverUtility();
				//reading data from properties file
				String BROWSER=putil.toReadDataFromPropertiesFile("Browser");
				String URL=putil.toReadDataFromPropertiesFile("Url");
				String USERNAME=putil.toReadDataFromPropertiesFile("Username");
				String PASSWORD=putil.toReadDataFromPropertiesFile("Password");
		
		//actual script
		WebDriver driver = null;//Globally webdriver declared
		
		if(BROWSER.equals("Chrome"))
		{
		
		
		ChromeOptions settings = new ChromeOptions(); 
		Map<String, Object> prefs = new HashMap<String, Object>(); 
		prefs.put("profile.password_manager_leak_detection", false); 
		settings.setExperimentalOption("prefs", prefs); 
		 driver=new ChromeDriver(settings);
		}
		
		else if(BROWSER.equals("Edge")) 
		{
			driver=new EdgeDriver();
		}
		
		else if(BROWSER.equals("Firefox")) 
		{
			driver=new FirefoxDriver();
		}
		
		driver.manage().window().maximize();
		wutil.waitForPageLoad(driver);
		driver.get(URL);
	
		//login
		LoginPage lp = new LoginPage(driver);
		
		lp.getUserTF().sendKeys(USERNAME);
		lp.getPwdTF().sendKeys(PASSWORD);
		lp.getSinInBtn().click();
		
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
//        //validation
//       WebElement toastmsg = pp.gettoastingMsg();
//          wutil.waitForVisibilityofWebElement(toastmsg, driver);
//        String msg = toastmsg.getText();
//         
//        if(msg.contains("Mob4567")) {
//     	  System.out.println("Product Created"); 
//        }
//        
//        else {
//     	   System.out.println("Product not Created");  
//        }
       

       pp.getcloseMsg().click();
        
        
       //logout
       
       WebElement icon = hp.getUserIcon();
       wutil.mouseHoverOnWebElement(driver, icon);
       hp.getLogoutBtn().click();
      
       driver.quit();
       
	}
}

