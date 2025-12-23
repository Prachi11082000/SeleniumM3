package Contact_Module;

import java.io.IOException;

import org.apache.poi.EncryptedDocumentException;
import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import org.testng.Reporter;
import org.testng.annotations.Test;
import org.testng.asserts.SoftAssert;

import BaseClassUtility.BaseClass;
import GenericPropertiFileUtility.ExcelPropertyFile;
import GenericPropertiFileUtility.JavaUtility;
import GenericPropertiFileUtility.WebDriverUtility;
import PomUtility.ConInfoPomPage;
import PomUtility.ConPomPage;
import PomUtility.CreateConPomPage;
import PomUtility.CreateOrgPomPage;
import PomUtility.CreteOrgInfoPomPage;
import PomUtility.HomPomPage;
import PomUtility.OrgPomPage;

public class ScenariosOrgTest extends BaseClass {

	@Test(groups = "smoke", retryAnalyzer = GenericPropertiFileUtility.RetryAnalyzer.class)
	public void contactOrg() throws EncryptedDocumentException, IOException {
		// Fetch data from property file

		// get the random no
		JavaUtility jutil = new JavaUtility();
		int randomnu = jutil.fetchRandomNumber();
		// fetch data from excel utility
		ExcelPropertyFile exutil = new ExcelPropertyFile();
		String orgname = exutil.fetchDtataFromExcelFile("organization", 1, 2) + randomnu;

		WebDriverUtility wutil = new WebDriverUtility();
		HomPomPage home = new HomPomPage(driver);
		OrgPomPage org = new OrgPomPage();
		CreteOrgInfoPomPage info = new CreteOrgInfoPomPage();
		CreateOrgPomPage con = new CreateOrgPomPage();

		SoftAssert soft = new SoftAssert();
		soft.assertEquals(home.getHomeheader(), "Home");

		// identify oragnization tab and click
	     org.getOrg_header();

		// driver.findElement(By.linkText("Organizations")).click();

		// identify pluse icon and click
		org.getPlusicon();
		// driver.findElement(By.xpath("//img[@title='Create
		// Organization...']")).click();

		// enter the name and support date
		con.getOrgnameTF(orgname);
		// driver.findElement(By.name("accountname")).sendKeys(orgname);

		// identify save button and click
		con.getSaveBtn();
		// driver.findElement(By.xpath("//input[@type='button']")).click();

		// varify the name
//		WebElement varifyname = driver
//				.findElement(By.xpath("//span[contains(text(),'Organization Information')]"));
//		if (varifyname.getText().contains(orgname)) {
//			Reporter.log("test pass");
//		} else {
//			Reporter.log("test fail");
//		}
		info.getVerifyorgname();
		// identify oragnization tab and click
		org.getOrg_header();

		// identify delete and click on it
		driver.findElement(By.xpath(
				"//a[text()='" + orgname + "' and contains(@href,'Marketing&')]/../../descendant::a[text()='del']"))
				.click();

		// handle the alert popup
		//wutil.switchto_Alert(driver);

		// driver.switchTo().alert().accept();

		// closed excel
		exutil.CloseExcelFile();
		soft.assertAll();
	}

	@Test(groups = "reg", retryAnalyzer = GenericPropertiFileUtility.RetryAnalyzer.class)
	public void orgnamewithno() throws EncryptedDocumentException, IOException {
		// Fetch data from property file

		// get the random no
		JavaUtility jutil = new JavaUtility();
		int randomnu = jutil.fetchRandomNumber();
		// fetch data from excel utility
		ExcelPropertyFile exutil = new ExcelPropertyFile();
		String orgname = exutil.fetchDtataFromExcelFile("organization", 7, 2) + randomnu;
		String phone = exutil.fetchDtataFromExcelFile("organization", 7, 3) + randomnu;

		WebDriverUtility wutil = new WebDriverUtility();
		HomPomPage home = new HomPomPage(driver);
		OrgPomPage org = new OrgPomPage();
		CreteOrgInfoPomPage info = new CreteOrgInfoPomPage();
		CreateOrgPomPage con = new CreateOrgPomPage();

//		// Launch the browser
//		wutil.launchTheBroweser(browser);
//
//		// maximize the window
//		wutil.MaximizeThebrowser();
//		// driver.manage().window().maximize();
//
//		// implicit wait
//		wutil.ImplicitWait(timeouts);
//		// driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
//
//		// navigate to an appli
//		wutil.navigateToApplication(url);
//		// driver.get("http://localhost:8888/"); 

		// validate homepage using soft assert
		String acthomeheader = home.getHomeheader();
		SoftAssert soft = new SoftAssert();
		soft.assertEquals(acthomeheader, "Home");

		// identify username and pass the text

		// identify oragnization tab and click
		org.getOrg_header();
		// driver.findElement(By.linkText("Organizations")).click();

		// identify pluse icon and click
		org.getPlusicon();
		// driver.findElement(By.xpath("//img[@title='Create
		// Organization...']")).click();

		// enter the name and support date
		con.getOrgnameTF(orgname);

		// identify the phone text filed an pass the text
		con.getPhnoTF(acthomeheader);
		// driver.findElement(By.id("phone")).sendKeys(phone);

		// identify save button and click
		con.getSaveBtn();

		// varify the name
		info.getVerifyorgname();
//		WebElement varifyname = driver
//				.findElement(By.xpath("//span[contains(text(),'Organization Information')]"));
//		if (varifyname.getText().contains(orgname)) {
//			Reporter.log("test pass");
//		} else {
//			Reporter.log("test fail");
//		}

		// varify the phone number
		info.getVerifyphno();
//		WebElement phone_no = driver.findElement(By.id("dtlview_Phone"));
//		if (phone_no.getText().contains(phone)) {
//			Reporter.log("test pass");
//		} else {
//			Reporter.log("test fail");
//		}

		// identify oragnization tab and click

		org.getOrg_header();

		// identify delete and click on it
		driver.findElement(By.xpath(
				"//a[text()='" + orgname + "' and contains(@href,'Marketing&')]/../../descendant::a[text()='del']"))
				.click();

		// handle the alert popup
		wutil.switchto_Alert(driver);
		// driver.switchTo().alert().accept();

		// closed wexcel
		exutil.CloseExcelFile();
		soft.assertAll();
	}

	@Test(groups = "reg", retryAnalyzer = GenericPropertiFileUtility.RetryAnalyzer.class)
	public void createindusrtytype() throws EncryptedDocumentException, IOException {
		// Fetch data from property file
		// get the random no
		JavaUtility jutil = new JavaUtility();
		int randomnu = jutil.fetchRandomNumber();
		// fetch data from excel utility
		ExcelPropertyFile exutil = new ExcelPropertyFile();
		String orgname = exutil.fetchDtataFromExcelFile("organization", 4, 3) + randomnu;
		String industry = exutil.fetchDtataFromExcelFile("organization", 4, 3) + randomnu;
		String Type = exutil.fetchDtataFromExcelFile("organization", 4, 3) + randomnu;

		WebDriverUtility wutil = new WebDriverUtility();
		// launch the browser

		HomPomPage home = new HomPomPage(driver);
		OrgPomPage org = new OrgPomPage();
		CreteOrgInfoPomPage info = new CreteOrgInfoPomPage();
		CreateOrgPomPage con = new CreateOrgPomPage();
//		WebDriver driver=null;
//		if(browser.equals("Chrome")) {
//			driver=new ChromeDriver();
//			
//		}
//		else if(browser.equals("Edge")){
//			driver=new EdgeDriver();
//		}
//		else if(browser.equals("FireFox")) {
//			driver=new FirefoxDriver();
//		}
//		else {
//			driver=new ChromeDriver();
//		}

		// validate homepage using soft assert
		String acthomeheader = home.getHomeheader();
		SoftAssert soft = new SoftAssert();
		soft.assertEquals(acthomeheader, "Home");

//		
		// identify oragnization tab and click
		org.getOrg_header();

		// identify pluse icon and click
		org.getPlusicon();

		// enter the org name
		con.getOrgnameTF(orgname);

		// select the indusrty dropdown
		WebElement industrydd = con.getIndustryDD();

		// select by option using index
		// s.selectByIndex(5);

		wutil.selectDDByValue(driver, industrydd, industry);

		// select type dropdown
		WebElement typedd = con.getTypeDD();

		wutil.selectDDByValue(driver, typedd, Type);

		// identify save button and click
		con.getSaveBtn();

		info.getVerifyorgname();
		// WebElement varifyname = driver
//				.findElement(By.xpath("//span[contains(text(),'Organization Information')]"));
//		if (varifyname.getText().contains(orgname)) {
//			Reporter.log("test pass");
//		} else {
//			Reporter.log("test fail");
//		}

//		//varify industry
		info.getVerifyindustry();
//		WebElement ii = driver.findElement(By.id("dtlview_Industry"));
//		if(ii.getText().contains()) {
//			
		// }
		// identify oragnization tab and click
		org.getOrg_header();

		// identify delete and click on it
		driver.findElement(By.xpath(
				"//a[text()='" + orgname + "' and contains(@href,'Marketing&')]/../../descendant::a[text()='del']"))
				.click();

		// handle the alert popup
		wutil.switchto_Alert(driver);

		// closed the excel
		exutil.CloseExcelFile();
		soft.assertAll();
	}

}
