package PomUtility;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

public class LoginPomPage {
	//Declare
		@FindBy(linkText="vtiger") private WebElement vtiger_header;
		@FindBy(name="user_name")private WebElement usernameTF;
		@FindBy(name="user_password")private WebElement passwordTF;
		@FindBy(id="submitButton")private WebElement loginBTN ;
			
		//Intialize(right click --source-generet from super class)
		public LoginPomPage(WebDriver driver) {	
			PageFactory.initElements(driver,this);
		}
			//Utilize

		public String getVtiger_header() {
			return vtiger_header.getText();
		}

		public void getUsernameTF(String user) {
			 usernameTF.sendKeys(user);
		}

		public void getPasswordTF(String pass) {
			 passwordTF.sendKeys(pass);
		}

		public void getLoginBTN() {
		 loginBTN.click();
		}
		//Bussiness logic
		public void login()
		{
		usernameTF.sendKeys("admin");
		passwordTF.sendKeys("tiger");
		loginBTN.click();
		}

		public void login(String username, String password) {
			usernameTF.sendKeys(username);
			passwordTF.sendKeys(password);
			loginBTN.click();
			
		}
}
