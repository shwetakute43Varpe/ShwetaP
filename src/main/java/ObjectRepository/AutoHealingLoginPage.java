package ObjectRepository;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindAll;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

public class AutoHealingLoginPage {
	 WebDriver driver;//to access driver outside also
		public AutoHealingLoginPage(WebDriver driver)//its a parameterized constructor 
		{
		this.driver=driver	;//this keyword to initialize non static global variable
		PageFactory.initElements(driver, this);//this=initialize this page i.e LoginPage,pagefactory= to initialize WE
		}
		
		@FindAll({@FindBy(id="username"),@FindBy(name = "username")})//auto healing done
		private WebElement userTF;//WE store in form of variable
		
		@FindBy(id="inputPassword")
		private WebElement pwdTF;
		
		@FindBy(xpath = "//button[text()='Sign In']")
		private WebElement sinInBtn;

		//for accessing web element use getter method
		public WebElement getUserTF() {
			return userTF;
		}

		

		public WebElement getPwdTF() {
			return pwdTF;
		}

		

		public WebElement getSinInBtn() {
			return sinInBtn;
		}

		//Business utility program
		public void login(String url,String username,String pwd)//method
		{
			driver.manage().window().maximize();
			driver.get(url);//reading from properties file
			userTF.sendKeys(username);
			pwdTF.sendKeys(pwd);
		}

}
