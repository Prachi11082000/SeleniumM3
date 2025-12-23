package PomUtility;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

public class CreateConPomPage {
	//Declare
			@FindBy(xpath="//span[text()=' Contact Information']")
			private WebElement CC_header;
			@FindBy(name="lastname")
			private WebElement ConnameTF;
			
			@FindBy(xpath="//input[@title='Save [Alt+S]']")
			private WebElement saveBtn;
	//initialize
			public CreateConPomPage(WebDriver driver) {
				PageFactory.initElements(driver, this);
				
			}
			public String getCC_header() {
				return CC_header.getText();
			}
			public void getConnameTF(String lastname) {
				 ConnameTF.sendKeys(lastname);
			}
			public void getSaveBtn() {
				 saveBtn.click();
			}

}
