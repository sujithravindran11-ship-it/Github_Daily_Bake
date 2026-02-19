package object_Repo;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

import daily_bake.generic.webdriverutility.WebdriverUtility;


public class UsersPage extends WebdriverUtility{
	
	WebDriver driver;
	
//	String user="my1";
	
	public UsersPage(WebDriver driver) {
		this.driver = driver;
		PageFactory.initElements(driver,this);
	}
	
	@FindBy(id = "create_new")
	private WebElement addNewUsersBtn;
	
	@FindBy(xpath = "//h5[text()='Add New User']/parent::div/parent::div")
	private WebElement addUserPopup;
	
	public WebElement getAddUserPopup() {
		return addUserPopup;
	}

	@FindBy(xpath = "//input[@type='search']")
	private WebElement searchUsersTxtFld;
	
	@FindBy(name = "DataTables_Table_0_length")
	private WebElement showEntriesUsersDD;
	
	@FindBy(id = "btnGroupDrop1")
	private WebElement actionsUsersBtn;
	
	@FindBy(xpath = "//ul[contains(@class,'dropdown-menu') and contains(@class,' show')]")
	private WebElement verifyactionsBtn;
	
	public WebElement getVerifyactionsBtn() {
		return verifyactionsBtn;
	}

	@FindBy(linkText ="Edit")
	private WebElement editactionlnk;
	
	@FindBy(linkText ="Delete")
	private WebElement deleteactionlnk;
	
	@FindBy(xpath = "//h5[text()='Edit User Details']/ancestor::div[contains(@class,'modal-content')]")
	private WebElement editUserPopup;
	
	@FindBy(id = "confirm")
	private WebElement continueDeletebtn;
	
	
	public WebElement getContinueDeletebtn() {
		return continueDeletebtn;
	}

	@FindBy(xpath = "//button[@id='confirm']/following-sibling::button")
	private WebElement closeDeletebtn;
	
	public WebElement getCloseDeletebtn() {
		return closeDeletebtn;
	}

	public WebElement getEditUserPopup() {
		return editUserPopup;
	}

	public WebElement getEditactionlnk() {
		return editactionlnk;
	}

	public WebElement getDeleteactionlnk() {
		return deleteactionlnk;
	}

	@FindBy(id = "fullname")
	private WebElement fullNameUsersTxtFld;
	
	@FindBy(id = "username")
	private WebElement usernameUsersTxtFld;
	
	@FindBy(id = "type")
	private WebElement typeUsersDD;
	
	@FindBy(xpath = "//button[@id='submit']/following-sibling::button")
	private WebElement closeUsersBtn;
	
	@FindBy(id = "submit")
	private WebElement saveUsersBtn;

	public WebElement getAddNewUsersBtn() {
		return addNewUsersBtn;
	}

	public WebElement getSearchUsersTxtFld() {
		return searchUsersTxtFld;
	}

	public WebElement getShowEntriesUsersDD() {
		return showEntriesUsersDD;
	}

	public WebElement getActionsUsersBtn(String user) {
		WebElement actionsUsersBtn= driver.findElement(By.xpath("//td[text()='"+user+"' and contains(@class,'align-middle')]/following-sibling::th/descendant::button[@id='btnGroupDrop1']"));
		return actionsUsersBtn;
	}
	
	

	public WebElement getFullNameUsersTxtFld() {
		return fullNameUsersTxtFld;
	}

	public WebElement getUsernameUsersTxtFld() {
		return usernameUsersTxtFld;
	}
	
	public WebElement getTypeUsersDD() {
		return typeUsersDD;
	}

	public WebElement getCloseUsersBtn() {
		return closeUsersBtn;
	}

	public WebElement getSaveUsersBtn() {
		return saveUsersBtn;
	}
	
	
	
	
	
}
