package TestNG;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.Assert;
import org.testng.annotations.Test;

public class Assertion {

	//hard asset
 @Test
  public void validate()
  {
	 String expTitle = "Faceboo";
	 
	 WebDriver driver = new ChromeDriver();
	 driver.get("https://www.facebook.com/");
	 String actTitle = driver.getTitle();
	 Assert.assertEquals(actTitle, expTitle);
	 System.out.println("Hi");//if failed will not print "hi"
  }
}
