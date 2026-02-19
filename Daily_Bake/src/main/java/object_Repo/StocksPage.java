package object_Repo;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

public class StocksPage {
	
	WebDriver driver;
	
	public StocksPage(WebDriver driver) {
		this.driver = driver;
		PageFactory.initElements(driver,this);
	}
	
	@FindBy(id = "create_new")
	private WebElement addnewStocksBtn;
	
	@FindBy(xpath = "//div[@id='DataTables_Table_0_filter']/descendant::input")
	private WebElement searchStocksTxtFld;
	
	@FindBy(id =  "btnGroupDrop1")
	private WebElement actionStocksDD;

	@FindBy(name =  "DataTables_Table_0_length")
	private WebElement showEntriesStocksDD;
	
	@FindBy(id = "DataTables_Table_0_previous")
	private WebElement previousStocksBtn;
	
	@FindBy(id = "DataTables_Table_0_next")
	private WebElement nextStocksBtn;

	@FindBy(id = "select2-product_id-container")
	private WebElement selectPrdtName;
	
	
	public WebElement getSelectPrdtName() {
		return selectPrdtName;
	}

	@FindBy (xpath = "//li[text()='laddu-5656']")
	private WebElement productselectNameandcode;
	
	
	
	public WebElement getProductselectNameandcode(String Namecode) {
		WebElement productselectNameandcode =driver.findElement(By.xpath("//li[text()='"+Namecode+"']"));
		return productselectNameandcode;
	}
	
	@FindBy(id = "quantity")
	private WebElement quantitySelect;
	
	@FindBy(id="expiry_date")
	private WebElement expirySelect;
	

	public WebElement getQuantitySelect() {
		return quantitySelect;
	}

	public WebElement getExpirySelect() {
		return expirySelect;
	}

	@FindBy(id = "submit")
	private WebElement saveNewstock;
	
	@FindBy(xpath = "//button[@id='submit']/following-sibling::button")
	private WebElement closeNewStock;
	
	@FindBy(xpath = "//div[contains(@class,'alert-success')]")
	private WebElement stockcreatedSucessfullyMsg;
	
	@FindBy(xpath = "//div[contains(@class,'alert-danger')]")
	private WebElement stockerrorOccured;
	
	
	public WebElement getStockerrorOccuredMsg() {
		return stockerrorOccured;
	}

	public WebElement getStockcreatedSucessfullyMsg() {
		return stockcreatedSucessfullyMsg;
	}

	public WebElement getSaveNewstock() {
		return saveNewstock;
	}

	public WebElement getCloseNewStock() {
		return closeNewStock;
	}

	public WebElement getAddnewBtn() {
		return addnewStocksBtn;
	}

	public WebElement getSearchTxtFld() {
		return searchStocksTxtFld;
	}

	public WebElement getActionDD() {
		return actionStocksDD;
	}

	public WebElement getShowEntriesDD() {
		return showEntriesStocksDD;
	}

	public WebElement getPreviousBtn() {
		return previousStocksBtn;
	}

	public WebElement getNextBtn() {
		return nextStocksBtn;
	}
	
	@FindBy(xpath = "//button[@id='btnGroupDrop1'][1]")
	private WebElement firstActionbtn;

	public WebElement getFirstActionbtn(String name) {
		WebElement firstActionbtn =driver.findElement(By.xpath("//div[text()='"+name+"']/parent::td/following-sibling::td/descendant::button"));
		return firstActionbtn;
	}
	
	@FindBy(linkText = "Edit")
	private WebElement editlnk;

	public WebElement getEditlnk() {
		return editlnk;
	}
	
	
}
