package PomUtility;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

public class OrgPomPage {
	//Declare
		@FindBy(xpath="//a[text()='Organizations']")
		private WebElement org_header;
		@FindBy(xpath="//img[@title='Create Organization...']")
		private WebElement plusicon;
		//Initialization
		public void OrgPompage(WebDriver driver) {
			PageFactory.initElements(driver, this);
			
		}
		//Utilize
		public void getOrg_header() {
			 org_header.click();;
		}
		public void getPlusicon() {
			 plusicon.click();
		}
}
