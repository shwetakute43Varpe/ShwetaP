package ObjectRepository;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

public class CampaignPage {
	 WebDriver driver;//to access driver outside also
		public CampaignPage(WebDriver driver)//its a parameterized constructor 
		{
		this.driver=driver	;//this keyword to initialize non static global variable
		PageFactory.initElements(driver, this);//this=initialize this page i.e LoginPage,pagefactory= to initialize WE
		}
	
	
	@FindBy(name = "campaignName")
	private WebElement campnameTF;
	
	@FindBy(name = "campaignStatus")
	private WebElement statusTF;
	
	@FindBy(name = "targetSize")
	private WebElement targetTF;
	
	@FindBy(name = "expectedCloseDate")
	private WebElement dateTF;
	
	@FindBy(xpath = "//button[text()='Create Campaign']")
	private WebElement createCampSubmitBtn;
	
	@FindBy(xpath = "//div[@role='alert']")
	private WebElement toastmsg;
	
	@FindBy(xpath = "//button[@aria-label='close']")
	private WebElement closemsg;
	
	
	
	
	
	

	public WebElement getCampnameTF() {
		return campnameTF;
	}

	public WebElement getStatusTF() {
		return statusTF;
	}

	public WebElement getTargetTF() {
		return targetTF;
	}

	public WebElement getDateTF() {
		return dateTF;
	}

	public WebElement getCreateCampSubmitBtn() {
		return createCampSubmitBtn;
	}

	public WebElement getToastmsg() {
		return toastmsg;
	}

	public WebElement getClosemsg() {
		return closemsg;
	}
	
	
	
}
