package TestNG;

import org.testng.Reporter;
import org.testng.annotations.Test;

public class Demo {

	@Test
	public void amazon()
	{
		Reporter.log("Amazon",true);
	}
	
	@Test
	public void ajio()
	{
		Reporter.log("Ajio",true);
	}
	
	@Test
	public void flip()
	{
		Reporter.log("Flip",true);
	}
}
