package HelperAttributes;

import org.testng.annotations.Test;

public class DataProvider {
//step2
	@Test(dataProvider ="logindetails" )
	public void login(String username,String pwd)//username and password mention as arguments
	{
		System.out.println(username+"==="+pwd);
	}
	
	//how to provide data
	//step1
	@org.testng.annotations.DataProvider//instead of @DataProvider
	public Object[][] logindetails()
	{
		Object[][] objarr = new Object[3][2];//1) create object
		//2)how to give data
		objarr[0][0]="Dhoni";
		objarr[0][1]="Dhoni7";
		objarr[1][0]="Virat";
		objarr[1][1]="Virat18";
		objarr[2][0]="Rohit";
		objarr[2][1]="Rohit45";
		
		return objarr;
	}
}
