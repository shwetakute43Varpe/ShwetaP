package TestNG;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.Assert;
import org.testng.annotations.Test;
import org.testng.asserts.SoftAssert;

public class Assertion1 {

	//soft assertion
	@Test
	  public void validate()
	  {
		 String expTitle = "Faceboo";
		 
		 WebDriver driver = new ChromeDriver();
		 driver.get("https://www.facebook.com/");
		 String actTitle = driver.getTitle();
		 
		 SoftAssert soft = new SoftAssert();
		 soft.assertEquals(actTitle, expTitle);
		 
		 System.out.println("Hi");
		 
		 soft.assertAll();
		 
	  }
}
