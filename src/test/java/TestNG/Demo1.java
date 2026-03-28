package TestNG;

import org.testng.Reporter;
import org.testng.annotations.Test;

public class Demo1 {

    @Test
    public void m20()
    {
    	Reporter.log("m20",true);
    }
    
    @Test
    public void m10()
    {
    	Reporter.log("m10",true);
    }
    
    @Test
    public void m16()
    {
    	Reporter.log("m16",true);
    }
    
    @Test
    public void m30()
    {
    	Reporter.log("m30",true);
    }
    
    @Test
    public void m8()
    {
    	Reporter.log("m8",true);
    }
}
