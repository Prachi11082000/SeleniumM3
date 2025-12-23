package Contact_Module;

import java.io.IOException;

import org.apache.poi.EncryptedDocumentException;
import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import org.testng.Assert;
import org.testng.Reporter;
import org.testng.annotations.Listeners;
import org.testng.annotations.Test;
import org.testng.asserts.SoftAssert;

import BaseClassUtility.BaseClass;
import GenericPropertiFileUtility.ExcelPropertyFile;
import GenericPropertiFileUtility.JavaUtility;
import GenericPropertiFileUtility.PropertiFileUtility;
import GenericPropertiFileUtility.WebDriverUtility;
import PomUtility.ConInfoPomPage;
import PomUtility.ConPomPage;
import PomUtility.CreateConPomPage;
import PomUtility.CreateOrgPomPage;
import PomUtility.CreteOrgInfoPomPage;
import PomUtility.HomPomPage;
import PomUtility.LoginPomPage;
import PomUtility.OrgPomPage;

@Listeners(GenericPropertiFileUtility.ListnersUtility.class)
public class ScenariosTest extends BaseClass {

	@Test(groups = "smoke", retryAnalyzer = GenericPropertiFileUtility.RetryAnalyzer.class)
	public void createcon() throws IOException, InterruptedException {
		// Fetch data from property file

		// get the random no
		JavaUtility jutil = new JavaUtility();
		int randomnu = jutil.fetchRandomNumber();
		// fetch data from excel utility
		ExcelPropertyFile exutil = new ExcelPropertyFile();
		String conname = exutil.fetchDtataFromExcelFile("Contact", 1, 2) + randomnu;

		WebDriverUtility wutil = new WebDriverUtility();
		// launch the browser
		HomPomPage home = new HomPomPage(driver);
		ConPomPage con = new ConPomPage(driver);
		ConInfoPomPage info = new ConInfoPomPage(driver);
		CreateConPomPage conn = new CreateConPomPage(driver);
//		WebDriver driver=null;
//		if(browser.equals("Chrome")) {
//			driver=new ChromeDriver();
//			
//		}
//		else if(browser.equals("Edge")) {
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

		// identify contact tab and click
		// driver.findElement(By.linkText("Contacts")).click();

		home.getContact_tab();
		// identify plus icon and click
		// driver.findElement(By.xpath("//img[@title='Create Contact...']")).click();
		con.getPlusicon();

		// identify the last name and pass the text
		// driver.findElement(By.name("lastname")).sendKeys("test");
		conn.getConnameTF(conname);
		// identify the save button and click
		// driver.findElement(By.xpath("//input[@type='submit']")).click();
		conn.getSaveBtn();

		// validate contact name
		String varifyname = info.getVerifyconname();
		// WebElement varifyname =
		// driver.findElement(By.xpath("//span[contains(text(),'Contact
		// Information')]"+1234));

//		if (varifyname.getText().contains(conname)) {
//			Reporter.log("test pass");
//		} else {
//			Reporter.log("test fail");
//		}
		// using assetion in hard assert
		 Assert.assertEquals(varifyname,conname, "varify contact failled");

		// identify contact tab and click
		home.getContact_tab();
		// driver.findElement(By.linkText("Contacts")).click();

		// identify delete link and click on it
		driver.findElement(By.xpath("//a[text()='"+conname+"']/ancestor::tr[@bgcolor='white']/descendant::a[text()='del']"))
				.click();

		Thread.sleep(2000);
		// handle alert popup
		wutil.switchto_Alert(driver);
		// driver.switchTo().alert().accept();

		// closed the excel
		exutil.CloseExcelFile();

		soft.assertAll();
	}

	

	@Test(groups = "reg", retryAnalyzer = GenericPropertiFileUtility.RetryAnalyzer.class)

	public void contactsupportdate() throws IOException {

		// Fetch data from property file

		// get the random no
		JavaUtility jutil = new JavaUtility();
		int randomnu = jutil.fetchRandomNumber();
		// fetch data from excel utility
		ExcelPropertyFile exutil = new ExcelPropertyFile();
		String conname = exutil.fetchDtataFromExcelFile("Contact", 1, 2) + randomnu;

		WebDriverUtility wutil = new WebDriverUtility();
		// launch the browser
		// wutil.launchTheBroweser(browser);
		HomPomPage home = new HomPomPage(driver);
		ConPomPage con = new ConPomPage(driver);
		ConInfoPomPage info = new ConInfoPomPage(driver);
		CreateConPomPage conn = new CreateConPomPage(driver);
        CreteOrgInfoPomPage orginfo=new CreteOrgInfoPomPage();
		// validate homepage using soft assert
		String acthomeheader = home.getHomeheader();

		SoftAssert soft = new SoftAssert();
		soft.assertEquals(acthomeheader, "Home");

		// identify contact tab and click
		home.getContact_tab();
//		driver.findElement(By.linkText("Contacts")).click();
//
//		// identify plus icon and click
		con.getPlusicon();
//		driver.findElement(By.xpath("//img[@title='Create Contact...']")).click();
//
//		// identify the last name and pass the text
		conn.getConnameTF(conname);
//		driver.findElement(By.name("lastname")).sendKeys(conname);

		// gnrerate today date
		String startdate = jutil.fetchTodaysDate();
		Reporter.log(startdate);
//
//		// identify satart date and pass the text
		
		//orginfo.getStartDate();
//		WebElement startdatetf = driver.findElement(By.name("support_start_date"));
//		startdatetf.clear();
//		startdatetf.sendKeys(startdate);

		// gnarate after 30 days
		String enddate = jutil.fetchDateAfterGivenDays(randomnu);
		Reporter.log(enddate);

		// identify the end date and pass the text
		orginfo.getEnddate();
		
//		WebElement enddate_tf = driver.findElement(By.name("support_end_date"));
//		enddate_tf.clear();
//		enddate_tf.sendKeys(enddate);
		// identify the save button and click
		conn.getSaveBtn();
		// driver.findElement(By.xpath("//input[@type='submit']")).click();

		// validate contact name
		String verifyconname = info.getVerifyconname();
		// WebElement varifyname =
		// driver.findElement(By.xpath("//span[contains(text(),'Contact
		// Information')]"));
//		if (varifyname.getText().contains(conname)) {
//			Reporter.log("test pass");
//		} else {
//			Reporter.log("test fail");
//		}
		Assert.assertEquals(verifyconname, conname);

		// varify the start date
		String start_date = orginfo.getStartDate();
//		if (start_date.getText().contains(startdate)) {
//			Reporter.log("start date test pass");
//		} else {
//			Reporter.log("start date test fail");
//		}
		// validate using hard assert
		Assert.assertEquals(start_date, startdate, "varified start date ");

		// validate end date
		String End_date = orginfo.getEnddate();
		//WebElement end_date = driver.findElement(By.id("dtlview_Support End Date"));
//		if (end_date.getText().contains(enddate)) {
//			Reporter.log("end test cases pass");
//		} else {
//			Reporter.log("end test cases fail");
//		}

		// validate end date using hard assert
		Assert.assertEquals(End_date,enddate, "varified end date");

		// identify contact tab and click
		home.getContact_tab();
		// driver.findElement(By.linkText("Contacts")).click();

		// identify delete link and click on it
		driver.findElement(
				By.xpath("//a[text()='" + conname + "']/ancestor::tr[@bgcolor='white']/descendant::a[text()='del']"))
				.click();

		// handle alert popup
		wutil.switchto_Alert(driver);
		// driver.switchTo().alert().accept();

		// closed the excel
		exutil.CloseExcelFile();

		soft.assertAll();
	}

	@Test(groups = "reg", retryAnalyzer = GenericPropertiFileUtility.RetryAnalyzer.class)
	public void contact_org() throws EncryptedDocumentException, IOException {
		// Fetch data from property file
		// get the random no
		JavaUtility jutil = new JavaUtility();
		int randomnu = jutil.fetchRandomNumber();
		// fetch data from excel utility
		ExcelPropertyFile exutil = new ExcelPropertyFile();
		String conname = exutil.fetchDtataFromExcelFile("Contact", 1, 2) + randomnu;

		WebDriverUtility wutil = new WebDriverUtility();
		// launch the browser
		// wutil.launchTheBroweser(browser);
		HomPomPage home = new HomPomPage(driver);
		ConPomPage con = new ConPomPage(driver);
		ConInfoPomPage info = new ConInfoPomPage(driver);
		CreateConPomPage conn = new CreateConPomPage(driver);
		LoginPomPage l = new LoginPomPage(driver);
		CreteOrgInfoPomPage org = new CreteOrgInfoPomPage();
		OrgPomPage o = new OrgPomPage();
		CreateOrgPomPage orgname = new CreateOrgPomPage();

		// validate homepage using soft assert
		String acthomeheader = home.getHomeheader();

		SoftAssert soft = new SoftAssert();
		soft.assertEquals(acthomeheader, "Home");

		// identify login button and click
		l.getLoginBTN();
		// identify oragnization tab and click
		org.getOrgheader();
		// identify pluse icon and click
		o.getPlusicon();

		// enter the name
		// driver.findElement(By.name("accountname")).sendKeys(conname);
		orgname.getOrgnameTF(acthomeheader);
		// identify save button and click
		orgname.getSaveBtn();

		// varify the name
		org.getVerifyorgname();
//		WebElement varifyname = driver
//				.findElement(By.xpath("//span[contains(text(),'Organization Information')]"));
//		if (varifyname.getText().contains(conname)) {
//			Reporter.log("test pass");
//		} else {
//			Reporter.log("test fail");
//		}

		// identify contact tab and click

		home.getContact_tab();

		// identify plus icon and click
		con.getPlusicon();

		// identify the last name and pass the text
//		driver.findElement(By.name("lastname")).sendKeys(conname);
		conn.getConnameTF(acthomeheader);

		// identify org pluse icon

		o.getPlusicon();
		// fetch the parent window id
		String pwid = wutil.fetchTheParentWindowId(driver);

		// swith the driver control to chiled window
		wutil.swithtoWindowIdUsing_url(driver, "Accounts&action");

		// serch for the org name
		// driver.findElement(By.id("search_txt")).sendKeys(conname);
		orgname.getOrgnameTF(pwid);

		// driver.findElement(By.name("search")).click();
		orgname.getSaveBtn();

		// driver.findElement(By.xpath("//a[text()='" + conname + "']")).click();
		orgname.getSaveBtn();

//		// switch back to parent window
//		wutil.swithbacktoParent(driver, pwid);
//		// driver.switchTo().window(pwid);

		// identify save btn and click on it
		orgname.getSaveBtn();
		// validate contact name
		String varify_name = info.getVerifyconname();
		// WebElement varify_name =
		// driver.findElement(By.xpath("//span[contains(text(),'Contact
		// Information')]"));
//		if (varify_name.getText().contains(conname)) {
//			Reporter.log("create contact with org test pass");
//		} else {
//			Reporter.log("create contact with org test fail");
//		}
		

		// validate using contact name hard assert
		 Assert.assertEquals(varify_name,conname,"varified name");

		// identify contact tab and click
		con.getPlusicon();

		// identify delete link and click on it
		driver.findElement(
				By.xpath("//a[text()='" + conname + "']/ancestor::tr[@bgcolor='white']/descendant::a[text()='del']"))
				.click();

		// handle alert popup
		//wutil.switchto_Alert(driver);
		// driver.switchTo().alert().accept();

		// identify oragnization tab and click
		home.getOrg_tab();
		// identify delete and click on it
		driver.findElement(By.xpath(
				"//a[text()='" + conname + "' and contains(@href,'Marketing&')]/../../descendant::a[text()='del']"))
				.click();

		// handle alert popup
		//wutil.switchto_Alert(driver);
		// driver.switchTo().alert().accept();

		// mouse hover

		// closed execel
		exutil.CloseExcelFile();

		// closed assert
		soft.assertAll();

	}

}