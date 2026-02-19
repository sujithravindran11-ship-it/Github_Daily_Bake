package daily_bake.baseclass;

import java.io.IOException;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.edge.EdgeDriver;
import org.openqa.selenium.firefox.FirefoxDriver;
import org.testng.annotations.AfterClass;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.AfterSuite;
import org.testng.annotations.BeforeClass;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.BeforeSuite;

import daily_bake.generic.excelutility.ExcelUtility;
import daily_bake.generic.fileutility.FileUtility;
import daily_bake.generic.javautility.JavaUtility;
import daily_bake.generic.webdriverutility.UtilityClassObject;
import daily_bake.generic.webdriverutility.WebdriverUtility;
import object_Repo.HomePage;
import object_Repo.LoginPage;


public class Baseclass {

	// create object
	public FileUtility flib = new FileUtility();
	public JavaUtility jlib = new JavaUtility();
	public WebdriverUtility wlib = new WebdriverUtility();
	public ExcelUtility elib = new ExcelUtility();

	public WebDriver driver ;
	public static WebDriver sdriver;

	@BeforeSuite
	public void configBS() {
		System.out.println("==connect db , Report config");

	}

	@BeforeClass
	public void configBC() throws Throwable {
		System.out.println("==launch browser==");
		String browser = flib.getDataFromPropertiesFile("browser");

		if (browser.equals("chrome")) {

			driver = new ChromeDriver();
			driver.manage().window().maximize();

		} else if (browser.equals("edge")) {

			driver = new EdgeDriver();
			driver.manage().window().maximize();

		} else {
			driver = new FirefoxDriver();
			driver.manage().window().maximize();

		}

		sdriver = driver;
		UtilityClassObject.setDriver(driver);
	}

	@BeforeMethod
	public void configBM() throws Throwable {
		System.out.println("===Login===");

		String url = flib.getDataFromPropertiesFile("url");
		String username = flib.getDataFromPropertiesFile("username");
		String password = flib.getDataFromPropertiesFile("password");

		LoginPage lp = new LoginPage(driver);
		lp.loginApp(url, username, password);
		
		

	}

	@AfterMethod
	public void configAM() throws IOException {
		HomePage hp = new HomePage(driver);
		hp.logoutFromApp();
	}

	@AfterClass
	public void configureAC() {
		driver.quit();
	}

	@AfterSuite
	public void configureAS() {
		System.out.println("DB close, report backup");
	}

}