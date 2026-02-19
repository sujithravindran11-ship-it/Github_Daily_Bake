package object_Repo;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.FindBys;
import org.openqa.selenium.support.PageFactory;

public class HomePage {

	WebDriver driver;

	public HomePage(WebDriver driver) {
		this.driver = driver;
		PageFactory.initElements(driver, this);
	}
	
//	@FindBy(linkText = "Home")
//	private WebElement Homelnk;
//
//	public WebElement getHomelnk() {
//		return Homelnk;
//	}

	@FindBy(xpath = "//input[@type='search']")
	private WebElement searchTxtFld;

	@FindBy(name = "inventory_length")
	private WebElement entriesDD;

	@FindBy(xpath = "//th[text()='Category']")
	private WebElement categorySrt;

	@FindBy(xpath = "//th[text()='Product Code']")
	private WebElement productCodeSrt;

	@FindBy(xpath = "//th[text()='Product Name']")
	private WebElement productNameSrt;

	@FindBy(xpath = "//th[text()='Available Quantity']")
	private WebElement availableQuantitySrt;

	@FindBy(linkText = "Restock")
	private WebElement restockLink;

	@FindBy(xpath = "//a[text()='Next']")
	private WebElement nextHomeBtn;

	@FindBy(xpath = "//a[text()='Previous']")
	private WebElement previousHomeBtn;

	@FindBy(xpath ="//button[contains(text(),'Hello Administrator')]")
	private WebElement HelloAdministratorDD;

	@FindBy(xpath = "//h3[text()='Welcome to Bakery Shop Management System']")
	private WebElement WelcomeMessage;

	@FindBy(xpath = "//div[@class='row gx-3 row-cols-4']")
	private WebElement SummaryCards;
	
	@FindBy(xpath = "navbarNav")
	private WebElement NavigationMenu;
	
	@FindBy(linkText = "Home")
	private WebElement HomeMenu;
	
	@FindBy(linkText = "Products")
	private WebElement ProductsMenu;
	
	@FindBy(linkText = "Stocks")
	private WebElement StocksMenu;
	
	@FindBy(linkText = "POS")
	private WebElement POSMenu;
	
	@FindBy(linkText = "Sales")
	private WebElement SalesMenu;
	
	@FindBy(linkText = "Users")
	private WebElement UsersMenu;
	
	@FindBy(linkText = "Maintenance")
	private WebElement MaintenanceMenu;
	
	@FindBy(id = "inventory_wrapper")
	private WebElement AvailableStockTable;
	
	@FindBy(xpath = "//div[@class='fs-6 text-end fw-bold']")
	private WebElement TotalCount;
	
	@FindBy(linkText = "Logout")
	private WebElement logout;

	public WebElement getSearchTxtFld() {
		return searchTxtFld;
	}

	@FindBy(xpath = "//b[text()=\"Today's Sales\"]/parent::div/following-sibling::div")
	private WebElement todaysSales;
	
	@FindBy(xpath = "//b[text()='Total Stocks']/parent::div/following-sibling::div")
	private WebElement totalStocks;
	
	
	public WebElement getTotalStocks() {
		return totalStocks;
	}


	@FindBy(xpath = "//td[text()='Nankatai']/following-sibling::td")
	private WebElement availableQtyColumn;
	
	
	
	public WebElement getAvailableQtyColumn(String prdtname) {
		WebElement availableQtyColumn= driver.findElement(By.xpath("//td[text()='"+prdtname+"']/following-sibling::td"));
		return availableQtyColumn;
	}


	public WebElement getTodaysSales() {
		return todaysSales;
	}


	public WebElement getEntriesDD() {
		return entriesDD;
	}


	public WebElement getCategorySrt() {
		return categorySrt;
	}


	public WebElement getProductCodeSrt() {
		return productCodeSrt;
	}


	public WebElement getProductNameSrt() {
		return productNameSrt;
	}


	public WebElement getAvailableQuantitySrt() {
		return availableQuantitySrt;
	}


	public WebElement getRestockLink() {
		return restockLink;
	}


	public WebElement getNextHomeBtn() {
		return nextHomeBtn;
	}


	public WebElement getPreviousHomeBtn() {
		return previousHomeBtn;
	}


	public WebElement getHelloAdministratorDD() {
		return HelloAdministratorDD;
	}


	public WebElement getWelcomeMessage() {
		return WelcomeMessage;
	}


	public WebElement getSummaryCards() {
		return SummaryCards;
	}


	public WebElement getNavigationMenu() {
		return NavigationMenu;
	}


	public WebElement getHomeMenu() {
		return HomeMenu;
	}


	public WebElement getProductsMenu() {
		return ProductsMenu;
	}


	public WebElement getStocksMenu() {
		return StocksMenu;
	}


	public WebElement getPOSMenu() {
		return POSMenu;
	}


	public WebElement getSalesMenu() {
		return SalesMenu;
	}


	public WebElement getUsersMenu() {
		return UsersMenu;
	}


	public WebElement getMaintenanceMenu() {
		return MaintenanceMenu;
	}


	public WebElement getAvailableStockTable() {
		return AvailableStockTable;
	}


	public WebElement getLogout() {
		return logout;
	}


	public WebElement getTotalCount() {
		return TotalCount;
	}

	@FindBy(xpath = "//td[text()='Nankatai']/parent::tr")
	private WebElement verifyredorwhite;
	

	public WebElement getVerifyredorwhite(String prdtname) {
		WebElement verifyredorwhite =driver.findElement(By.xpath("//td[text()='"+prdtname+"']/parent::tr"));
		return verifyredorwhite;
	}


	public void logoutFromApp() {

		HelloAdministratorDD.click();
		logout.click();
	}		
}
