package PomUtility;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

public class ConInfoPomPage {
	@FindBy(xpath="//span[text()='Contact Information']")
	private WebElement conheader;
@FindBy(id="dtlview_Last Name")
private WebElement verifyconname;
//initialize
public ConInfoPomPage(WebDriver driver) {
	PageFactory.initElements(driver, this);
	
}
//Utilize
public String getConheader() {
	return conheader.getText();
}
public String getVerifyconname() {
	return verifyconname.getText();
}


}
