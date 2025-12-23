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

public class CreateContWithOrgTest {
@Test
public void contact_org() throws EncryptedDocumentException, IOException {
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
				 String conname = exutil.fetchDtataFromExcelFile("contact", 1, 2)+randomnu;
				 
				 WebDriverUtility wutil=new WebDriverUtility();
	//launch the browser
				 wutil.launchTheBroweser(browser);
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
	
	//enter the name 
	wutil.driver.findElement(By.name("accountname")).sendKeys(conname);
	
	//identify save button and click
	wutil.driver.findElement(By.xpath("//input[@type='button']")).click();
		
		//varify the name
		WebElement varifyname = wutil.driver.findElement(By.xpath("//span[contains(text(),'Organization Information')]"));
		if(varifyname.getText().contains(conname)) {
			Reporter.log("test pass");
		}
		else {
			Reporter.log("test fail");
		}
		
			
		
		//identify contact tab and click
		wutil.driver.findElement(By.linkText("Contacts")).click();
		
		//identify plus icon and click
		wutil.driver.findElement(By.xpath("//img[@title='Create Contact...']")).click();
		
		//identify the last name and pass the text
		wutil.driver.findElement(By.name("lastname")).sendKeys(conname);
		
		//identify org pluse icon
		wutil.driver.findElement(By.xpath("//img[@title='Select']")).click();
		
		//fetch the parent window id 
		String pwid = wutil.fetchTheParentWindowId();
		
		//swith the driver control to chiled window
		wutil.swithtoWindowIdUsing_url("Accounts&action");
		
		
//		Set<String> wids =wutil. driver.getWindowHandles();
//		for(String s:wids) {
//			wutil.driver.switchTo().window(s);
//			if(wutil.driver.getCurrentUrl().contains("Accounts&action")) {
				//serch for the org name 
				wutil.driver.findElement(By.id("search_txt")).sendKeys(conname);
				wutil.driver.findElement(By.name("search")).click();
				wutil.driver.findElement(By.xpath("//a[text()='"+conname+"']")).click();
				
		//switch back to parent window
		wutil.swithbacktoParent(pwid);
		//driver.switchTo().window(pwid);
		
		//identify save btn and click on it 
		wutil.driver.findElement(By.xpath("//input[@type='submit']")).click();
		
		//validate contact name
		WebElement varify_name = wutil.driver.findElement(By.xpath("//span[contains(text(),'Contact Information')]"));
		if(varify_name.getText().contains(conname)) {
			Reporter.log("create contact with org test pass");
		}
		else {
			Reporter.log("create contact with org test fail");
		}
		//identify contact tab and click
		wutil.driver.findElement(By.linkText("Contacts")).click();
		
		//identify delete link and click on it
		wutil.driver.findElement(By.xpath("//a[text()='"+conname+"']/ancestor::tr[@bgcolor='white']/descendant::a[text()='del']")).click();
		
		//handle alert popup
		wutil.switchto_Alert();
		//driver.switchTo().alert().accept();
		
		//identify oragnization tab and click
		wutil.driver.findElement(By.linkText("Organizations")).click();
		
		//identify delete and click on it
		wutil.driver.findElement(By.xpath("//a[text()='"+conname+"' and contains(@href,'Marketing&')]/../../descendant::a[text()='del']")).click();
				
		//handle alert popup
		wutil.switchto_Alert();
		//driver.switchTo().alert().accept();
		
		//mouse hover
		wutil.UsingMousehover(varify_name);
//		WebElement admin = driver.findElement(By.xpath("//img[contains(@src,'user')]"));
//		Actions act=new Actions(driver);
//		act.moveToElement(admin).perform();
		
		//click on sign out button
		wutil.driver.findElement(By.linkText("Sign Out")).click();

		//closed execel
		exutil.CloseExcelFile();
		
		//closed browser
		wutil.QuitBrowser();
		
		
		
	
}
}