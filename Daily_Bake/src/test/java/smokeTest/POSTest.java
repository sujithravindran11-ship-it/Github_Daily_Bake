package smokeTest;

import org.testng.Assert;
import org.testng.annotations.Test;
import daily_bake.generic.webdriverutility.UtilityClassObject;
import com.aventstack.extentreports.Status;

import daily_bake.baseclass.Baseclass;

import object_Repo.HomePage;
import object_Repo.POSPage;

public class POSTest extends Baseclass {


	@Test
	public void POSPageLoadTest() throws Exception {

		// object for pages
		HomePage hp = new HomePage(driver);

		hp.getPOSMenu().click();
		
		UtilityClassObject.getTest().log(Status.PASS, "Hence POS Page loaded sucessfully");
	}

	@Test
	public void verifySearchtxtfldPOSTest() throws Exception {

		// object for pages
		HomePage hp = new HomePage(driver);
		POSPage pop = new POSPage(driver);

		
		hp.getPOSMenu().click();
		Assert.assertTrue(pop.getSearchPOSTxtFld().isEnabled());
		
		UtilityClassObject.getTest().log(Status.PASS, "Hence Search text field functionality works sucessfully");
		
	}

	
	@Test
	public void verifySelectedProductaddedPOSTest() throws Exception {
		
		// object for pages
		HomePage hp = new HomePage(driver);
		POSPage pop = new POSPage(driver);
		
		String prdtname= elib.getStringData("POS", 1, 0);

		
		hp.getPOSMenu().click();
		pop.getClickProductName(prdtname).click();
		Assert.assertTrue(pop.getQtyTxtField().isEnabled());
	
		UtilityClassObject.getTest().log(Status.PASS, "Hence Selected product added sucessfully");
	}

	@Test
	public void verifyReceiptGeneratedPOSTest() throws Exception {
		
		// object for pages
		HomePage hp = new HomePage(driver);
		POSPage pop = new POSPage(driver);
	
		String prdtname= elib.getStringData("POS", 1, 0);
		String tenderAmt=elib.getStringData("POS", 1, 1);
		
		
		hp.getPOSMenu().click();
		pop.getClickProductName(prdtname).click();
		pop.getSaveTranPOSBtn().click();
		wlib.waitForElementPresent(driver, pop.getTenderAmtPOSTxtFld());
		pop.getTenderAmtPOSTxtFld().clear();
		pop.getTenderAmtPOSTxtFld().sendKeys(tenderAmt);
		wlib.waitForElementPresent(driver,pop.getSavePaymentPosBtnElement());
//		Thread.sleep(1000);
		pop.getSavePaymentPosBtnElement().click();
//		Thread.sleep(2000);
		
		wlib.waitForElementPresent(driver, pop.getVerifReceipt());
		Assert.assertTrue(pop.getVerifReceipt().isDisplayed());
		wlib.waitForElementPresent(driver,pop.getCloseTransPOSBtn());
		Assert.assertTrue(pop.getCloseTransPOSBtn().isEnabled());
		pop.getCloseTransPOSBtn().click();
		
	System.out.println("+++++++Receipt Generated++++++");
	
	UtilityClassObject.getTest().log(Status.PASS, "Hence Receipt generation functionality works sucessfully");
	}
	
	
}
