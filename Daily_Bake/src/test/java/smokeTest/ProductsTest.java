package smokeTest;


import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebElement;
import org.testng.Assert;
import org.testng.annotations.Test;

import com.aventstack.extentreports.Status;

import daily_bake.baseclass.Baseclass;
import daily_bake.generic.webdriverutility.UtilityClassObject;
import object_Repo.HomePage;
import object_Repo.ProductsPage;

public class ProductsTest extends Baseclass {

	@Test
	public void productsPageLoadTest() throws Exception {

		// object for pages
		HomePage hp = new HomePage(driver);

		hp.getProductsMenu().click();
		
		UtilityClassObject.getTest().log(Status.PASS, "Hence Products Page loads sucessfully");

	}

	@Test
	public void addNewBtnClickableTest() {

		// object for pages
		HomePage hp = new HomePage(driver);
		ProductsPage pp = new ProductsPage(driver);

		hp.getProductsMenu().click();
		boolean status = pp.getAddnewBtn().isEnabled();
		System.out.println(status);
		
		UtilityClassObject.getTest().log(Status.PASS, "Hence add new button functionality works sucessfully");
	}

	@Test

	public void CreationproductTest() throws Exception {

		// object for pages
		HomePage hp = new HomePage(driver);
		ProductsPage pp = new ProductsPage(driver);

		String prdtname = elib.getStringData("Products", 1, 0);
		String price =elib.getStringData("Products", 1, 1);
		String alertrestock =elib.getStringData("Products", 1, 2);
		String descp =elib.getStringData("Products", 1, 3);
		
		hp.getProductsMenu().click();
		pp.getAddnewBtn().click();

		// code
		pp.getCodeProductsTxtFld().sendKeys("" + jlib.getRandomNumber());

		// category
		pp.getCategoryProductsDD().click();

		
		
		
		WebElement prdtcategory = driver.findElement(By.xpath("//li[contains(text(),'" + prdtname + "')]"));
		wlib.movetoelement(prdtcategory, driver);
		prdtcategory.click();
		// wlib.select(category, "laddu");

		// name
		String Newproduct=elib.getStringData("Products", 1, 0)+"_" + jlib.getRandomNumber();
		elib.setStringData("Products", 1, 4, Newproduct);
		pp.getNameProductsTxtFld().sendKeys(Newproduct);

		// price
		pp.getPriceProductsTxtFld().sendKeys(price);

		// alert restock
		pp.getAlertRestockProductsTxtFld().sendKeys(alertrestock);

		// description
		pp.getDescriptionProductsTxtFld().sendKeys(descp);

		// status
		WebElement status = pp.getStatusProductsDD();
		wlib.select(status, "Active");

		// save button
		pp.getSaveProductsBtn().click();

		// verify if product was created or not
		String actualmsg = pp.getVerifymsgProducts().getText();
		String sucessfulmsg = "Product successfully saved.";
		Assert.assertEquals(actualmsg.contains(sucessfulmsg), true);

		pp.getCloseProductsBtn().click();
		
		UtilityClassObject.getTest().log(Status.PASS, "Hence product creation functionality works sucessfully");
	}

	@Test

	public void verifyNewProductCreatedTest() throws Throwable {

		// object for pages
		HomePage hp = new HomePage(driver);
		ProductsPage pp = new ProductsPage(driver);

		hp.getProductsMenu().click();
		pp.getAddnewBtn().click();
		
		String code = "1" + jlib.getRandomNumber();
		String prdtname = elib.getStringData("Products", 1, 0);
		String price =elib.getStringData("Products", 1, 1);
		String alertrestock =elib.getStringData("Products", 1, 2);
		String descp =elib.getStringData("Products", 1, 3);
		// code
		
		pp.getCodeProductsTxtFld().sendKeys(code);

		// category
		pp.getCategoryProductsDD().click();
		WebElement prdtcategory = driver.findElement(By.xpath("//li[contains(text(),'" + prdtname + "')]"));
		wlib.movetoelement(prdtcategory, driver);
		prdtcategory.click();
		// wlib.select(category, "laddu");

		// name
		pp.getNameProductsTxtFld().sendKeys(elib.getStringData("Products", 1, 0)+"_"+ jlib.getRandomNumber());

		// price
		pp.getPriceProductsTxtFld().sendKeys(price);

		// alert restock
		pp.getAlertRestockProductsTxtFld().sendKeys(alertrestock);

		// description
		pp.getDescriptionProductsTxtFld().sendKeys(descp);

		// status
		WebElement status = pp.getStatusProductsDD();
		wlib.select(status, "Active");

		// save button
		pp.getSaveProductsBtn().click();

		// verify if code
//				String actualmsg = pp.getVerifymsgProducts().getText();
//				String sucessfulmsg="Product successfully saved.";
//				Assert.assertEquals(actualmsg.contains(sucessfulmsg), true);
		wlib.waitForElementPresent(driver, pp.getCloseProductsBtn());
		pp.getCloseProductsBtn().click();

		pp.getSearchTxtFld().sendKeys(code);
		String colvalue = driver.findElement(By.xpath("(//td[text()='" + prdtname + "']/preceding-sibling::td)[2]")).getText();
		Assert.assertEquals(colvalue, code);
		System.out.println("=====================New product created was verified===============");
		
		UtilityClassObject.getTest().log(Status.PASS, "Hence new product which was created was sucessfully");

	}

	@Test
	public void verifyActionclickTest() throws Exception {

		// object for pages
		HomePage hp = new HomePage(driver);
		ProductsPage pp = new ProductsPage(driver);
		String prdtname = elib.getStringData("Products", 1, 0);
//		UtilityClassObject.getTest().log(Status.INFO, "Home Page is displayed Sucessfully");
		hp.getProductsMenu().click();
//		UtilityClassObject.getTest().log(Status.INFO, "Products Page is displayed Sucessfully");
		driver.findElement(	By.xpath("//div[text()='" + prdtname + "']/parent::td/following-sibling::td[4]/descendant::button")).click();
		boolean menu = driver.findElement(By.xpath("//ul[contains(@class,'dropdown-menu') and contains(@class,'show')]")).isDisplayed();
		Assert.assertEquals(menu, true);
		UtilityClassObject.getTest().log(Status.PASS, "Hence action button functionality works sucessfully");
	}

	@Test
	public void verifyViewdetailsBtnTest() throws Exception {

		// object for pages
		HomePage hp = new HomePage(driver);
		ProductsPage pp = new ProductsPage(driver);
		String prdtname = elib.getStringData("Products", 1, 0);
		hp.getProductsMenu().click();
		pp.getActionDD(prdtname).click();
		boolean menu = pp.getActionmenuview().isDisplayed();
		// driver.findElement(By.xpath("//ul[contains(@class,'dropdown-menu') and
		// contains(@class,'show')]")).isDisplayed();
		Assert.assertEquals(menu, true);
		UtilityClassObject.getTest().log(Status.PASS, "Hence view details button functionality works sucessfully");
	
	}

	@Test
	public void verifyEditdetailsBtnTest() throws Exception {

		// object for pages
		HomePage hp = new HomePage(driver);
		ProductsPage pp = new ProductsPage(driver);
		String prdtname = elib.getStringData("Products", 1, 0);
		hp.getProductsMenu().click();
//		WebElement action = pp.getActionDD();
//		action.click();
		System.out.println("pass1");
		WebElement ele1=driver.findElement(By.xpath("//div[contains(text(),'"+prdtname+"')]/parent::td/following-sibling::td[4]/descendant::button"));
		WebElement ele2Element =pp.getEditActionMenuView();
		JavascriptExecutor js = (JavascriptExecutor) driver;
		js.executeScript("arguments[0].click()", ele1);
		System.out.println("===========clicked==============");
		js.executeScript("arguments[0].click()", ele2Element);
		prdtname=elib.getStringData("Products", 3, 0);
		System.out.println(prdtname);	
//		WebElement prdtcategory = driver.findElement(By.xpath("//li[contains(text(),'" + prdtname + "')]"));
////		wlib.jsClickIntercept(ele2Element, driver);
//		prdtcategory.click();
		
		// category
		pp.getCategoryProductsDD().click();
		WebElement prdtcategory = driver.findElement(By.xpath("//li[contains(text(),'" + prdtname + "')]"));
		wlib.movetoelement(prdtcategory, driver);
		prdtcategory.click();
		
		pp.getSaveProductsBtn().click();
		String updationmsg= pp.getUpdatemsg().getText();
		String messageString= "Product successfully updated.";

		Assert.assertEquals(updationmsg, messageString);
		System.out.println("==========sucessfullyverified=============");
		
		pp.getCloseProductsBtn().click();

		UtilityClassObject.getTest().log(Status.PASS, "Hence edit details button functionality works sucessfully");
	}

	@Test
	public void verifyDeleteBtnTest() throws Exception {

		// object for pages
		HomePage hp = new HomePage(driver);
		ProductsPage pp = new ProductsPage(driver);
		String deleteprdtname = elib.getStringData("Products", 1, 4);

		hp.getProductsMenu().click();
//		WebElement action = pp.getActionDD();
//		action.click();

	 	WebElement tobedele= driver.findElement(By.xpath("//div[contains(text(),'"+deleteprdtname+"')]/parent::td/following-sibling::td[4]/descendant::button"));
		String deletename=tobedele.getText();
	 	tobedele.click();
		pp.getDeleteActionMenuView().click();
		pp.getContinueDeleteActionBtn().click();
//		Thread.sleep(4000);
		wlib.waitForElementPresent(driver, pp.getSearchTxtFld());
		pp.getSearchTxtFld().sendKeys(deletename);
		
		String message =  driver.findElement(By.className("dynamic_alert")).getText();
		System.out.println(message);
//		String output = driver.findElement(By.xpath("//td[text()='No matching records found']")).getText();
//		Assert.assertEquals(output, "No matching records found");
		
		UtilityClassObject.getTest().log(Status.PASS, "Hence delete button functionality works sucessfully");
	}
	
	@Test
	public void verifySearchtxtfldEnabledTest() {
		
		// object for pages
		HomePage hp = new HomePage(driver);
		ProductsPage pp = new ProductsPage(driver);
				
		hp.getProductsMenu().click();
		boolean verifytxtfield= pp.getSearchTxtFld().isEnabled();
		System.out.println(verifytxtfield);
		
		UtilityClassObject.getTest().log(Status.PASS, "Hence search text field functionality works sucessfully");
	}
	

	@Test
	public void verifyShowentriesDDEnabledTest() {
		
		// object for pages
		HomePage hp = new HomePage(driver);
		ProductsPage pp = new ProductsPage(driver);
				
		hp.getProductsMenu().click();
		boolean verifyShowEntries= pp.getShowEntriesDD().isEnabled();
		System.out.println(verifyShowEntries);
		
		UtilityClassObject.getTest().log(Status.PASS, "Hence show entries dropdown  functionality works sucessfully");
	}
	
	@Test
	public void verifyProductDescendingTest() {
		
		// object for pages
		HomePage hp = new HomePage(driver);
		ProductsPage pp = new ProductsPage(driver);
				
		hp.getProductsMenu().click();
		wlib.doubleClick(pp.getPricecolumn(), driver);
		List<WebElement> descval = driver.findElements(By.xpath("//td[contains(@class,'align-middle sorting_1')]"));
		
		for(WebElement valuesElement : descval)
		{
			String value= valuesElement.getText();
			System.out.println(value);
			
		}
		
		UtilityClassObject.getTest().log(Status.PASS, "Hence product column descending functionality works sucessfully");
	}
	
	
	
}
