package object_Repo;



import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

import daily_bake.generic.webdriverutility.WebdriverUtility;

public class SalesPage extends WebdriverUtility{
	
	//String receiptno ="	1770023347";
	WebDriver driver;
	
	public SalesPage(WebDriver driver) {
		this.driver = driver;
		PageFactory.initElements(driver,this);
	}
	
	
	@FindBy(id = "date_from")
	private WebElement dateFromSalesTxtFld;
	
	@FindBy(id = "date_to")
	private WebElement dateToSalesTxtFld;
	
	@FindBy(id = "filter")
	private WebElement filterSalesBtn;
	
	@FindBy(id = "print")
	private WebElement printSalesBtn;
	
	@FindBy(className = "cancel-button")
	private WebElement cancelprintBtnElement;

	public WebElement getCancelprintBtnElement() {
		return cancelprintBtnElement;
	}
	
	@FindBy(className = "view_data")
	private WebElement receiptlink;

	
	public WebElement getReceiptlink(String receiptno) {
		
		WebElement receiptlink= driver.findElement(By.xpath("//a[contains(text(),'"+receiptno+"')]"));
		return receiptlink;
	}
	
	@FindBy(xpath = "//button[@id='print_receipt']/following-sibling::button")
	private WebElement closeReceiptPopupElement;
	
	public WebElement getCloseReceiptPopupElement() {
		return closeReceiptPopupElement;
	}

	
	@FindBy(id = "delete_data")
	private WebElement deleteReceiptBtn;
	
	public WebElement getDeleteReceiptBtn() {
		return deleteReceiptBtn;
	}
	
	@FindBy(xpath = "//div[contains(@class,'dynamic_alert') and not(contains(text(),'x'))]")
	private WebElement deletedSucessfullyMsg;
	
	
	public WebElement getDeletedSucessfullyMsg() {
		return deletedSucessfullyMsg;
	}


	@FindBy(id = "confirm")
	private WebElement continueDeleteBtn;

	public WebElement getContinueDeleteBtn() {
		return continueDeleteBtn;
	}
	
	@FindBy(xpath = "//h5[text()='Receipt']")
	private WebElement receiptPopup;
	
	
	public WebElement getReceiptPopup() {
		return receiptPopup;
	}

	@FindBy(id ="print_receipt")
	private WebElement printReceiptBtnElement;
	
	
	
	public WebElement getPrintReceiptBtnElement() {
		return printReceiptBtnElement;
	}

	@FindBy (xpath = "//th[text()='Total']/following-sibling::th")
	private WebElement totalSalesamt;
	
	
	
	public WebElement getTotalSalesamt() {
		return totalSalesamt;
	}

	@FindBy(xpath = "//th[text()='Tax 12%']/following-sibling::th")
	private WebElement taxSalesAmnt;
	
	
	
	public WebElement getTaxSalesAmnt() {
		return taxSalesAmnt;
	}
	
	@FindBy(xpath = "//a[text()='1770807082']/parent::td/following-sibling::td[2]")
	private WebElement totalAmountColumnSales;
	
	

	public WebElement getTotalAmountColumnSales(String receiptnoPOS) {
		WebElement totalAmountColumnSales= driver.findElement(By.xpath("//a[text()='"+receiptnoPOS+"']/parent::td/following-sibling::td[2]"));
		return totalAmountColumnSales;
	}

	public WebElement getDateFromSalesTxtFld() {
		return dateFromSalesTxtFld;
	}

	public WebElement getDateToSalesTxtFld() {
		return dateToSalesTxtFld;
	}

	public WebElement getFilterSalesBtn() {
		return filterSalesBtn;
	}

	public WebElement getPrintSalesBtn() {
		return printSalesBtn;
	}


	

}
