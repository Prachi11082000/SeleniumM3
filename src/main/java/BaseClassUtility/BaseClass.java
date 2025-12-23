package BaseClassUtility;

import java.io.IOException;
import java.sql.SQLException;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.edge.EdgeDriver;
import org.openqa.selenium.firefox.FirefoxDriver;
import org.testng.Reporter;
import org.testng.annotations.AfterClass;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.AfterSuite;
import org.testng.annotations.AfterTest;
import org.testng.annotations.BeforeClass;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.BeforeSuite;
import org.testng.annotations.BeforeTest;

import GenericPropertiFileUtility.DataBaseUtility;
import GenericPropertiFileUtility.PropertiFileUtility;
import GenericPropertiFileUtility.WebDriverUtility;

import PomUtility.HomPomPage;
import PomUtility.LoginPomPage;

public class BaseClass {
	// public dutil =new DataBaseUtility();
	public GenericPropertiFileUtility.DataBaseUtility dutil = new DataBaseUtility();
	public WebDriverUtility wutil = new WebDriverUtility();
	public PropertiFileUtility putil = new PropertiFileUtility();
	// public ExcelFileUtility eutil=new ExcelFileUtility();
	public WebDriver driver = null;
	public static WebDriver sdriver = null;

	public HomPomPage home;

	@BeforeSuite
	public void connectToDatabse() throws SQLException {
		Reporter.log("Get connection with databse", true);
		 dutil.connectToDatabase();
	}

	@BeforeTest
	public void configParallelExcel() {
		Reporter.log("Configuration of parallel exceution", true);
	}

	@BeforeClass
	public void launchTheBrowser() throws IOException {
		String browser = putil.fetchdatafrompropertyfile("browser");
		Reporter.log("Launch the browser", true);
		if (browser.equals("chrome")) {
			driver = new ChromeDriver();
		} else if (browser.equals("edge")) {
			driver = new EdgeDriver();
		} else if (browser.equals("firefox")) {
			driver = new FirefoxDriver();
		} else {
			driver = new ChromeDriver();
		}
		sdriver = driver;
	}

	@BeforeMethod
	public void login() throws IOException {
		String url = putil.fetchdatafrompropertyfile("url");
		String username = putil.fetchdatafrompropertyfile("username");
		String password = putil.fetchdatafrompropertyfile("password");
		String timeouts = putil.fetchdatafrompropertyfile("timeouts");

		wutil.MaximizeThebrowser(driver);
		wutil.ImplicitWait(driver, timeouts);
		wutil.navigateToApplication(driver, url);
		Reporter.log("Login to the application", true);

		LoginPomPage l = new LoginPomPage(driver);

		l.login(username, password);
	}

	@AfterMethod
	public void logout() {
		HomPomPage home = new HomPomPage(driver);
		Reporter.log("Logout to the application", true);
		wutil.UsingMousehover(driver, home.getAdminstartor());
		home.getSignout();
	}

	@AfterClass
	public void qutiTheBrowser() {
		Reporter.log("Quit the application", true);
		wutil.QuitBrowser(driver);

	}

	@AfterTest
	public void closeParallelExe() {
		Reporter.log("Close Parallel Execution", true);
	}

	@AfterSuite
	public void disconnectToDatabse() throws SQLException {
		Reporter.log("Disconnect with databse", true);
		dutil.closeDatabaseConnection();
	}
}
