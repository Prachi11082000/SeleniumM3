package PomUtility;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

public class CreteOrgInfoPomPage {
	@FindBy(xpath="//span[text()='[ ACC12 ] exam -  Organization Information']")
	private WebElement orgheader;
@FindBy(id="dtlview_Organization Name")
private WebElement verifyorgname;
@FindBy(id="dtlview_support start date")
private WebElement verifyStartDate;
@FindBy (id="dtlview_support end date")
private WebElement verifyEnddate;
@FindBy(id="dtlview_Phone")
private WebElement verifyphno;
@FindBy(id="dtlview_Industry")
private WebElement verifyindustry;
@FindBy(id="dtlview_Type")
private WebElement verifytype;
//Initialize
public void OrgInfoPompage(WebDriver driver) {
	PageFactory.initElements(driver, this);
	
}
//utilize
public String getOrgheader() {
	return orgheader.getText();
}
public String getVerifyorgname() {
	return verifyorgname.getText();
}
public String getStartDate() {
	return verifyStartDate.getText();
}
public String getEnddate() {
	return verifyEnddate.getText();
}
public String getVerifyphno() {
	return verifyphno.getText();
}
public String getVerifyindustry() {
	return verifyindustry.getText();
}
public String getVerifytype() {
	return verifytype.getText();
}




}
