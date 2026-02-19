package object_Repo;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

public class POSPage {
	
	WebDriver driver;
	//String prdtName="Namkeen";
	
	public POSPage(WebDriver driver) {
		this.driver = driver;
		PageFactory.initElements(driver,this);
	}
	
	@FindBy(id = "search")
	private WebElement searchPOSTxtFld;
	
	@FindBy(id = "transaction-save-btn")
	private WebElement saveTranPOSBtn;
	
	@FindBy(id="save_trans")
	private WebElement savePaymentPosBtnElement;
	
	
	public WebElement getSavePaymentPosBtnElement() {
		return savePaymentPosBtnElement;
	}

	@FindBy(id = "remove-item")
	private WebElement removeItemPOSBtn;
	
	@FindBy(id = "tender")
	private WebElement tenderAmtPOSTxtFld;
	
	
	@FindBy(xpath ="//button[@id='print_receipt']/following-sibling::button")
	private WebElement closeTransPOSBtn;
	
	public WebElement getCloseTransPOSBtn() {
		return closeTransPOSBtn;
	}

	@FindBy(xpath = "//tr[contains(@class,'item')]/child::td[3]")
	private WebElement clickProductName;
	
	public WebElement getClickProductName(String prdtName) {
		WebElement clickProductName= driver.findElement(By.xpath("//tr[contains(@class,'item')]/child::td[text()='"+prdtName+"']"));
		return clickProductName;
	}
	
	@FindBy(name = "quantity[]")
	private WebElement qtyTxtField;
	
	public WebElement getQtyTxtField() {
		return qtyTxtField;
	}
	
	@FindBy(xpath = "//td[text()='Nankatai']/following-sibling::td[contains(@class,'qty')]")
	private WebElement availableQTYcolumn;

	public WebElement getAvailableQTYcolumn(String prdtname) {
		WebElement availableQTYcolumn= driver.findElement(By.xpath("//td[text()='"+prdtname+"']/following-sibling::td[contains(@class,'qty')]"));
		return availableQTYcolumn;
	}
	

	@FindBy(xpath = "//h5[text()='RECEIPT']")
	private WebElement verifReceipt;
	
	public WebElement getVerifReceipt() {
		return verifReceipt;
	}
	
	@FindBy(xpath = "//span[text()='Receipt No:']/following-sibling::span")
	private WebElement receiptNo;
	
	
	public WebElement getReceiptNo() {
		return receiptNo;
	}
	
	@FindBy(id="tax")
	private WebElement taxPOSAmnt;
	
	
	public WebElement getTaxPOSAmnt() {
		return taxPOSAmnt;
	}

	@FindBy(id = "total")
	private WebElement totalPOS;
	

	public WebElement getTotalPOS() {
		return totalPOS;
	}

	public WebElement getSearchPOSTxtFld() {
		return searchPOSTxtFld;
	}

	public WebElement getSaveTranPOSBtn() {
		return saveTranPOSBtn;
	}

	public WebElement getRemoveItemPOSBtn() {
		return removeItemPOSBtn;
	}

	public WebElement getTenderAmtPOSTxtFld() {
		return tenderAmtPOSTxtFld;
	}
		
	
}
