package genericUtility;

import java.time.Duration;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.interactions.Actions;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.Select;
import org.openqa.selenium.support.ui.WebDriverWait;

public class WebDriverUtility {
//webdriver methods
	//synchronization
	public void waitForPageLoad(WebDriver driver)
	{
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
	}
	
	public void waitForVisibilityofWebElement(WebElement element,WebDriver driver)
	{
	WebDriverWait wait= new WebDriverWait(driver,Duration.ofSeconds(10));
	wait.until(ExpectedConditions.visibilityOf(element));
	}
	
	
	//switchTo() frame
	public void switchToFrame(WebDriver driver,int index)
	{
		driver.switchTo().frame(index);
	}
	
	public void switchToFrame(WebDriver driver,String idorname)
	{
		driver.switchTo().frame(idorname);
	}
	
	public void switchToFrame(WebDriver driver,WebElement element)
	{
		driver.switchTo().frame(element);
	}
	
	//switchTo() alert
	public void switchToAlertandAccept(WebDriver driver)
	{
		driver.switchTo().alert().accept();
	}
	
	public void switchToAlertandDismiss(WebDriver driver)
	{
		driver.switchTo().alert().dismiss();
	}
	
	public String switchToAlertandText(WebDriver driver)
	{
		String text1 = driver.switchTo().alert().getText();
		return text1;
	}
	
	public void switchToAlertandSendKeys(WebDriver driver,String text)
	{
	driver.switchTo().alert().sendKeys(text);	
	}
	
	//select class
	public void select(WebElement element,int index)
	{
	Select sel = new Select(element);	
	sel.selectByIndex(index);
	}
	
	public void select(WebElement element,String value)
	{
	Select sel = new Select(element);	
	sel.selectByValue(value);
	}
	
	public void select(String text,WebElement element)//alter bz showing error
	{
		Select sel = new Select(element);	
		sel.selectByVisibleText(text);
	}
	
	
	//actions class
	public void mouseHoverOnWebElement(WebDriver driver,WebElement element)
	{
		Actions act = new Actions(driver);
		act.moveToElement(element).perform();
	}
	
	public void doubleClick(WebDriver driver,WebElement element)
	{
		Actions act = new Actions(driver);
		act.doubleClick(element).perform();
	}
}
