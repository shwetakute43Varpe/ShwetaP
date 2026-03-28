import java.io.File;
import java.io.IOException;
import java.time.Duration;
import java.util.Date;

import org.openqa.selenium.OutputType;
import org.openqa.selenium.TakesScreenshot;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.io.FileHandler;

public class ScreenshotofWebPage {
	public static void main(String[] args) throws IOException {
		WebDriver driver = new ChromeDriver();
		driver.manage().window().maximize();
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
		driver.get("https://www.facebook.com/");
		
		//updating screenshot in one file only
//	TakesScreenshot ts = (TakesScreenshot) driver;//type 1st driver then arrow on red line//down casting done
//	File temp = ts.getScreenshotAs(OutputType.FILE);//take file from java
//	File perm =  new File("./Screenshots/fb.png");//object created for permanent location
//	FileHandler.copy(temp, perm);//Temperery coping in permanent
		
		//updating screenshot at different time in different file
		
		Date d = new Date();//date from java util
		String newdate = d.toString().replace(" ", "_").replace(":", "_");//converting date into string
		
		TakesScreenshot ts = (TakesScreenshot) driver;
		File temp = ts.getScreenshotAs(OutputType.FILE);
		File perm =  new File("./Screenshots/fb_"+newdate+".png");
		FileHandler.copy(temp, perm);
	}
}
