package integrationTest;
import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import org.testng.Assert;
import org.testng.annotations.Test;

import daily_bake.baseclass.Baseclass;
import object_Repo.HomePage;
import object_Repo.POSPage;
import object_Repo.StocksPage;

public class StocksIntegrationTest extends Baseclass{

	@Test
	public void verifyStockAddedinStockUpdatedinHomeAvailableQTY() throws Throwable {
		
		HomePage hp = new HomePage(driver);
		StocksPage sp= new StocksPage(driver);
		
		String namecode=elib.getStringData("Stocks", 5, 0);
		String Qty=elib.getStringData("Stocks", 5, 1);
		String Expiry=elib.getStringData("Stocks", 5, 2);
		String name= elib.getStringData("Stocks", 5, 3);
		
//		hp.getAvailableQuantitySrt()
		WebElement element=driver.findElement(By.xpath("//td[contains(text(),'"+name+"')]/following-sibling::td"));
		wlib.waitForElementPresent(driver, element);
		String text= element.getText();
		System.out.println(text);
		String beforecount=text.replace("Restock", "").trim();
		System.out.println(beforecount);
		
		//Adding new stock
		hp.getStocksMenu().click();
		wlib.waitForElementPresentClickable(driver, sp.getAddnewBtn());
		sp.getAddnewBtn().click();
		sp.getSelectPrdtName().click();
		wlib.waitForElementPresent(driver, sp.getProductselectNameandcode(namecode));
		
		wlib.movetoelement(sp.getProductselectNameandcode(namecode), driver);
		sp.getProductselectNameandcode(namecode).click();
		sp.getQuantitySelect().sendKeys(Qty);
		sp.getExpirySelect().sendKeys(Expiry);
		Thread.sleep(3000);
		WebElement savebtn= sp.getSaveNewstock();
		wlib.waitForElementPresentClickable(driver, savebtn);
		savebtn.click();
		wlib.waitForElementPresentClickable(driver, sp.getCloseNewStock());
		sp.getCloseNewStock().click();
		
		//after adding stock value
		hp.getHomeMenu().click();
		
		WebElement element1=driver.findElement(By.xpath("//td[contains(text(),'"+name+"')]/following-sibling::td"));
		wlib.waitForElementPresent(driver, element1);
		String textnew= element1.getText();
		String aftercountS=textnew.replace("Restock", "").trim();
		System.out.println(aftercountS);
		
		//convert into integer to verify value
		int sum = Integer.valueOf(beforecount) + Integer.valueOf(Qty);
		int aftercount= Integer.valueOf(aftercountS);
		System.out.println(sum);
		Assert.assertEquals(sum, aftercount);
		
		System.out.println("+++++++Sucessfully added and verified on Home Page++++++++++");
		
		
	}
	
	@Test
	public void verifyStockAddedinStockUpdatedinHomeTotalStock() throws Throwable {
		
		HomePage hp = new HomePage(driver);
		StocksPage sp= new StocksPage(driver);
		
		String namecode=elib.getStringData("Stocks", 6, 0);
		String Qty=elib.getStringData("Stocks", 6, 1);
		String Expiry=elib.getStringData("Stocks", 6, 2);
		
		
		WebElement tsElement=driver.findElement(By.xpath("//b[text()='Total Stocks']/parent::div/following-sibling::div"));
		wlib.waitForElementPresent(driver, tsElement);
		String beforeTotalStock= tsElement.getText();
		System.out.println(beforeTotalStock);
		Thread.sleep(3000);
		//Adding new stock
		hp.getStocksMenu().click();
		wlib.waitForElementPresentClickable(driver, sp.getAddnewBtn());
		sp.getAddnewBtn().click();
		sp.getSelectPrdtName().click();
		wlib.waitForElementPresent(driver, sp.getProductselectNameandcode(namecode));
		wlib.movetoelement(sp.getProductselectNameandcode(namecode), driver);
		sp.getProductselectNameandcode(namecode).click();
		sp.getQuantitySelect().sendKeys(Qty);
		sp.getExpirySelect().sendKeys(Expiry);
		
		WebElement savebtn= sp.getSaveNewstock();
		wlib.waitForElementPresentClickable(driver, savebtn);
		savebtn.click();
		wlib.waitForElementPresentClickable(driver, sp.getCloseNewStock());
		sp.getCloseNewStock().click();
		
		//after adding stock value
		hp.getHomeMenu().click();
		
		WebElement tsNEWElement=driver.findElement(By.xpath("//b[text()='Total Stocks']/parent::div/following-sibling::div"));
		wlib.waitForElementPresent(driver, tsNEWElement);
		String afterTotalStock= tsNEWElement.getText();
		System.out.println(afterTotalStock);
		Thread.sleep(3000);
		int before = Integer.valueOf(beforeTotalStock)+ Integer.valueOf(Qty);
		System.out.println(before);
		int after = Integer.valueOf(afterTotalStock);
		System.out.println(after);
		Assert.assertEquals(after, before);
		System.out.println("Sucessfully verified Total stocks");
		
	}
	
	@Test
	public void verifyStockAddedinStockUpdatedinPOSAvailableQTY() throws Throwable {
		
		HomePage hp = new HomePage(driver);
		StocksPage sp= new StocksPage(driver);
		POSPage pp = new POSPage(driver);
		
		String namecode=elib.getStringData("Stocks", 5, 0);
		String Qty=elib.getStringData("Stocks", 5, 1);
		String Expiry=elib.getStringData("Stocks", 5, 2);
		String name=elib.getStringData("Stocks", 5, 3);
		
		//before stock adding
		hp.getPOSMenu().click();
		WebElement beforePOS=driver.findElement(By.xpath("//td[contains(text(),'"+name+"')]/following-sibling::td[2]"));
		String beforeavailqty=beforePOS.getText();
		System.out.println(beforeavailqty);
		
		//add new Stock
		hp.getStocksMenu().click();
		wlib.waitForElementPresentClickable(driver, sp.getAddnewBtn());
		sp.getAddnewBtn().click();
		sp.getSelectPrdtName().click();
		wlib.waitForElementPresent(driver, sp.getProductselectNameandcode(namecode));
		wlib.movetoelement(sp.getProductselectNameandcode(namecode), driver);
		sp.getProductselectNameandcode(namecode).click();
		sp.getQuantitySelect().sendKeys(Qty);
		sp.getExpirySelect().sendKeys(Expiry);
		
		WebElement savebtn= sp.getSaveNewstock();
		wlib.waitForElementPresentClickable(driver, savebtn);
		savebtn.click();
		wlib.waitForElementPresentClickable(driver, sp.getCloseNewStock());
		sp.getCloseNewStock().click();
		
		//afterstockadding
		hp.getPOSMenu().click();
		WebElement afterPOS=driver.findElement(By.xpath("//td[contains(text(),'"+name+"')]/following-sibling::td[2]"));
		String afteravailqty=afterPOS.getText();
		System.out.println(afteravailqty);
		
		int before= Integer.valueOf(beforeavailqty)+Integer.valueOf(Qty);
		System.out.println(before);
		int after= Integer.valueOf(afteravailqty);
		
		Assert.assertEquals(after, before);
		System.out.println("Succesfully verified in POS module Available qty");
		
		
	}
	
	@Test
	public void verifyStockAddedandEditedinStockUpdatedinPOSAvailableQTY() throws Throwable {
		
		HomePage hp = new HomePage(driver);
		StocksPage sp= new StocksPage(driver);
		POSPage pp = new POSPage(driver);
		
		String namecode=elib.getStringData("Stocks", 5, 0);
		String Qty=elib.getStringData("Stocks", 5, 1);
		String Expiry=elib.getStringData("Stocks", 5, 2);
		String name=elib.getStringData("Stocks", 5, 3);
		
		//before stock adding
		hp.getPOSMenu().click();
		WebElement beforePOS=driver.findElement(By.xpath("//td[contains(text(),'"+name+"')]/following-sibling::td[2]"));
		String beforeavailqty=beforePOS.getText();
		System.out.println(beforeavailqty);
		
		//add new Stock
		hp.getStocksMenu().click();
		wlib.waitForElementPresentClickable(driver, sp.getAddnewBtn());
		sp.getAddnewBtn().click();
		sp.getSelectPrdtName().click();
		wlib.waitForElementPresent(driver, sp.getProductselectNameandcode(namecode));
		wlib.movetoelement(sp.getProductselectNameandcode(namecode), driver);
		sp.getProductselectNameandcode(namecode).click();
		sp.getQuantitySelect().sendKeys(Qty);
		sp.getExpirySelect().sendKeys(Expiry);
		
		WebElement savebtn= sp.getSaveNewstock();
		wlib.waitForElementPresentClickable(driver, savebtn);
		savebtn.click();
		wlib.waitForElementPresentClickable(driver, sp.getCloseNewStock());
		sp.getCloseNewStock().click();
		
		//afterstockadding
		hp.getPOSMenu().click();
		WebElement afterPOS=driver.findElement(By.xpath("//td[contains(text(),'"+name+"')]/following-sibling::td[2]"));
		String afteravailqty=afterPOS.getText();
		System.out.println(afteravailqty);
		
		int before= Integer.valueOf(beforeavailqty)+Integer.valueOf(Qty);
		System.out.println(before);
		int after= Integer.valueOf(afteravailqty);
		
		Assert.assertEquals(after, before);
		System.out.println("Succesfully verified in POS module Available qty");
		
		
		//edit the added stock
		hp.getPOSMenu().click();
		sp.getFirstActionbtn(name).click();
		sp.getEditlnk().click();
		sp.getQuantitySelect().sendKeys("1");
		sp.getSaveNewstock().click();
		sp.getCloseNewStock().click();
		
	}
	
	
}
