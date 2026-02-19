package smokeTest;

import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import org.testng.Assert;
import org.testng.annotations.Test;


import com.aventstack.extentreports.Status;

import daily_bake.baseclass.Baseclass;
import daily_bake.generic.webdriverutility.UtilityClassObject;
import object_Repo.HomePage;
import object_Repo.StocksPage;

public class StocksTest extends Baseclass {


	@Test
	public void StocksPageLoadTest() throws Exception {

		// object for pages
		HomePage hp = new HomePage(driver);

		hp.getStocksMenu().click();
		UtilityClassObject.getTest().log(Status.PASS, "Hence Stocks page loaded sucessfully");
	}


	@Test
	public void addNewStocksTest() throws Exception {

		// object for pages
		HomePage hp = new HomePage(driver);
		StocksPage stp= new StocksPage(driver);
		

		hp.getStocksMenu().click();
		Assert.assertTrue(stp.getAddnewBtn().isEnabled());
		System.out.println("+++++Add stock is verified++++");
		UtilityClassObject.getTest().log(Status.PASS, "Hence add new stocks button functionality works sucessfully");
		
	}

	@Test
	public void addNewStocksCountTest() throws Exception {

		// object for pages
		HomePage hp = new HomePage(driver);
		StocksPage stp= new StocksPage(driver);
		String Verify="Stock successfully saved.";

		hp.getStocksMenu().click();
		stp.getAddnewBtn().click();
		
		String Namecode= elib.getStringData("Stocks", 1, 0);
		String Qty=elib.getStringData("Stocks", 1, 1);
		String ExpiryDate=elib.getStringData("Stocks", 1, 2);
		
		stp.getSelectPrdtName().click();
		
		
		wlib.movetoelement(stp.getProductselectNameandcode(Namecode), driver);
		stp.getProductselectNameandcode(Namecode).click();
		
		stp.getQuantitySelect().sendKeys(Qty);
		stp.getExpirySelect().sendKeys(ExpiryDate);
		stp.getSaveNewstock().click();
		
		wlib.waitForElementPresent(driver, stp.getStockcreatedSucessfullyMsg());
		
		String actualElement=stp.getStockcreatedSucessfullyMsg().getText();
		
		System.out.println(actualElement);
		wlib.waitForElementPresentClickable(driver, stp.getCloseNewStock());
		stp.getCloseNewStock().click();
		
		Assert.assertEquals(actualElement, Verify);
		
		System.out.println("+++++++Stock added sucessfully++++++");
		
	UtilityClassObject.getTest().log(Status.PASS, "Hence creation of new stock functionality works sucessfully");
	}
	
	
	@Test
	public void creationFailswithoutValidFieldTest() throws Exception {

		// object for pages
		HomePage hp = new HomePage(driver);
		StocksPage stp= new StocksPage(driver);
		String Verify="An error occurred.";

		hp.getStocksMenu().click();
		stp.getAddnewBtn().click();
		
//		stp.getSelectPrdtName().click();
//		String Namecode= elib.getStringData("Stocks", 1, 0);
		String Qty=elib.getStringData("Stocks", 1, 1);
		String ExpiryDate=elib.getStringData("Stocks", 1, 2);
		
//		wlib.movetoelement(stp.getProductselectNameandcode(Namecode), driver);
//		stp.getProductselectNameandcode(Namecode).click();
		
		stp.getQuantitySelect().sendKeys(Qty);
		stp.getExpirySelect().sendKeys(ExpiryDate);
		stp.getSaveNewstock().click();
		
		wlib.waitForElementPresent(driver, stp.getStockerrorOccuredMsg());
		
		String actualElement=stp.getStockerrorOccuredMsg().getText();
		
		System.out.println(actualElement);
		wlib.waitForElementPresentClickable(driver, stp.getCloseNewStock());
		stp.getCloseNewStock().click();
		
		Assert.assertEquals(actualElement, Verify);
		
		System.out.println("+++++++Stock cannot be Created ++++++");
		
		UtilityClassObject.getTest().log(Status.FAIL, "Hence without valid functionality new stock creation functionality fails");
	}
	
}
