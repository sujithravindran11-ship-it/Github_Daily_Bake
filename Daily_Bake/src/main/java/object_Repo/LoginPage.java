package object_Repo;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

import daily_bake.generic.webdriverutility.WebdriverUtility;

public class LoginPage extends WebdriverUtility{
	
	WebDriver driver;
	
	public LoginPage(WebDriver driver) {
		this.driver = driver;
		PageFactory.initElements(driver,this);
	}
	
	@FindBy(id = "username")
	private WebElement usernametxtfield;
	
	@FindBy(id = "password")
	private WebElement passwordtxtfield;
	
	@FindBy(xpath  = "//button[text()='Login']")
	private WebElement loginbtn;

	
	public WebElement getUsernametxtfield() {
		return usernametxtfield;
	}

	public WebElement getPasswordtxtfield() {
		return passwordtxtfield;
	}

	public WebElement getLoginbtn() {
		return loginbtn;
	}
	
	public void loginApp(String url, String username, String password) {
		driver.get(url);
		driver.manage().window().maximize();
		waitForPageLoad(driver);
		usernametxtfield.sendKeys(username);
		passwordtxtfield.sendKeys(password);
		loginbtn.click();
	}
	
}
