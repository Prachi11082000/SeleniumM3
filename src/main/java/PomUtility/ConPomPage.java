package PomUtility;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

public class ConPomPage {
	@FindBy(linkText="Contacts")
	private WebElement con_header;
	@FindBy(xpath="//img[@title='Create Contact...']")
	private WebElement plusicon;
	public  ConPomPage (WebDriver driver) {
		PageFactory.initElements(driver, this);
			
			
		}
	public String getCon_header() {
		return con_header.getText();
	}
	public void getPlusicon() {
		 plusicon.click();
	}
}
