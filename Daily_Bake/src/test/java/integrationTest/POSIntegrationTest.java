package integrationTest;

import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import org.testng.Assert;
import org.testng.annotations.Test;

import daily_bake.baseclass.Baseclass;
import object_Repo.HomePage;
import object_Repo.POSPage;
import object_Repo.SalesPage;
import object_Repo.StocksPage;

public class POSIntegrationTest extends Baseclass {

	@Test
	public void verifySoldProductReceiptisGeneratedInSales() throws Throwable {

		// object for pages
		HomePage hp = new HomePage(driver);
		POSPage pop = new POSPage(driver);
		SalesPage sp = new SalesPage(driver);

		String prdtname = elib.getStringData("POS", 1, 0);
		String tenderAmt = elib.getStringData("POS", 1, 1);

		// Go to POS Page
		hp.getPOSMenu().click();
		// Sell a Product
		pop.getClickProductName(prdtname).click();
		pop.getSaveTranPOSBtn().click();
		wlib.waitForElementPresent(driver, pop.getTenderAmtPOSTxtFld());
		pop.getTenderAmtPOSTxtFld().clear();
		pop.getTenderAmtPOSTxtFld().sendKeys(tenderAmt);
		wlib.waitForElementPresent(driver, pop.getSavePaymentPosBtnElement());
//		Thread.sleep(1000);
		pop.getSavePaymentPosBtnElement().click();
//		Thread.sleep(2000);
		wlib.waitForElementPresent(driver, pop.getVerifReceipt());
//		Assert.assertTrue(pop.getVerifReceipt().isDisplayed());
		WebElement receiptnoElement = pop.getReceiptNo();
		wlib.waitForElementPresent(driver, receiptnoElement);
		// get Receiptno
		String receiptnoPOS = receiptnoElement.getText();
		System.out.println(receiptnoPOS);

		wlib.waitForElementPresent(driver, pop.getCloseTransPOSBtn());
//		Assert.assertTrue(pop.getCloseTransPOSBtn().isEnabled());
		pop.getCloseTransPOSBtn().click();

		// Navigate to Sales Page
		hp.getSalesMenu().click();
		// Search with Receiptno
		WebElement receiptnoSales = sp.getReceiptlink(receiptnoPOS);
		wlib.waitForElementPresent(driver, receiptnoSales);
		wlib.movetoelement(receiptnoSales, driver);
		// Verify Receiptno
		Assert.assertTrue(receiptnoSales.isDisplayed());
		System.out.println("+++++++Receipt Generated verified with Sales Page++++++");

	}

	@Test
	public void verifySoldProductTotalAmtWithSalesReceipt() throws Throwable {

		// object for pages
		HomePage hp = new HomePage(driver);
		POSPage pop = new POSPage(driver);
		SalesPage sp = new SalesPage(driver);

		String prdtname = elib.getStringData("POS", 1, 0);
		String tenderAmt = elib.getStringData("POS", 1, 1);

		// Go to POS Page
		hp.getPOSMenu().click();
		// Sell a Product
		pop.getClickProductName(prdtname).click();
		// Get Total amount
		wlib.waitForElementPresent(driver, pop.getTotalPOS());
		String totalAmtPOS = pop.getTotalPOS().getText();
		System.out.println(totalAmtPOS);
		pop.getSaveTranPOSBtn().click();
		wlib.waitForElementPresent(driver, pop.getTenderAmtPOSTxtFld());
		pop.getTenderAmtPOSTxtFld().clear();
		pop.getTenderAmtPOSTxtFld().sendKeys(tenderAmt);
		wlib.waitForElementPresent(driver, pop.getSavePaymentPosBtnElement());
//		Thread.sleep(1000);
		pop.getSavePaymentPosBtnElement().click();
//		Thread.sleep(2000);
		wlib.waitForElementPresent(driver, pop.getVerifReceipt());
//		Assert.assertTrue(pop.getVerifReceipt().isDisplayed());
		WebElement receiptnoElement = pop.getReceiptNo();
		wlib.waitForElementPresent(driver, receiptnoElement);
		// get Receiptno
		String receiptnoPOS = receiptnoElement.getText();
		System.out.println(receiptnoPOS);

		wlib.waitForElementPresent(driver, pop.getCloseTransPOSBtn());
//		Assert.assertTrue(pop.getCloseTransPOSBtn().isEnabled());
		pop.getCloseTransPOSBtn().click();

		// Navigate to Sales Page
		hp.getSalesMenu().click();
		// Search with Receiptno
		WebElement receiptnoSales = sp.getReceiptlink(receiptnoPOS);
		wlib.waitForElementPresent(driver, receiptnoSales);
//		wlib.movetoelement(receiptnoSales, driver);
//		wlib.waitForElementPresentClickable(driver, receiptnoSales);
//		receiptnoSales.click();
		wlib.jsClickIntercept(receiptnoSales, driver);
		// get total amnt of sales
		wlib.waitForElementPresent(driver, sp.getTotalSalesamt());
		String totalAmtSales = sp.getTotalSalesamt().getText();
		System.out.println(totalAmtSales);
		wlib.waitForElementPresentClickable(driver, sp.getCloseReceiptPopupElement());
		sp.getCloseReceiptPopupElement().click();
		Assert.assertEquals(totalAmtSales, totalAmtPOS);

		System.out.println("+++++++++Total amount sucessfully verified in Sales Page ++++++++");

	}

	@Test
	public void verifySoldProductTaxWithSalesReceipt() throws Throwable {

		// object for pages
		HomePage hp = new HomePage(driver);
		POSPage pop = new POSPage(driver);
		SalesPage sp = new SalesPage(driver);

		String prdtname = elib.getStringData("POS", 1, 0);
		String tenderAmt = elib.getStringData("POS", 1, 1);

		// Go to POS Page
		hp.getPOSMenu().click();
		// Sell a Product
		pop.getClickProductName(prdtname).click();
		// Get Total amount
		wlib.waitForElementPresent(driver, pop.getTaxPOSAmnt());
		String totaltaxPOS = pop.getTaxPOSAmnt().getText();
		System.out.println(totaltaxPOS);
		pop.getSaveTranPOSBtn().click();
		wlib.waitForElementPresent(driver, pop.getTenderAmtPOSTxtFld());
		pop.getTenderAmtPOSTxtFld().clear();
		pop.getTenderAmtPOSTxtFld().sendKeys(tenderAmt);
		wlib.waitForElementPresent(driver, pop.getSavePaymentPosBtnElement());
//		Thread.sleep(1000);
		pop.getSavePaymentPosBtnElement().click();
//		Thread.sleep(2000);
		wlib.waitForElementPresent(driver, pop.getVerifReceipt());
//		Assert.assertTrue(pop.getVerifReceipt().isDisplayed());
		WebElement receiptnoElement = pop.getReceiptNo();
		wlib.waitForElementPresent(driver, receiptnoElement);
		// get Receiptno
		String receiptnoPOS = receiptnoElement.getText();
		System.out.println(receiptnoPOS);

		wlib.waitForElementPresent(driver, pop.getCloseTransPOSBtn());
//		Assert.assertTrue(pop.getCloseTransPOSBtn().isEnabled());
		pop.getCloseTransPOSBtn().click();

		// Navigate to Sales Page
		hp.getSalesMenu().click();
		// Search with Receiptno
		WebElement receiptnoSales = sp.getReceiptlink(receiptnoPOS);
		wlib.waitForElementPresent(driver, receiptnoSales);
//		wlib.movetoelement(receiptnoSales, driver);
//		wlib.waitForElementPresentClickable(driver, receiptnoSales);
//		receiptnoSales.click();
		wlib.jsClickIntercept(receiptnoSales, driver);
		// get total amnt of sales
		wlib.waitForElementPresent(driver, sp.getTaxSalesAmnt());
		String totalTaxSales = sp.getTaxSalesAmnt().getText();
		System.out.println(totalTaxSales);
		wlib.waitForElementPresentClickable(driver, sp.getCloseReceiptPopupElement());
		sp.getCloseReceiptPopupElement().click();
		Assert.assertEquals(totalTaxSales, totaltaxPOS);

		System.out.println("+++++++++Tax verified sucessfully in Sales Page ++++++++");

	}

	@Test
	public void verifySoldProductTotalAmtWithSalesTotalAmtColumn() throws Throwable {

		// object for pages
		HomePage hp = new HomePage(driver);
		POSPage pop = new POSPage(driver);
		SalesPage sp = new SalesPage(driver);

		String prdtname = elib.getStringData("POS", 1, 0);
		String tenderAmt = elib.getStringData("POS", 1, 1);

		// Go to POS Page
		hp.getPOSMenu().click();
		// Sell a Product
		pop.getClickProductName(prdtname).click();
		// Get Total amount
		wlib.waitForElementPresent(driver, pop.getTotalPOS());
		String totalAmtPOS = pop.getTotalPOS().getText();
		System.out.println(totalAmtPOS);
		pop.getSaveTranPOSBtn().click();
		wlib.waitForElementPresent(driver, pop.getTenderAmtPOSTxtFld());
		pop.getTenderAmtPOSTxtFld().clear();
		pop.getTenderAmtPOSTxtFld().sendKeys(tenderAmt);
		wlib.waitForElementPresent(driver, pop.getSavePaymentPosBtnElement());
//		Thread.sleep(1000);
		pop.getSavePaymentPosBtnElement().click();
//		Thread.sleep(2000);
		wlib.waitForElementPresent(driver, pop.getVerifReceipt());
//		Assert.assertTrue(pop.getVerifReceipt().isDisplayed());
		WebElement receiptnoElement = pop.getReceiptNo();
		wlib.waitForElementPresent(driver, receiptnoElement);
		// get Receiptno
		String receiptnoPOS = receiptnoElement.getText();
		System.out.println(receiptnoPOS);

		wlib.waitForElementPresent(driver, pop.getCloseTransPOSBtn());
//		Assert.assertTrue(pop.getCloseTransPOSBtn().isEnabled());
		pop.getCloseTransPOSBtn().click();

		// Navigate to Sales Page
		hp.getSalesMenu().click();
		// Search with Receiptno
		WebElement receiptnoSales = sp.getReceiptlink(receiptnoPOS);
		wlib.waitForElementPresent(driver, receiptnoSales);
		wlib.movetoelement(receiptnoSales, driver);
//		wlib.waitForElementPresentClickable(driver, receiptnoSales);
		WebElement receiptTotalAmt = sp.getTotalAmountColumnSales(receiptnoPOS);
//		wlib.waitForElementPresent(driver, receiptTotalAmt);
//		wlib.movetoelement(receiptTotalAmt, driver);
//		wlib.jsClickIntercept(receiptTotalAmt, driver);
//		String value= wlib.getTextUsingJS(driver,receiptTotalAmt);
		String value = receiptTotalAmt.getText();
		System.out.println(value);
		Assert.assertEquals(totalAmtPOS, value);
		System.out.println("+++++++++Total amount sucessfully verified in Sales Page ++++++++");

	}

	@Test
	public void verifySoldProductisUpdatedinTodaysSalesHomePage() throws Throwable {

		// object for pages
		HomePage hp = new HomePage(driver);
		POSPage pop = new POSPage(driver);
		SalesPage sp = new SalesPage(driver);

		// data
		String prdtname = elib.getStringData("POS", 1, 0);
		String tenderAmt = elib.getStringData("POS", 1, 1);
		String beforeSales = hp.getTodaysSales().getText();

		// Go to POS Page
		hp.getPOSMenu().click();

		// Sell a Product
		pop.getClickProductName(prdtname).click();

		// Get Total amount
		wlib.waitForElementPresent(driver, pop.getTotalPOS());
		String totalAmtPOS = pop.getTotalPOS().getText();
		System.out.println(totalAmtPOS);
		pop.getSaveTranPOSBtn().click();
		wlib.waitForElementPresent(driver, pop.getTenderAmtPOSTxtFld());
		pop.getTenderAmtPOSTxtFld().clear();
		pop.getTenderAmtPOSTxtFld().sendKeys(tenderAmt);
		wlib.waitForElementPresent(driver, pop.getSavePaymentPosBtnElement());
//		Thread.sleep(1000);
		pop.getSavePaymentPosBtnElement().click();

		// click on close button
		wlib.waitForElementPresent(driver, pop.getCloseTransPOSBtn());
		pop.getCloseTransPOSBtn().click();

		// go to home Page and verify
		hp.getHomeMenu().click();
		String afterSales = hp.getTodaysSales().getText();
		int before = Integer.valueOf(beforeSales) + Integer.valueOf(totalAmtPOS);
		int after = Integer.valueOf(afterSales);
		System.out.println(before);
		System.out.println(after);
		Assert.assertEquals(after, before);

		System.out.println("++++++++++++++Todays Sales successfully verified+++++++++++++++");

	}

	@Test
	public void verifySoldProductisUpdatedinTotalStocksinHomePage() throws Throwable {

		// object for pages
		HomePage hp = new HomePage(driver);
		POSPage pop = new POSPage(driver);
//		SalesPage sp= new SalesPage(driver);

		// data
		String prdtname = elib.getStringData("POS", 1, 0);
		String tenderAmt = elib.getStringData("POS", 1, 1);
		String beforeStocks = hp.getTotalStocks().getText();

		// Go to POS Page
		hp.getPOSMenu().click();

		// Sell a Product
		pop.getClickProductName(prdtname).click();

		// Get Total amount
		wlib.waitForElementPresent(driver, pop.getTotalPOS());
		String Qty = pop.getQtyTxtField().getText();
		System.out.println(Qty);
//		String totalAmtPOS =pop.getTotalPOS().getText();
//		System.out.println(totalAmtPOS);
		pop.getSaveTranPOSBtn().click();
		wlib.waitForElementPresent(driver, pop.getTenderAmtPOSTxtFld());
		pop.getTenderAmtPOSTxtFld().clear();
		pop.getTenderAmtPOSTxtFld().sendKeys(tenderAmt);
		wlib.waitForElementPresent(driver, pop.getSavePaymentPosBtnElement());
//		Thread.sleep(1000);
		pop.getSavePaymentPosBtnElement().click();

		// click on close button
		wlib.waitForElementPresent(driver, pop.getCloseTransPOSBtn());
		pop.getCloseTransPOSBtn().click();

		// go to home Page and verify
		hp.getHomeMenu().click();

		// get TotalStocks data
		String afterStocks = hp.getTotalStocks().getText();
		int before = Integer.valueOf(beforeStocks) - Integer.valueOf(Qty);
		int after = Integer.valueOf(afterStocks);
		Assert.assertEquals(before, after);

		System.out.println("+++++++++Sucessfully verified total Stocks count++++++++");
	}

	@Test
	public void verifySoldProductisUpdatedinAvailableQtyinHomePage() throws Throwable {

		// object for pages
		HomePage hp = new HomePage(driver);
		POSPage pop = new POSPage(driver);
//		SalesPage sp= new SalesPage(driver);

		// data
		String prdtname = elib.getStringData("POS", 1, 0);
		String tenderAmt = elib.getStringData("POS", 1, 1);
		String beforeQty = hp.getAvailableQtyColumn(prdtname).getText();
		System.out.println(beforeQty);

		// Go to POS Page
		hp.getPOSMenu().click();

		// Sell a Product
		pop.getClickProductName(prdtname).click();

		// Get Total amount
		wlib.waitForElementPresent(driver, pop.getTotalPOS());
		String Qty = pop.getQtyTxtField().getText();
		System.out.println(Qty);
//				String totalAmtPOS =pop.getTotalPOS().getText();
//				System.out.println(totalAmtPOS);
		pop.getSaveTranPOSBtn().click();
		wlib.waitForElementPresent(driver, pop.getTenderAmtPOSTxtFld());
		pop.getTenderAmtPOSTxtFld().clear();
		pop.getTenderAmtPOSTxtFld().sendKeys(tenderAmt);
		wlib.waitForElementPresent(driver, pop.getSavePaymentPosBtnElement());
//				Thread.sleep(1000);
		pop.getSavePaymentPosBtnElement().click();

		// click on close button
		wlib.waitForElementPresent(driver, pop.getCloseTransPOSBtn());
		pop.getCloseTransPOSBtn().click();

		// go to home Page and verify
		hp.getHomeMenu().click();
		
		// get TotalStocks data
				String afterqty = hp.getAvailableQtyColumn(prdtname).getText();
				int before = Integer.valueOf(beforeQty) + Integer.valueOf(Qty);
				int after = Integer.valueOf(afterqty);
				Assert.assertEquals(before, after);

				System.out.println("+++++++++Sucessfully verified total Stocks count++++++++");
	}
	
	@Test
	public void verifyProductAvailableisinWhiteinHomePage() throws Throwable {

		// object for pages
		HomePage hp = new HomePage(driver);
		POSPage pop = new POSPage(driver);
//		SalesPage sp= new SalesPage(driver);

		// data
		String prdtname = elib.getStringData("POS", 3, 1);
//		String tenderAmt = elib.getStringData("POS", 1, 1);
		
		//Go to pos page
		hp.getPOSMenu().click();
		
		//fetch value
		Thread.sleep(1000);
		String availableQtyPOS=pop.getAvailableQTYcolumn(prdtname).getText();
		System.out.println(availableQtyPOS);
		
		hp.getHomeMenu().click();
		
		String verify=hp.getVerifyredorwhite(prdtname).getDomAttribute("class");
		boolean isred=verify.contains("bg-danger");
		System.out.println(isred);
		Assert.assertFalse(isred);
		System.out.println("++++++++++Product in white verified Sucessfully++++++++++++");
	
	}
	
	@Test
	public void verifyProductAvailableisinRedinHomePage() throws Throwable {

		// object for pages
		HomePage hp = new HomePage(driver);
		POSPage pop = new POSPage(driver);
//		SalesPage sp= new SalesPage(driver);

		// data
		String prdtname = elib.getStringData("POS", 3, 1);
//		String tenderAmt = elib.getStringData("POS", 3, 2);
		
		//Go to pos page
		hp.getPOSMenu().click();
		
		//fetch value
		Thread.sleep(1000);
		String availableQtyPOS=pop.getAvailableQTYcolumn(prdtname).getText();
		System.out.println(availableQtyPOS);
		
		
		if(Integer.valueOf(availableQtyPOS)>50) {
			
		int value=Integer.valueOf(availableQtyPOS)-50;
		value=value+1;
		System.out.println(value);
		pop.getClickProductName(prdtname).click();
		pop.getQtyTxtField().clear();
		pop.getQtyTxtField().sendKeys(String.valueOf(value));
		pop.getSaveTranPOSBtn().click();
		wlib.waitForElementPresent(driver, pop.getTenderAmtPOSTxtFld());
		String tenderAmt= driver.findElement(By.id("amount")).getDomAttribute("value");
		pop.getTenderAmtPOSTxtFld().clear();
		pop.getTenderAmtPOSTxtFld().sendKeys(tenderAmt);
		wlib.waitForElementPresent(driver, pop.getSavePaymentPosBtnElement());
//				Thread.sleep(1000);
		pop.getSavePaymentPosBtnElement().click();

		// click on close button
		wlib.waitForElementPresent(driver, pop.getCloseTransPOSBtn());
		pop.getCloseTransPOSBtn().click();
		
		//go to home page
		hp.getHomeMenu().click();
		Thread.sleep(5000);
		String verify=hp.getVerifyredorwhite(prdtname).getDomAttribute("class");
		System.out.println(verify);
		boolean isred=verify.contains("bg-danger");
		System.out.println(isred);
		Assert.assertTrue(isred);
		System.out.println("++++++++++Product in red verified Sucessfully++++++++++++");
		}
	}
}
