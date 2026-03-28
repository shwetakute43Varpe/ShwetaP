package ObjectRepository;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

public class HomePage {
	 WebDriver driver;//to access driver outside also
		public HomePage(WebDriver driver)//its a parameterized constructor 
		{
		this.driver=driver	;//this keyword to initialize non static global variable
		PageFactory.initElements(driver, this);//this=initialize this page i.e LoginPage,pagefactory= to initialize WE
		}
		
		@FindBy(linkText = "Campaigns")
		private WebElement campaign;//WE store in form of variable
		
		@FindBy(linkText = "Products")
		private WebElement product;
		
		@FindBy(xpath = "//span[text()='Create Campaign']")
		private WebElement createcampBtn;
		
		@FindBy(xpath = "//span[text()='Add Product']")
		private WebElement addprodBtn;
		
		@FindBy(xpath = "//div[@class='user-icon']")
		private WebElement userIcon;
		
		@FindBy(xpath = "//div[@class='dropdown-item logout']")
		private WebElement LogoutBtn;
		
		
		//for accessing web element use getter method
		public WebElement getCampaign() {
			return campaign;
		}

		

		public WebElement getProduct() {
			return product;
		}

		

		public WebElement getCreatecampBtn() {
			return createcampBtn;
		}

		public WebElement getaddprodBtn() {
			return addprodBtn;
		}

		public WebElement getUserIcon() {
			return userIcon;
		}

		
		public WebElement getLogoutBtn() {
			return LogoutBtn;
		}

			
	//you can add other webelemet also which availabe on home page	
}
