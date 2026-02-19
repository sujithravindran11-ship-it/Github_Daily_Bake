package smokeTest;
import daily_bake.generic.webdriverutility.UtilityClassObject;
import com.aventstack.extentreports.Status;
import org.openqa.selenium.By;
import org.openqa.selenium.support.ui.Select;
import org.testng.Assert;
import org.testng.annotations.Test;

import daily_bake.baseclass.Baseclass;
import object_Repo.HomePage;
import object_Repo.UsersPage;

public class UsersTest extends Baseclass {


	@Test
	public void usersPageLoadTest() throws Exception {

		// object for pages
		HomePage hp = new HomePage(driver);

		hp.getUsersMenu().click();
		UtilityClassObject.getTest().log(Status.PASS, "Hence Users page loaded sucessfully");
	}

	@Test
	public void verifyaddNewUsersTest() throws Exception {

		// object for pages
		HomePage hp = new HomePage(driver);
		UsersPage up = new UsersPage(driver);
		
		hp.getUsersMenu().click();
		
		up.getAddNewUsersBtn().click();
//		Thread.sleep(2000);
		wlib.waitForElementPresent(driver, up.getAddUserPopup());
		boolean addverify =up.getAddUserPopup().isDisplayed();
		System.out.println(addverify);
		up.getCloseUsersBtn().click();
		
		UtilityClassObject.getTest().log(Status.PASS, "Hence Add new users functionality works sucessfully");
	}
	
	
	@Test
	public void verifyFullNameTxtFldUsersTest() throws Exception {

		// object for pages
		HomePage hp = new HomePage(driver);
		UsersPage up = new UsersPage(driver);
		
//		String name= "Ravi";
		String name= elib.getStringData("Users", 1, 0);
		
		hp.getUsersMenu().click();
		
		up.getAddNewUsersBtn().click();
		up.getFullNameUsersTxtFld().sendKeys(name);
		String str = up.getFullNameUsersTxtFld().getAttribute("value");
		System.out.println(str);
		Assert.assertEquals(name,str);
		System.out.println("+++Sucessfully entered+++");
//		Thread.sleep(2000);
		if(up.getCloseUsersBtn().isDisplayed()) {
			up.getCloseUsersBtn().click();
			
		}
		
		UtilityClassObject.getTest().log(Status.PASS, "Hence Fullname text field functionality works sucessfully");
		
		
	}
	
	@Test
	public void verifyUsernameTxtFldUsersTest() throws Exception {

		// object for pages
		HomePage hp = new HomePage(driver);
		UsersPage up = new UsersPage(driver);
		
		String name= elib.getStringData("Users", 1, 0);
		hp.getUsersMenu().click();
		up.getAddNewUsersBtn().click();
		up.getUsernameUsersTxtFld().sendKeys(name);
		String str = up.getUsernameUsersTxtFld().getAttribute("value");
		System.out.println(str);
		Assert.assertEquals(name,str);
		System.out.println("+++Sucessfully entered+++");
//		Thread.sleep(2000);
		if(up.getCloseUsersBtn().isDisplayed()) {
			up.getCloseUsersBtn().click();
			
		}
		
		UtilityClassObject.getTest().log(Status.PASS, "Hence Username Textfield functionality works sucessfully");
	}
	
	@Test
	public void verifyTypeDDUsersTest() throws Exception {

		// object for pages
		HomePage hp = new HomePage(driver);
		UsersPage up = new UsersPage(driver);

		hp.getUsersMenu().click();
		up.getAddNewUsersBtn().click();
//		up.getTypeUsersDD().click();
		wlib.select(up.getTypeUsersDD(), "Administrator");
//		String value=up.getTypeUsersDD().getText();
		Select sel= new Select(up.getTypeUsersDD());
		String value= sel.getFirstSelectedOption().getText();
		
		System.out.println(value);
		boolean flag= value.equals("Administrator");
		Assert.assertTrue(flag);;
		System.out.println("+++Sucessfully entered+++");
//		Thread.sleep(2000);
		if(up.getCloseUsersBtn().isDisplayed()) {
			up.getCloseUsersBtn().click();
			
		}
		
		UtilityClassObject.getTest().log(Status.PASS, "Hence Type dropdown functionality works sucessfully");
	}
	
	@Test
	public void verifyCreateNewUsersTest() throws Exception {

		// object for pages
		HomePage hp = new HomePage(driver);
		UsersPage up = new UsersPage(driver);
		
		String name= elib.getStringData("Users", 1, 0)+ jlib.getRandomNumber();
		hp.getUsersMenu().click();
		
		up.getAddNewUsersBtn().click();
		up.getFullNameUsersTxtFld().sendKeys(name);
		up.getUsernameUsersTxtFld().sendKeys(name);
//		Thread.sleep(2000);
		up.getTypeUsersDD().click();
		wlib.select(up.getTypeUsersDD(),"Cashier");
		up.getSaveUsersBtn().click();
		
		if(up.getCloseUsersBtn().isDisplayed()) {
			up.getCloseUsersBtn().click();	
		}
		
		UtilityClassObject.getTest().log(Status.PASS, "Hence Create new user functionality works sucessfully");
	}
	
	@Test
	public void verifyActionBtnUsersTest() throws Exception {

		// object for pages
		HomePage hp = new HomePage(driver);
		UsersPage up = new UsersPage(driver);
		
		String user= elib.getStringData("Users", 1, 1);
		
		hp.getUsersMenu().click();
		up.getActionsUsersBtn(user).click();
		Assert.assertTrue(up.getVerifyactionsBtn().isDisplayed());
		System.out.println("+++++++Sucessfully clicked+++++++++");
		UtilityClassObject.getTest().log(Status.PASS, "Hence Action button functionality works sucessfully");
	}
	
	
	@Test
	public void verifyEditBtnUsersTest() throws Exception {

		// object for pages
		HomePage hp = new HomePage(driver);
		UsersPage up = new UsersPage(driver);
		
		String user= elib.getStringData("Users", 1, 1);
		
		hp.getUsersMenu().click();
		up.getActionsUsersBtn(user).click();
		up.getEditactionlnk().click();
		wlib.waitForElementPresent(driver, up.getEditUserPopup());
		Assert.assertTrue(up.getEditUserPopup().isDisplayed());
		System.out.println("+++++++Sucessfully clicked+++++++++");
		if(up.getCloseUsersBtn().isDisplayed()) {
			up.getCloseUsersBtn().click();	
		}
		
		UtilityClassObject.getTest().log(Status.PASS, "Hence Edit button functionality works sucessfully");
	}
	
	@Test
	public void verifyDeleteUsersTest() throws Exception {

		// object for pages
		HomePage hp = new HomePage(driver);
		UsersPage up = new UsersPage(driver);
		
		String user= elib.getStringData("Users", 1, 1);
		
		hp.getUsersMenu().click();
		up.getActionsUsersBtn(user).click();
		up.getDeleteactionlnk().click();
		wlib.waitForElementPresent(driver, up.getContinueDeletebtn());
		Assert.assertTrue(up.getContinueDeletebtn().isDisplayed());
		System.out.println("+++++can be deleted++++");
		//wlib.waitForElementPresent(driver, up.getCloseDeletebtn());
		if(up.getCloseDeletebtn().isDisplayed()) {
			up.getCloseDeletebtn().click();	
		}
		
		UtilityClassObject.getTest().log(Status.PASS, "Hence Delete button functionality works sucessfully");
		
	}
	
	@Test
	public void verifySearchTxtfldUsersTest() throws Exception {

		// object for pages
		HomePage hp = new HomePage(driver);
		UsersPage up = new UsersPage(driver);
		
		String type=elib.getStringData("Users", 1, 2);
		
		hp.getUsersMenu().click();
		up.getSearchUsersTxtFld().sendKeys(type);
		
		//String ele= up.getSearchUsersTxtFld().getAttribute("value");
		String ele= up.getSearchUsersTxtFld().getDomProperty("value");
		System.out.println(ele);
		Assert.assertEquals(ele, type);
		
		UtilityClassObject.getTest().log(Status.PASS, "Hence Search textfield functionality works sucessfully");
	}
	
	
	
}
