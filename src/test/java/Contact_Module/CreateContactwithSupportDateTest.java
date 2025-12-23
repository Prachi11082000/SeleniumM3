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

public class CreateContactwithSupportDateTest extends BaseClass {

		

@Test
public void contactsupportdate() throws IOException {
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
	
	 
	//identify the login button and click
	driver.findElement(By.id("submitButton")).click();
	
	//identify contact tab and click
	driver.findElement(By.linkText("Contacts")).click();
	
	//identify plus icon and click
	driver.findElement(By.xpath("//img[@title='Create Contact...']")).click();
	
	//identify the last name and pass the text
	driver.findElement(By.name("lastname")).sendKeys(conname);
	
	//gnrerate today date
	String startdate = jutil.fetchTodaysDate();
	Reporter.log(startdate);
	
	//identify satart date and pass the text
	WebElement startdatetf = driver.findElement(By.name("support_start_date"));
	startdatetf.clear();
	startdatetf.sendKeys(startdate);
	
	//gnarate after 30 days
	String enddate = jutil.fetchDateAfterGivenDays(randomnu);
	Reporter.log(enddate);
	
	//identify the end date and pass the text
	WebElement enddate_tf = driver.findElement(By.name("support_end_date"));
	enddate_tf.clear();
	enddate_tf.sendKeys(enddate);
	//identify the save button and click
	driver.findElement(By.xpath("//input[@type='submit']")).click();
		
		//validate contact name
		WebElement varifyname =wutil. driver.findElement(By.xpath("//span[contains(text(),'Contact Information')]"));
		if(varifyname.getText().contains(conname)) {
			Reporter.log("test pass");
		}
		else {
			Reporter.log("test fail");
		}
		
		//varify the start date
		WebElement start_date = driver.findElement(By.id("dtlview_Support Start Date"));
		if(start_date.getText().contains(startdate)) {
			Reporter.log("start date test pass");
		}
		else {
			Reporter.log("start date test fail");
		}
		
		//validate end date
		WebElement end_date = driver.findElement(By.id("dtlview_Support End Date"));
		if(end_date.getText().contains(enddate)) {
			Reporter.log("end test cases pass");
		}
		else {
			Reporter.log("end test cases fail");
		}
		
		//identify contact tab and click
		driver.findElement(By.linkText("Contacts")).click();
		
		//identify delete link and click on it
		driver.findElement(By.xpath("//a[text()='"+conname+"']/ancestor::tr[@bgcolor='white']/descendant::a[text()='del']")).click();
		
		//handle alert popup
		wutil.switchto_Alert();
		//driver.switchTo().alert().accept();
		
		
		//mouse hover
		wutil.UsingMousehover(end_date);
//		WebElement admin = driver.findElement(By.xpath("//img[contains(@src,'user')]"));
//		Actions act=new Actions(driver);
//		act.moveToElement(admin).perform();
		
		//click on sign out button
		driver.findElement(By.linkText("Sign Out")).click();
		
		
		//closed the excel
		exutil.CloseExcelFile();
}
}
