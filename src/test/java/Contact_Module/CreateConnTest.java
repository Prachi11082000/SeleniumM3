package Contact_Module;

import java.io.IOException;
import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import org.testng.Reporter;
import org.testng.annotations.Test;

import BaseClassUtility.BaseClass;
import GenericPropertiFileUtility.ExcelPropertyFile;
import GenericPropertiFileUtility.JavaUtility;
import GenericPropertiFileUtility.WebDriverUtility;
import PomUtility.HomPomPage;
import PomUtility.LoginPomPage;

public class CreateConnTest extends BaseClass {
@Test
public void createcon() throws IOException {
	// Fetch data from property file
			//get the random no
			JavaUtility jutil=new JavaUtility();
			int randomnu = jutil.fetchRandomNumber();
			//fetch data from excel utility
			ExcelPropertyFile exutil = new ExcelPropertyFile();
			 String conname = exutil.fetchDtataFromExcelFile("contact", 1, 2)+randomnu;
			 
			 WebDriverUtility wutil=new WebDriverUtility();
			 HomPomPage home=new HomPomPage();
			 LoginPomPage login=new LoginPomPage(driver);
			 
//	WebDriver driver=null;
//	if(browser.equals("Chrome")) {
//		driver=new ChromeDriver();
//		
//	}
//	else if(browser.equals("Edge")) {
//		driver=new EdgeDriver();
//	}
//	else if(browser.equals("FireFox")) {
//		driver=new FirefoxDriver();
//	}
//	else {
//		driver=new ChromeDriver();
//	}
	//identify the login button and click
	driver.findElement(By.id("submitButton")).click();
	
	//identify contact tab and click
	driver.findElement(By.linkText("Contacts")).click();
	
	//identify plus icon and click
	driver.findElement(By.xpath("//img[@title='Create Contact...']")).click();
	
	//identify the last name and pass the text
	driver.findElement(By.name("lastname")).sendKeys("test");
	
	//identify the save button and click
	driver.findElement(By.xpath("//input[@type='submit']")).click();
	
	//validate contact name
	WebElement varifyname = driver.findElement(By.xpath("//span[contains(text(),'Contact Information')]"));
	if(varifyname.getText().contains(conname)) {
		Reporter.log("test pass");
	}
	else {
		Reporter.log("test fail");
	}
	//identify contact tab and click
	driver.findElement(By.linkText("Contacts")).click();
	
	//identify delete link and click on it
	driver.findElement(By.xpath("//a[text()='test']/ancestor::tr[@bgcolor='white']/descendant::a[text()='del']")).click();
	
	//handle alert popup
	wutil.switchto_Alert();
	//driver.switchTo().alert().accept();
	
	
	//mouse hover
	wutil.UsingMousehover(varifyname);
//	WebElement admin = driver.findElement(By.xpath("//img[contains(@src,'user')]"));
//	Actions act=new Actions(driver);
//	act.moveToElement(admin).perform();
//	
	//click on sign out button
	driver.findElement(By.linkText("Sign Out")).click();
	
	
	//close browser
	wutil.QuitBrowser();
	//driver.quit();
	
	//closed the excel
	exutil.CloseExcelFile();
}
}
