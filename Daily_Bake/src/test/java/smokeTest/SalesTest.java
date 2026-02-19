package smokeTest;

import java.util.Set;

import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import org.testng.Assert;
import org.testng.annotations.Test;

import daily_bake.baseclass.Baseclass;
import object_Repo.HomePage;
import object_Repo.SalesPage;
import daily_bake.generic.webdriverutility.UtilityClassObject;
import com.aventstack.extentreports.Status;

public class SalesTest extends Baseclass{
	
	@Test
	public void salesPageLoadTest() throws Exception {

		// object for pages
		HomePage hp = new HomePage(driver);

		hp.getSalesMenu().click();
		UtilityClassObject.getTest().log(Status.PASS, "Hence Sales page was loaded sucessfully");
	}

	
	@Test
	public void verifyDateFromEnabledTest() throws Exception {

		// object for pages
		HomePage hp = new HomePage(driver);
		SalesPage sp= new SalesPage(driver);
		
		hp.getSalesMenu().click();
		Assert.assertTrue(sp.getDateFromSalesTxtFld().isEnabled());
		System.out.println("+++++++Date From enabled+++++++++++");
		
		UtilityClassObject.getTest().log(Status.PASS, "Hence Datefrom Textfield functionality works sucessfully");
		
	}
	

	@Test
	public void verifyDateToEnabledTest() throws Exception {

		// object for pages
		HomePage hp = new HomePage(driver);
		SalesPage sp= new SalesPage(driver);
		
		hp.getSalesMenu().click();
		Assert.assertTrue(sp.getDateToSalesTxtFld().isEnabled());
		System.out.println("+++++++Date To enabled+++++++++++");
		
		UtilityClassObject.getTest().log(Status.PASS, "Hence Dateto textfield functionality works sucessfully");
	}
	
	@Test
	public void verifyFilterbtnEnabledTest() throws Exception {

		// object for pages
		HomePage hp = new HomePage(driver);
		SalesPage sp= new SalesPage(driver);
		
		String dateTo=elib.getStringData("Sales", 1, 0);
		String dateFrom=elib.getStringData("Sales", 1, 1);
		
		hp.getSalesMenu().click();
		sp.getDateFromSalesTxtFld().clear();
		sp.getDateFromSalesTxtFld().sendKeys(dateFrom);
		sp.getDateToSalesTxtFld().clear();
		sp.getDateToSalesTxtFld().sendKeys(dateTo);
		Assert.assertTrue(sp.getFilterSalesBtn().isEnabled());

		System.out.println("+++++Filterbutton is enabled+++++");
		
		UtilityClassObject.getTest().log(Status.PASS, "Hence Filter button functionality works sucessfully");
	}


	@Test
	public void verifyPrintbtnEnabledTest() throws Exception {

		// object for pages
		HomePage hp = new HomePage(driver);
		SalesPage sp= new SalesPage(driver);
		
		String dateTo=elib.getStringData("Sales", 1, 0);
		String dateFrom=elib.getStringData("Sales", 1, 1);
		
		hp.getSalesMenu().click();
		sp.getDateFromSalesTxtFld().clear();
		sp.getDateFromSalesTxtFld().sendKeys(dateFrom);
		sp.getDateToSalesTxtFld().clear();
		sp.getDateToSalesTxtFld().sendKeys(dateTo);
		sp.getFilterSalesBtn().click();
		Assert.assertTrue(sp.getPrintSalesBtn().isEnabled());
//		String mainid = driver.getWindowHandle();
//		System.out.println(mainid);
//		sp.getPrintSalesBtn().click();
//		Set<String> ids= driver.getWindowHandles();
//		System.out.println(ids);
//		ids.remove(mainid);
//		for(String childid:ids)
//		{
//			System.out.println(childid);
//			driver.switchTo().window(childid);
//			
//		}
//		
//		boolean cancelbtn = sp.getCancelprintBtnElement().isDisplayed();
//		System.out.println(cancelbtn);
//		sp.getCancelprintBtnElement().click();
//		ids.remove(mainid);
		
		System.out.println("+++++++++Print button enabled++++++++");
		
		UtilityClassObject.getTest().log(Status.PASS, "Hence Print button functionality works sucessfully");
	
	}
	
	@Test
	public void verifyReceiptnoTest() throws Exception {

		// object for pages
		HomePage hp = new HomePage(driver);
		SalesPage sp= new SalesPage(driver);
		
		String dateTo=elib.getStringData("Sales", 1, 0);
		String dateFrom=elib.getStringData("Sales", 1, 1);
		String receiptno = elib.getStringData("Sales", 1, 2);
		
		hp.getSalesMenu().click();
		sp.getDateFromSalesTxtFld().clear();
		sp.getDateFromSalesTxtFld().sendKeys(dateFrom);
		sp.getDateToSalesTxtFld().clear();
		sp.getDateToSalesTxtFld().sendKeys(dateTo);
		sp.getFilterSalesBtn().click();
		
		wlib.jsClickIntercept(sp.getReceiptlink(receiptno), driver);
		wlib.waitForElementPresent(driver, sp.getReceiptPopup());
		String verifypopup= sp.getReceiptPopup().getText();
		System.out.println(verifypopup);
		Assert.assertEquals(verifypopup, "Receipt");
		wlib.waitForElementPresent(driver, sp.getCloseReceiptPopupElement());
		sp.getCloseReceiptPopupElement().click();
		System.out.println("++++++++++Verified receipt popup +++++++");
		
		UtilityClassObject.getTest().log(Status.PASS, "Hence Receipt functionality works sucessfully");
	}
	
	
	@Test
	public void verifyDeleteReceiptTest() throws Exception {

		// object for pages
		HomePage hp = new HomePage(driver);
		SalesPage sp= new SalesPage(driver);
		
		String dateTo=elib.getStringData("Sales", 1, 0);
		String dateFrom=elib.getStringData("Sales", 1, 1);
		String deletereceiptno = elib.getStringData("Sales", 1, 3);
		
		hp.getSalesMenu().click();
		sp.getDateFromSalesTxtFld().clear();
		sp.getDateFromSalesTxtFld().sendKeys(dateFrom);
		sp.getDateToSalesTxtFld().clear();
		sp.getDateToSalesTxtFld().sendKeys(dateTo);
		sp.getFilterSalesBtn().click();
		wlib.jsClickIntercept(sp.getReceiptlink(deletereceiptno), driver);
		wlib.waitForElementPresent(driver, sp.getReceiptPopup());
		sp.getDeleteReceiptBtn().click();
		wlib.waitForElementPresent(driver, sp.getContinueDeleteBtn());
		sp.getContinueDeleteBtn().click();
		String verifymsg = sp.getDeletedSucessfullyMsg().getText();
		System.out.println(verifymsg);
		boolean verify = verifymsg.contains("Transaction successfully deleted.");
		Assert.assertTrue(verify);
		
		System.out.println("+++++++++deleted Sucessfully+++++");
		
		UtilityClassObject.getTest().log(Status.PASS, "Hence action buttonDelete receipt functionality works sucessfully");
}

	
	@Test
	public void verifyPrintReceiptTest() throws Exception {

		// object for pages
		HomePage hp = new HomePage(driver);
		SalesPage sp= new SalesPage(driver);
		
		String dateTo=elib.getStringData("Sales", 1, 0);
		String dateFrom=elib.getStringData("Sales", 1, 1);
		String receiptno = elib.getStringData("Sales", 1, 2);
		
		hp.getSalesMenu().click();
		sp.getDateFromSalesTxtFld().clear();
		sp.getDateFromSalesTxtFld().sendKeys(dateFrom);
		sp.getDateToSalesTxtFld().clear();
		sp.getDateToSalesTxtFld().sendKeys(dateTo);
		sp.getFilterSalesBtn().click();
		
		wlib.waitForElementPresentClickable(driver, sp.getReceiptlink(receiptno));
		wlib.movetoelement(sp.getReceiptlink(receiptno), driver);
		Thread.sleep(2000);
//		sp.getReceiptlink(receiptno).click();
		wlib.jsClickIntercept(sp.getReceiptlink(receiptno), driver);
		
		wlib.waitForElementPresent(driver, sp.getReceiptPopup());
		Assert.assertTrue(sp.getPrintReceiptBtnElement().isEnabled());
		sp.getCloseReceiptPopupElement().click();
		System.out.println("++++++++Receipt printbutton is clickable++++++");
		
		UtilityClassObject.getTest().log(Status.PASS, "Hence Print receipt button functionality works sucessfully");
		
	}
}
