package BaseTest;

import java.util.HashMap;
import java.util.Map;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.chrome.ChromeOptions;
import org.openqa.selenium.edge.EdgeDriver;
import org.openqa.selenium.firefox.FirefoxDriver;
import org.testng.Reporter;
import org.testng.annotations.AfterClass;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.AfterSuite;
import org.testng.annotations.BeforeClass;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.BeforeSuite;
import org.testng.annotations.Parameters;

import com.beust.jcommander.Parameter;

import ObjectRepository.HomePage;
import ObjectRepository.LoginPage;
import genericUtility.PropertiesFileUtility;
import genericUtility.WebDriverUtility;

public class BaseClass {
	public WebDriver driver = null;//Globally webdriver declared//made public so can access outside in other class also
	public static WebDriver sdriver = null;//used for listeners purpose
	
	public PropertiesFileUtility putil= new PropertiesFileUtility();
	public WebDriverUtility wutil= new WebDriverUtility();
	
	@BeforeSuite(groups = {"smoke","regression"})
	public void beforeSuite()
	{
	Reporter.log("DB open", true );
	}
	
	
	//@Parameters("BROWSER")//parameter add for crossbrowser parallel execution topic
	@BeforeClass(groups = {"smoke","regression"})
	
	public void beforeClass() throws Throwable//(String BROWSER) argument added for only crossbrowser parallel execution topic it store value of browser i.e. Chrome or Firefox
	{
		//String BROWSER=putil.toReadDataFromPropertiesFile("Browser");//commented for crossbrowser parallel execution topic and also for Maven parameter 
		String BROWSER = System.getProperty("Browser");//done for Maven Parameter reading data from cmd line
		
		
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
		sdriver = driver;//sdriver should follow driver for listeners
		
		Reporter.log("launch browser", true );
	}
	
	@BeforeMethod(groups = {"smoke","regression"})
	public void beforeMethod() throws Throwable
	{
		String URL=putil.toReadDataFromPropertiesFile("Url");
		String USERNAME=putil.toReadDataFromPropertiesFile("Username");
		String PASSWORD=putil.toReadDataFromPropertiesFile("Password");
		
		driver.manage().window().maximize();
		wutil.waitForPageLoad(driver);
		driver.get(URL);
	
		//login
		LoginPage lp = new LoginPage(driver);
		lp.getUserTF().sendKeys(USERNAME);
		lp.getPwdTF().sendKeys(PASSWORD);
		lp.getSinInBtn().click();
		
		Reporter.log("login", true );
	}
	
	@AfterMethod(groups = {"smoke","regression"})
	public void afterMethod()
	{
		 //logout
		HomePage hp = new HomePage(driver);
	      WebElement icon = hp.getUserIcon();
	       wutil.mouseHoverOnWebElement(driver, icon);
	       hp.getLogoutBtn().click();
	       
	       Reporter.log("logout", true );
	}
	
	@AfterClass(groups = {"smoke","regression"})
	public void afterClass()
	{
		driver.quit();
		 Reporter.log("closed browser", true );
	}
	
	@AfterSuite(groups = {"smoke","regression"})
	public void afterSuite()
	{
		Reporter.log("DB close", true );	
	}
	
	
}
