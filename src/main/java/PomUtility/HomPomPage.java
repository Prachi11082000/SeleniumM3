package PomUtility;

import org.openqa.selenium.SearchContext;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

public class HomPomPage {
	// Declare
	@FindBy(partialLinkText = "Home")
	private WebElement homeheader;
	@FindBy(partialLinkText = "Organizations")
	private WebElement org_tab;
	@FindBy(partialLinkText = "Contacts")
	private WebElement contact_tab;
	@FindBy(xpath = "//img[contains(@src,'user')]")
	private WebElement adminstartor;
	@FindBy(linkText = "Sign Out")
	private WebElement signout;

	// Initialize
	public HomPomPage(WebDriver driver) {

		PageFactory.initElements(driver, this);
	}

	// Utilize
	public String getHomeheader() {
		return homeheader.getText();
	}

	public void getOrg_tab() {
		org_tab.click();
	}

	public void getContact_tab() {
		contact_tab.click();
	}

	public WebElement getAdminstartor() {
		return adminstartor;
	}

	public void getSignout() {
		signout.click();
	}

	// Businesss logic
//	public void logout(WebDriverUtility wutil)
//	{
//		wutil.UsingMousehover(adminstartor);
//		signout.click();
//	}
}
