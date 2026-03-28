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
import org.openqa.selenium.support.ui.Select;

public class ProductPractice {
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
				FileInputStream fis4 = new FileInputStream("./src/test/resources/TestScriptData.xlsx");
				Workbook wb = WorkbookFactory.create(fis4);
				
		        Sheet sh = wb.getSheet("mobile");
		        Row r = sh.getRow(1);
		        String proname= r.getCell(1).getStringCellValue();
		        
		//create product
		driver.findElement(By.linkText("Products")).click();
        driver.findElement(By.xpath("//span[text()='Add Product']")).click();
        driver.findElement(By.name("productName")).sendKeys("proname");
       
        //dropdown1
      WebElement cat = driver.findElement(By.name("productCategory"));
        Select ref = new Select(cat);
        ref.selectByValue("Electronics");
        
        WebElement qun = driver.findElement(By.name("quantity"));
        qun.clear();
        qun.sendKeys("12");
        WebElement price = driver.findElement(By.name("price"));
        price.clear();
        price.sendKeys("23");
        
        //DropDown2
        WebElement ven = driver.findElement(By.name("vendorId"));
        Select ref1 = new Select(ven);
        ref1.selectByVisibleText("Vendor_50018 - (Electronics)");
        
        driver.findElement(By.xpath("//button[text()='Add']")).click();
        Thread.sleep(2000);
//        //validation
//        WebElement toastmsg = driver.findElement(By.xpath("//div[@role=\"alert\"]"));
//         WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));
//         wait.until(ExpectedConditions.visibilityOf(toastmsg));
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
       Actions act = new Actions(driver);
       act.moveToElement(icon).perform();
       driver.findElement(By.xpath("//div[@class=\"dropdown-item logout\"]")).click();
      
       driver.quit();
       
	}
}
