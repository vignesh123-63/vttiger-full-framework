package pomclass;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;
/**
 * This class is used to store the element of login page
 *  @author vignesh
 * @version 2333
 */
public class VtigerLoginPage {
	
	//declaring the webelement 
	
	@FindBy(name="user_name")
private	WebElement usernameTextfield;
	@FindBy(name="user_password")
	private WebElement passwordTextfield;
	@FindBy(id="submitButton")
	private	WebElement loginButton;
	
	//initilizing the webelements 
	
	public VtigerLoginPage(WebDriver driver) {
		PageFactory.initElements(driver, this);
	}
//public getters
	public WebElement getUsernameTextfield() {
		return usernameTextfield;
	}

	public WebElement getPasswordTextfield() {
		return passwordTextfield;
	}

	public WebElement getLoginButton() {
		return loginButton;
	}

	//utilizing the webelements
	/**
	 * This method is used to perform login operation
	 * @param UN
	 * @param pwd
	 */
	public void loginoperation(String UN,String pwd) {
		usernameTextfield.sendKeys(UN);
		passwordTextfield.sendKeys(pwd);
		loginButton.click();
		
	}
}
