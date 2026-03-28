package HelperAttributes;

import org.testng.Reporter;
import org.testng.annotations.Test;

public class Enabled {
	@Test(priority = -1)
	public void amazon()
	{
		Reporter.log("Amazon",true);
	}
	
	@Test(enabled = false)
	public void ajio()
	{
		Reporter.log("Ajio",true);
	}
	
	@Test(priority = -2)
	public void flip()
	{
		Reporter.log("Flip",true);
	}
}
