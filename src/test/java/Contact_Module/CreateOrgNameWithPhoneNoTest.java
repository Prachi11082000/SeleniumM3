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

public class CreateOrgNameWithPhoneNoTest {
@Test
public void orgnamewithno() throws EncryptedDocumentException, IOException {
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
					String orgname = exutil.fetchDtataFromExcelFile("organization", 7, 2)+randomnu;
					String phone = exutil.fetchDtataFromExcelFile("organization", 7, 3)+randomnu;
					
					WebDriverUtility wutil=new WebDriverUtility();
	
//	String orgname="govn";
//	String num="6655447788";
	//launch the browser
					
//	WebDriver driver=null;
//	if(browser.equals("Chrome")) {
//		driver=new ChromeDriver();
//	}
//	else if(browser.equals("Egde")) {
//		driver=new EdgeDriver();
//	}
//	else if(browser.equals("FireFox")) {
//		driver=new FirefoxDriver();
//	}
//	else {
//		driver=new ChromeDriver();
//	}
			//Launch the browser
					wutil.launchTheBroweser(browser);
					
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
		
		//enter the name and support date
		wutil.driver.findElement(By.name("accountname")).sendKeys(orgname);
		
		//identify the phone text filed an pass the text
		wutil.driver.findElement(By.id("phone")).sendKeys(phone);
		
		//identify save button and click
		wutil.driver.findElement(By.xpath("//input[@type='button']")).click();
		
		//varify the name
		WebElement varifyname = wutil.driver.findElement(By.xpath("//span[contains(text(),'Organization Information')]"));
		if(varifyname.getText().contains(orgname)) {
			Reporter.log("test pass");
		}
		else {
			Reporter.log("test fail");
		}
		
		//varify the phone number
		WebElement phone_no=wutil.driver.findElement(By.id("dtlview_Phone"));
		if(phone_no.getText().contains(phone)) {
			Reporter.log("test pass");
		}
		else {
			Reporter.log("test fail");
		}
		
		//identify oragnization tab and click
		wutil.driver.findElement(By.linkText("Organizations")).click();
			
			//identify delete and click on it
		wutil.driver.findElement(By.xpath("//a[text()='"+orgname+"' and contains(@href,'Marketing&')]/../../descendant::a[text()='del']")).click();
			
			//handle the alert popup
		wutil.switchto_Alert();
			//driver.switchTo().alert().accept();
			
			//mouse over
		wutil.UsingMousehover(phone_no);
//			WebElement over = driver.findElement(By.xpath("//img[contains(@src,'user')]"));
//			Actions act=new Actions(driver);
//			act.moveToElement(over).perform();
			
			//click sign out
		wutil.driver.findElement(By.linkText("Sign Out")).click();
		
		//closed wexcel
		exutil.CloseExcelFile();
	

}
}
