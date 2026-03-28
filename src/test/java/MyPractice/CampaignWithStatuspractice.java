package MyPractice;

import java.io.FileInputStream;
import java.io.IOException;
import java.text.SimpleDateFormat;
import java.time.Duration;
import java.util.Calendar;
import java.util.Date;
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

public class CampaignWithStatuspractice {
	public static void main(String[] args) throws IOException, InterruptedException  {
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
		FileInputStream fis4 = new FileInputStream("./src/test/resources/TestScriptDatash.xlsx");
		Workbook wb = WorkbookFactory.create(fis4);
		
        Sheet sh = wb.getSheet("Campai");
        Row r = sh.getRow(1);
        String campname3 = r.getCell(2).getStringCellValue();
        String target3 = r.getCell(3).getStringCellValue();
       String status = r.getCell(4).getStringCellValue();
        
        //System.out.println(campname);
        //System.out.println(target);
		
		
		//future date
		Date date = new Date();
		SimpleDateFormat sim = new SimpleDateFormat("dd-MM-yyyy");
		sim.format(date);
		Calendar cal= sim.getCalendar();
		cal.add(Calendar.DAY_OF_MONTH, 30);
		String datereq = sim.format(cal.getTime());
		
		
		//create campaign
		driver.findElement(By.xpath("//span[text()=\"Create Campaign\"]")).click();
		driver.findElement(By.name("campaignName")).sendKeys(campname3);
		WebElement size = driver.findElement(By.name("targetSize"));
		size.clear();
		size.sendKeys(target3);
		driver.findElement(By.name("expectedCloseDate")).sendKeys(datereq);
		Thread.sleep(2000);
		driver.findElement(By.name("campaignStatus")).sendKeys(status);
		
        driver.findElement(By.xpath("//button[text()=\"Create Campaign\"]")).click();
	
        //validation
       WebElement toastmsg = driver.findElement(By.xpath("//div[@role=\"alert\"]"));
        WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));
        wait.until(ExpectedConditions.visibilityOf(toastmsg));
       String msg = toastmsg.getText();
        
       if(msg.contains(campname3)) {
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
