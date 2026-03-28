package TestCaseforBusinessutility;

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
import org.openqa.selenium.support.ui.WebDriverWait;

import ObjectRepository.AutoHealingLoginPage;
import ObjectRepository.CampaignPage;
import ObjectRepository.HomePage;
import ObjectRepository.LoginPage;
import genericUtility.ExcelUtility;
import genericUtility.JavaUtility;
import genericUtility.PropertiesFileUtility;
import genericUtility.WebDriverUtility;

public class CampaignCreation {

	private static final boolean String = false;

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
		AutoHealingLoginPage ap = new AutoHealingLoginPage(driver);
			ap.login(URL, USERNAME, PASSWORD);	
		
		
//		lp.getUserTF().sendKeys(USERNAME);
//		lp.getPwdTF().sendKeys(PASSWORD);
//		lp.getSinInBtn().click();
		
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
       
       //logout
       
      WebElement icon = hp.getUserIcon();
       wutil.mouseHoverOnWebElement(driver, icon);
       hp.getLogoutBtn().click();
       
       driver.quit();
       
	}
	}


