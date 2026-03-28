package ObjectRepository;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

public class ProductPage {
	 WebDriver driver;//to access driver outside also
		public ProductPage(WebDriver driver)//its a parameterized constructor 
		{
		this.driver=driver	;//this keyword to initialize non static global variable
		PageFactory.initElements(driver, this);//this=initialize this page i.e LoginPage,pagefactory= to initialize WE
		}
 
	
	
	
	@FindBy(name = "productName")
	private WebElement prodnameTF;
	
	@FindBy(name = "productCategory")
	private WebElement prodcatgryTF;
	
	@FindBy(name = "quantity")
	private WebElement quntTF;
	
	@FindBy(name = "price")
	private WebElement priceTF;
	
	@FindBy(name = "vendorId")
	private WebElement venidTF;
	
	@FindBy(xpath = "//button[text()='Add']")
	private WebElement addBtn;
	
	@FindBy(xpath = "//div[@role='alert']")
	private WebElement toastingMsg;
	
	@FindBy(xpath = "//button[@aria-label='close']")
	private WebElement closeMsg;
	
	public WebElement getProdnameTF() {
		return prodnameTF;
	}

	public WebElement getProdcatgryTF() {
		return prodcatgryTF;
	}

	public WebElement getQuntTF() {
		return quntTF;
	}

	public WebElement getPriceTF() {
		return priceTF;
	}

	public WebElement getVenidTF() {
		return venidTF;
	}

	public WebElement getAddBtn() {
		return addBtn;
	}
	
	public WebElement gettoastingMsg() {
		return toastingMsg;
	}
	
	public WebElement getcloseMsg() {
		return closeMsg;
	}
	
}
