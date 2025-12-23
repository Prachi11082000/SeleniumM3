package Contact_Module;

import java.io.IOException;
import org.apache.poi.EncryptedDocumentException;
import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import org.testng.Reporter;
import org.testng.annotations.Test;

import GenericPropertiFileUtility.ExcelPropertyFile;
import GenericPropertiFileUtility.JavaUtility;
import GenericPropertiFileUtility.PropertiFileUtility;
import GenericPropertiFileUtility.WebDriverUtility;
import PomUtility.HomPomPage;

public class CreateOrgWithIndustryAmdTypeTest {
@Test
public void createindusrtytype() throws EncryptedDocumentException, IOException {
	// Fetch data from property file
		PropertiFileUtility putil=new PropertiFileUtility(); 

				String browser =  putil.fetchdatafrompropertyfile("browser");
				String url =      putil.fetchdatafrompropertyfile("url");
				String username = putil.fetchdatafrompropertyfile("username");
				String password = putil.fetchdatafrompropertyfile("password");
				String timeouts = putil.fetchdatafrompropertyfile("timeouts");

				//get the random no
				JavaUtility jutil=new JavaUtility();
				int randomnu = jutil.fetchRandomNumber();
				//fetch data from excel utility
				ExcelPropertyFile exutil = new ExcelPropertyFile();
				String orgname = exutil.fetchDtataFromExcelFile("organization", 4, 3)+randomnu;
				String indurstry=exutil.fetchDtataFromExcelFile("indusrty", 4,3)+randomnu;
				String Type=exutil.fetchDtataFromExcelFile("Type", 4,3)+randomnu;
		
				WebDriverUtility wutil=new WebDriverUtility();
	//launch the browser
				wutil.launchTheBroweser(browser);
				HomPomPage home=new HomPomPage(null);
//	WebDriver driver=null;
//	if(browser.equals("Chrome")) {
//		driver=new ChromeDriver();
//		
//	}
//	else if(browser.equals("Edge")){
//		driver=new EdgeDriver();
//	}
//	else if(browser.equals("FireFox")) {
//		driver=new FirefoxDriver();
//	}
//	else {
//		driver=new ChromeDriver();
//	}
	//maximize the window
				wutil.MaximizeThebrowser();
	//driver.manage().window().maximize();
	
	//implicit wait
				wutil.ImplicitWait(timeouts);
	//driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
	
	//navigate to an appli
				wutil.navigateToApplication(url);
	//driver.get("http://localhost:8888/");
	
	//identify username and pass the text
	wutil.driver.findElement(By.name("user_name")).sendKeys(username);
	
	//identify the password and pass the text
	wutil.driver.findElement(By.name("user_password")).sendKeys(password);
	
	//identify login button and click
	wutil.driver.findElement(By.id("submitButton")).click();
	
	//identify oragnization tab and click
	wutil.driver.findElement(By.linkText("Organizations")).click();
	
	//identify pluse icon and click
	wutil.driver.findElement(By.xpath("//img[@title='Create Organization...']")).click();
	
	//enter the org name 
	wutil.driver.findElement(By.name("accountname")).sendKeys(orgname);
	
	//select the indusrty dropdown
	WebElement industry = wutil.driver.findElement(By.name("industry"));
	
	//create selct class
//	Select s=new Select(industry);
	
	//select by option using index
	//s.selectByIndex(5);
	wutil.selectDDByValue(industry, Type);
	
	//select type dropdown
	wutil.selectDDByValue(industry, Type);
	//WebElement type = wutil.driver.findElement(By.name("accounttype"));
	
	//create object for select
//	Select s2=new Select(type);
//	s2.selectByIndex(6);
	
	//identify save button and click
	wutil.driver.findElement(By.xpath("//input[@type='button']")).click();
	
	WebElement varifyname = wutil.driver.findElement(By.xpath("//span[contains(text(),'Organization Information')]"));
	if(varifyname.getText().contains(orgname)) {
		Reporter.log("test pass");
	}
	else {
		Reporter.log("test fail");
	}
//	//varify industry
//	WebElement ii = driver.findElement(By.id("dtlview_Industry"));
//	if(ii.getText().contains()) {
//		
	//}
	//identify oragnization tab and click
	wutil.driver.findElement(By.linkText("Organizations")).click();
		
		//identify delete and click on it
	wutil.driver.findElement(By.xpath("//a[text()='"+orgname+"' and contains(@href,'Marketing&')]/../../descendant::a[text()='del']")).click();
		
		//handle the alert popup
	wutil.switchto_Alert();
		//driver.switchTo().alert().accept();
		
		//mouse over
	wutil.UsingMousehover(varifyname);
//		WebElement over = driver.findElement(By.xpath("//img[contains(@src,'user')]"));
//		Actions act=new Actions(driver);
//		act.moveToElement(over).perform();
//		
		//click sign out
	wutil.driver.findElement(By.linkText("Sign Out")).click();
//closed the excel
	exutil.CloseExcelFile();
	
	
}
}
