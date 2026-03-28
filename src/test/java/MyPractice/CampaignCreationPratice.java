package MyPractice;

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

public class CampaignCreationPratice {
	public static void main(String[] args) throws IOException  {
		FileInputStream fis = new FileInputStream("./src/test/resources/CommonData.properties");
		Properties prop = new Properties();
		prop.load(fis);
		String BROWSER = prop.getProperty("Browser");
		String URL = prop.getProperty("Url");
		String USERNAME = prop.getProperty("Username");
		String PASSWORD = prop.getProperty("Password");
		
//		System.out.println(BROWSER);
//		System.out.println(URL);
//		System.out.println(USERNAME);
//		System.out.println(PASSWORD);
		
		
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
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
		driver.get(URL);
	
		//login
		driver.findElement(By.id("username")).sendKeys(USERNAME);
		driver.findElement(By.id("inputPassword")).sendKeys(PASSWORD);
		driver.findElement(By.xpath("//button[text()=\"Sign In\"]")).click();
		
		//read data from excel
		FileInputStream fis1 = new FileInputStream("./src/test/resources/TestScriptData.xlsx");
		Workbook wb = WorkbookFactory.create(fis1);
		
        Sheet sh = wb.getSheet("Campaign");
        Row r = sh.getRow(1);
        String campname = r.getCell(2).getStringCellValue();
        String target = r.getCell(3).getStringCellValue();
        
        //System.out.println(campname);
        //System.out.println(target);
		
		//create campaign
		driver.findElement(By.xpath("//span[text()=\"Create Campaign\"]")).click();
		driver.findElement(By.name("campaignName")).sendKeys(campname);
		WebElement size = driver.findElement(By.name("targetSize"));
		size.clear();
		size.sendKeys(target);
		
		driver.findElement(By.name("targetAudience")).sendKeys("men");
		driver.findElement(By.xpath("//textarea[@name=\"description\"]")).sendKeys("Hand and craft with best quality.");
        driver.findElement(By.xpath("//button[text()=\"Create Campaign\"]")).click();
	
        //validation
       WebElement toastmsg = driver.findElement(By.xpath("//div[@role=\"alert\"]"));
        WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));
        wait.until(ExpectedConditions.visibilityOf(toastmsg));
       String msg = toastmsg.getText();
        
       if(msg.contains(campname)) {
    	  System.out.println("Campaign Created"); 
       }
       
       else {
    	   System.out.println("Campaign not Created");  
       }
        
       driver.findElement(By.xpath("//button[@aria-label=\"close\"]")).click();
       
       //logout
       
      WebElement icon = driver.findElement(By.xpath("//div[@class=\"user-icon\"]"));
       Actions act = new Actions(driver);
       act.moveToElement(icon).perform();
       driver.findElement(By.xpath("//div[@class=\"dropdown-item logout\"]")).click();
       
       driver.quit();
       
	}
}
