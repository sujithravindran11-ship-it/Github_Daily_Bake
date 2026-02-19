package object_Repo;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;


public class ProductsPage {
	
	WebDriver driver;
//	public String prdtname="laddu_3817";
	
	public ProductsPage(WebDriver driver) {
		this.driver = driver;
		PageFactory.initElements(driver,this);
	}
	
	@FindBy(id = "create_new")
	private WebElement addNewProductsBtn;
	
	@FindBy(xpath = "//input[@id='product_code']")
	private WebElement codeProductsTxtFld;
	
	@FindBy(id = "select2-category_id-container")
	private WebElement categoryProductsDD;
	
	@FindBy(id = "name")
	private WebElement nameProductsTxtFld;
	
	
	@FindBy(id = "price")
	private WebElement priceProductsTxtFld;
	
	@FindBy(id = "alert_restock")
	private WebElement alertRestockProductsTxtFld;
	
	@FindBy(id = "description")
	private WebElement descriptionProductsTxtFld;
	
	@FindBy(id = "status")
	private WebElement statusProductsDD;
	
	@FindBy(id = "submit")
	private WebElement saveProductsBtn;
	
	@FindBy(xpath = "//button[@id='submit']/following-sibling::button")
	private WebElement closeProductsBtn;
	
	@FindBy(xpath = "//div[@id='DataTables_Table_0_filter']/descendant::input")
	private WebElement searchProductsTxtFld;
	
	@FindBy(id =  "btnGroupDrop1")
	private WebElement actionProductsDD;

	@FindBy(name =  "DataTables_Table_0_length")
	private WebElement showEntriesProductsDD;
	
	@FindBy(id = "DataTables_Table_0_previous")
	private WebElement previousProductsBtn;
	
	@FindBy(id = "DataTables_Table_0_next")
	private WebElement nextProductsBtn;

	@FindBy(xpath = "//div[text()='Product successfully saved.']")
	private WebElement verifymsgProducts;
	
	@FindBy(xpath = "//ul[contains(@class,'dropdown-menu') and contains(@class,'show')]")
	private WebElement actionmenuview;
	
	@FindBy(linkText = "Edit")
	private WebElement editActionMenuView;
	
	@FindBy(linkText = "Delete")
	private WebElement deleteActionMenuView;
	
	@FindBy(id = "confirm")
	private WebElement continueDeleteActionBtn;
	
	@FindBy(xpath = "//form[@id='product-form']/child::div[contains(@class,'pop_msg')]")
	private WebElement updatemsg;
	
	@FindBy(xpath = "//th[text()='Price']")
	private WebElement pricecolumn;
	
	public WebElement getPricecolumn() {
		return pricecolumn;
	}

	public WebElement getUpdatemsg() {
		return updatemsg;
	}

	public WebElement getEditActionMenuView() {
		return editActionMenuView;
	}

	public WebElement getDeleteActionMenuView() {
		return deleteActionMenuView;
	}

	public WebElement getContinueDeleteActionBtn() {
		return continueDeleteActionBtn;
	}

	public WebElement getActionmenuview() {
		return actionmenuview;
	}

	public WebElement getVerifymsgProducts() {
		return verifymsgProducts;
	}

	public WebElement getAddnewBtn() {
		return addNewProductsBtn;
	}

	public WebElement getSearchTxtFld() {
		return searchProductsTxtFld;
	}

	public WebElement getActionDD(String prdtname) {
		WebElement actionProductsDD=  driver.findElement(By.xpath("//div[contains(text(),'"+prdtname+"')]/parent::td/following-sibling::td[4]/descendant::button"));
		return actionProductsDD;
	}

	public WebElement getShowEntriesDD() {
		return showEntriesProductsDD;
	}

	public WebElement getPreviousBtn() {
		return previousProductsBtn;
	}

	public WebElement getNextBtn() {
		return nextProductsBtn;
	}

	public WebElement getCodeProductsTxtFld() {
		return codeProductsTxtFld;
	}

	public WebElement getCategoryProductsDD() {
		return categoryProductsDD;
	}

	public WebElement getNameProductsTxtFld() {
		return nameProductsTxtFld;
	}

	public WebElement getPriceProductsTxtFld() {
		return priceProductsTxtFld;
	}

	public WebElement getAlertRestockProductsTxtFld() {
		return alertRestockProductsTxtFld;
	}

	public WebElement getDescriptionProductsTxtFld() {
		return descriptionProductsTxtFld;
	}

	public WebElement getStatusProductsDD() {
		return statusProductsDD;
	}

	public WebElement getSaveProductsBtn() {
		return saveProductsBtn;
	}

	public WebElement getCloseProductsBtn() {
		return closeProductsBtn;
	}
	
	
}
