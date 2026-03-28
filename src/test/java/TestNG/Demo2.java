package TestNG;

import org.testng.Reporter;
import org.testng.annotations.Test;

public class Demo2 {

	
	  @Test
	  public void add()
	  {
		  Reporter.log("add",true);
	  }
	  
	  @Test
	  public void Sub()
	  {
		  Reporter.log("Sub",true);
	  }
	  
	  @Test
	  public void mul()
	  {
		  Reporter.log("mul",true);
	  }
	  
	  @Test
	  public void Div()
	  {
		  Reporter.log("Div",true);
	  }
}
