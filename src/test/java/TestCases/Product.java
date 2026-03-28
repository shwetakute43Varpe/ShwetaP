package TestCases;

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
		driver.findElement(By.id("username")).sendKeys(USERNAME);
		driver.findElement(By.id("inputPassword")).sendKeys(PASSWORD);
		driver.findElement(By.xpath("//button[text()=\"Sign In\"]")).click();
		
		//read data from excel
		String proname = eutil.toReadDataFromExcel("mobile", 3, 1);
      
       
		//create product
		driver.findElement(By.linkText("Products")).click();
        driver.findElement(By.xpath("//span[text()='Add Product']")).click();
        driver.findElement(By.name("productName")).sendKeys(proname);
       
        //dropdown1
      WebElement cat = driver.findElement(By.name("productCategory"));
      
        wutil.select(cat, "Electronics");

        
        WebElement qun = driver.findElement(By.name("quantity"));
        qun.clear();
        qun.sendKeys("12");
        WebElement price = driver.findElement(By.name("price"));
        price.clear();
        price.sendKeys("23");
        
        //DropDown2
        WebElement ven = driver.findElement(By.name("vendorId"));
        wutil.select("Vendor_50018 - (Electronics)", ven);
       
        
        driver.findElement(By.xpath("//button[text()='Add']")).click();
        Thread.sleep(2000);
//        //validation
//        WebElement toastmsg = driver.findElement(By.xpath("//div[@role=\"alert\"]"));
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
       

        driver.findElement(By.xpath("//button[@aria-label=\"close\"]")).click();
        
        
       //logout
       
       WebElement icon = driver.findElement(By.xpath("//div[@class=\"user-icon\"]"));
       wutil.mouseHoverOnWebElement(driver, icon);
       driver.findElement(By.xpath("//div[@class=\"dropdown-item logout\"]")).click();
      
       driver.quit();
       
	}
}

